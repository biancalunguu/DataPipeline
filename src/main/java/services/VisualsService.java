package services;

import mediator.PipelineMediator;
import model.JobContext;
import statemachine.PipelineEvent;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class VisualsService extends BaseService {

    public VisualsService(PipelineMediator mediator) {
        super(mediator);
    }

    @Override
    public void process(JobContext context) {
        System.out.println("Phase 3: Visuals");

        String basePath = "output/" + context.getMovieId();
        String inputVideo = context.getInputFilePath();

        sceneComplexity(inputVideo);
        transcoder(basePath, inputVideo);
        spriteGenerator(basePath, inputVideo);

        mediator.notify(this, PipelineEvent.PROCESS_AUDIO_TEXT);
    }

    private void sceneComplexity(String inputVideo) {
        System.out.println("start scene complexity (ffprobe)");

        runCommand("ffprobe", "-v", "error", "-show_entries", "format=bit_rate", "-of", "default=noprint_wrappers=1:nokey=1", inputVideo);

        System.out.println("scene complexity done");
    }

    private void transcoder(String basePath, String inputVideo) {
        System.out.println("start transcoder (ffmpeg)");

        createDirectories(basePath + "/video/h264/");
        createDirectories(basePath + "/video/vp9/");
        createDirectories(basePath + "/video/hevc/");

        runCommand("ffmpeg", "-y", "-i", inputVideo, "-vf", "scale=-2:2160", "-c:v", "libx264", "-crf", "23", basePath + "/video/h264/4k_h264.mp4");
        runCommand("ffmpeg", "-y", "-i", inputVideo, "-vf", "scale=-2:1080", "-c:v", "libx264", "-crf", "23", basePath + "/video/h264/1080p_h264.mp4");
        runCommand("ffmpeg", "-y", "-i", inputVideo, "-vf", "scale=-2:720", "-c:v", "libx264", "-crf", "23", basePath + "/video/h264/720p_h264.mp4");

        runCommand("ffmpeg", "-y", "-i", inputVideo, "-vf", "scale=-2:2160", "-c:v", "libvpx-vp9", "-crf", "30", "-b:v", "0", basePath + "/video/vp9/4k_vp9.webm");
        runCommand("ffmpeg", "-y", "-i", inputVideo, "-vf", "scale=-2:1080", "-c:v", "libvpx-vp9", "-crf", "30", "-b:v", "0", basePath + "/video/vp9/1080p_vp9.webm");
        runCommand("ffmpeg", "-y", "-i", inputVideo, "-vf", "scale=-2:720", "-c:v", "libvpx-vp9", "-crf", "30", "-b:v", "0", basePath + "/video/vp9/720p_vp9.webm");

        runCommand("ffmpeg", "-y", "-i", inputVideo, "-vf", "scale=-2:2160", "-c:v", "libx265", "-crf", "28", basePath + "/video/hevc/4k_hevc.mkv");
        runCommand("ffmpeg", "-y", "-i", inputVideo, "-vf", "scale=-2:1080", "-c:v", "libx265", "-crf", "28", basePath + "/video/hevc/1080p_hevc.mkv");
        runCommand("ffmpeg", "-y", "-i", inputVideo, "-vf", "scale=-2:720", "-c:v", "libx265", "-crf", "28", basePath + "/video/hevc/720p_hevc.mkv");

        System.out.println("transcoder done");
    }

    private void spriteGenerator(String basePath, String inputVideo) {
        System.out.println("start sprite generator");

        createDirectories(basePath + "/images/thumbnails/");

        runCommand("ffmpeg", "-y", "-i", inputVideo, "-vf", "fps=1/10,tile=5x5", basePath + "/images/thumbnails/sprite_map.jpg");

        System.out.println("sprite generator done");
    }

    private void runCommand(String... command) {
        try {
            ProcessBuilder pb = new ProcessBuilder(command);
            pb.inheritIO();
            Process process = pb.start();
            process.waitFor();
        } catch (Exception e) {
            System.err.println("Error at command " + e.getMessage());
        }
    }

    private void createDirectories(String dirPath) {
        try {
            Files.createDirectories(Paths.get(dirPath));
        } catch (IOException e) {
            System.err.println("Error at creating directory " + e.getMessage());
        }
    }
}
