package statemachine;

import java.util.HashMap;
import java.util.Map;

public class StateMachine {
    private final Map<TransitionKey, PipelineState> transitions = new HashMap<>();
    private PipelineState currentState;

    public StateMachine(PipelineState initialState) {
        this.currentState = initialState;
        setupTransitions();
    }

    private void setupTransitions() {
        transitions.put(new TransitionKey(PipelineState.RECEIVED, PipelineEvent.INGEST), PipelineState.INGESTED);
        transitions.put(new TransitionKey(PipelineState.INGESTED, PipelineEvent.ANALYZE), PipelineState.ANALYZED);
        transitions.put(new TransitionKey(PipelineState.ANALYZED, PipelineEvent.PROCESS_VISUALS), PipelineState.VISUALS_PROCESSED);
        transitions.put(new TransitionKey(PipelineState.VISUALS_PROCESSED, PipelineEvent.PROCESS_AUDIO_TEXT), PipelineState.AUDIO_TEXT_PROCESSED);
        transitions.put(new TransitionKey(PipelineState.AUDIO_TEXT_PROCESSED, PipelineEvent.CHECK_COMPLIANCE), PipelineState.COMPLIANCE_CHECKED);
        transitions.put(new TransitionKey(PipelineState.COMPLIANCE_CHECKED, PipelineEvent.PACKAGE_FILES), PipelineState.PACKAGED);
        transitions.put(new TransitionKey(PipelineState.PACKAGED, PipelineEvent.COMPLETE), PipelineState.FINISHED);

        for (PipelineState state : PipelineState.values()) {
            if (state != PipelineState.FINISHED && state != PipelineState.FAILED) {
                transitions.put(new TransitionKey(state, PipelineEvent.REPORT_ERROR), PipelineState.FAILED);
            }
        }
    }

    public PipelineState transition(PipelineEvent event) {
        TransitionKey key = new TransitionKey(currentState, event);
        PipelineState nextState = transitions.get(key);

        if (nextState != null) {
            currentState = nextState;
            return currentState;
        } else {
            throw new IllegalStateException("Invalid transition from " + currentState + " with event " + event);
        }
    }

    public PipelineState getCurrentState() {
        return currentState;
    }
}
