package mediator;

import model.JobContext;
import services.*;
import statemachine.PipelineEvent;
import statemachine.PipelineState;
import statemachine.StateMachine;

public class WorkflowOrchestrator implements PipelineMediator {

    private final StateMachine stateMachine;
    private final JobContext context;

    private final IngestService ingestService;
    private final AnalysisService analysisService;
    private final VisualsService visualsService;
    private final AudioTextService audioTextService;
    private final ComplianceService complianceService;
    private final PackagingService packagingService;

    public WorkflowOrchestrator(JobContext context) {
        this.context = context;
        this.stateMachine = new StateMachine(PipelineState.RECEIVED);

        this.ingestService = new IngestService(this);
        this.analysisService = new AnalysisService(this);
        this.visualsService = new VisualsService(this);
        this.audioTextService = new AudioTextService(this);
        this.complianceService = new ComplianceService(this);
        this.packagingService = new PackagingService(this);
    }

    public void startPipeline() {
        System.out.println("START PIPELINE FOR: " + context.getMovieId());
        notify(null, PipelineEvent.INGEST);
    }

    @Override
    public void notify(BaseService sender, PipelineEvent event) {
        PipelineState nextState;

        try {
            nextState = stateMachine.transition(event);
        } catch (IllegalStateException e) {
            System.err.println("Pipeline error: " + e.getMessage());
            return;
        }

        System.out.println("\n[Orchestrator] Transitioned to state: " + nextState);

        switch (nextState) {
            case INGESTED:
                ingestService.process(context);
                break;
            case ANALYZED:
                analysisService.process(context);
                break;
            case VISUALS_PROCESSED:
                visualsService.process(context);
                break;
            case AUDIO_TEXT_PROCESSED:
                audioTextService.process(context);
                break;
            case COMPLIANCE_CHECKED:
                complianceService.process(context);
                break;
            case PACKAGED:
                packagingService.process(context);
                break;
            case FINISHED:
                System.out.println("PIPELINE COMPLETED FOR: " + context.getMovieId());
                break;
            case FAILED:
                System.out.println("PIPELINE FAILED");
                break;
        }
    }
}