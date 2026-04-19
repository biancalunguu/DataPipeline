package services;

import mediator.PipelineMediator;
import model.JobContext;
import statemachine.PipelineEvent;

public class ComplianceService extends BaseService {

    public ComplianceService(PipelineMediator mediator) {
        super(mediator);
    }

    @Override
    public void process(JobContext context) {
        System.out.println("Phase 5: Compliance");
        SafetyScanner();
        RegionalBranding();

        mediator.notify(this, PipelineEvent.PACKAGE_FILES);
    }

    private void SafetyScanner() {
        System.out.println("start safety scanner");
        System.out.println("safety scanner done");
    }

    private void RegionalBranding() {
        System.out.println("start regional branding");
        System.out.println("regional branding done");
    }
}
