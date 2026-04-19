package statemachine;

public record TransitionKey(PipelineState currentState, PipelineEvent event) {

}
