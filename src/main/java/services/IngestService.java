package services;

import mediator.PipelineMediator;
import model.JobContext;
import statemachine.PipelineEvent;

public class IngestService extends BaseService {

    public IngestService(PipelineMediator mediator) {
        super(mediator);
    }

    @Override
    public void process(JobContext context) {
        System.out.println("Phase 1: Ingesting");
        IntegrityCheck();
        FormatValidation();

        mediator.notify(this, PipelineEvent.ANALYZE);
    }

    private void IntegrityCheck() {
        System.out.println("start integrity check");
        System.out.println("integrity check done");
    }

    private void FormatValidation() {
        System.out.println("start format validation");
        System.out.println("formal validation done");
    }
}
