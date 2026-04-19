package services;

import mediator.PipelineMediator;
import model.JobContext;
import statemachine.PipelineEvent;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class AudioTextService extends BaseService {

    public AudioTextService(PipelineMediator mediator) {
        super(mediator);
    }

    @Override
    public void process(JobContext context) {
        System.out.println("Phase 4: Audio/Text");

        String basePath = "output/" + context.getMovieId();

        SpeechToText(basePath);
        Translator(basePath);
        AIDubber(basePath);

        mediator.notify(this, PipelineEvent.CHECK_COMPLIANCE);
    }

    private void SpeechToText(String basePath) {
        System.out.println("start speech-to-text");
        createFile(basePath + "/text/source_transcript.txt");
        System.out.println("speech-to-text done");
    }

    private void Translator(String basePath) {
        System.out.println("start translator");
        createFile(basePath + "/text/ro_translation.txt");
        System.out.println("translator done");
    }

    private void AIDubber(String basePath) {
        System.out.println("start AI dubber");
        createFile(basePath + "/audio/ro_dub_synthetic.aac");
        System.out.println("AI dubber done");
    }

    private void createFile(String filePath) {
        try {
            Path path = Paths.get(filePath);
            Files.createDirectories(path.getParent());
            if (!Files.exists(path)) {
                Files.createFile(path);
            }
        } catch (IOException e) {
            System.out.println("Error file creation: " + e.getMessage());
        }
    }
}