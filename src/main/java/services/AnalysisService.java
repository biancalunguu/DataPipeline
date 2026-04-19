package services;

import mediator.PipelineMediator;
import model.JobContext;
import statemachine.PipelineEvent;

public class AnalysisService extends BaseService {

    public AnalysisService(PipelineMediator mediator) {
        super(mediator);
    }

    @Override
    public void process(JobContext context) {
        System.out.println("Phase 2: Analysis");

        Thread introTask = new Thread(this::IntroOutroDetector);
        Thread creditTask = new Thread(this::CreditRoller);
        Thread sceneTask = new Thread(this::SceneIndexer);

        introTask.start();
        creditTask.start();
        sceneTask.start();

        try {
            introTask.join();
            creditTask.join();
            sceneTask.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        mediator.notify(this, PipelineEvent.PROCESS_VISUALS);
    }

    private void IntroOutroDetector() {
        System.out.println("start intro/outro detector");
        System.out.println("intro/outro detector done");
    }

    private void CreditRoller() {
        System.out.println("start credit roller");
        System.out.println("credit roller done");
    }

    private void SceneIndexer() {
        System.out.println("start scene indexer");
        System.out.println("scene indexer done");
    }
}