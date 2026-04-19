
import mediator.WorkflowOrchestrator;
import model.JobContext;

public class Main {
    public static void main(String[] args) {
        String movieId = "movie_101";
        String inputFilePath = "input/sample.mp4";

        JobContext context = new JobContext(movieId, inputFilePath);

        WorkflowOrchestrator orchestrator = new WorkflowOrchestrator(context);
        orchestrator.startPipeline();
    }
}