package services;

import mediator.PipelineMediator;
import model.JobContext;
import statemachine.PipelineEvent;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PackagingService extends BaseService {

    public PackagingService(PipelineMediator mediator) {
        super(mediator);
    }

    @Override
    public void process(JobContext context) {
        System.out.println("Phase 6: Packaging");

        String basePath = "output/" + context.getMovieId();

        DRMWrapper();
        ManifestBuilder(basePath, context.getMovieId());

        mediator.notify(this, PipelineEvent.COMPLETE);
    }

    private void DRMWrapper() {
        System.out.println("start DRM wrapper");
        System.out.println("DRM wrapper done");
    }

    private void ManifestBuilder(String basePath, String movieId) {
        System.out.println("start manifest builder");

        String jsonContent = "{\n" +
                "  \"id\": \"" + movieId + "\",\n" +
                "  \"video_streams\": [\"4k_h264\", \"1080p_h264\", \"720p_h264\", \"4k_vp9\", \"1080p_vp9\", \"720p_vp9\", \"4k_hevc\", \"1080p_hevc\", \"720p_hevc\"],\n" +
                "  \"audio\": [\"ro_dub_synthetic.aac\"],\n" +
                "  \"subtitles\": [\"source_transcript.txt\", \"ro_translation.txt\"],\n" +
                "  \"metadata\": [\"scene_analysis.json\"],\n" +
                "  \"drm_encryption\": true\n" +
                "}";

        createFileWithContent(basePath + "/metadata/manifest.json", jsonContent);

        System.out.println("manifest builder done");
    }

    private void createFileWithContent(String filePath, String content) {
        try {
            Path path = Paths.get(filePath);
            Files.createDirectories(path.getParent());
            Files.writeString(path, content);
        } catch (IOException e) {
            System.out.println("Error at creating the manifesto " + e.getMessage());
        }
    }
}