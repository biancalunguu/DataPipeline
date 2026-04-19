package statemachine;

public enum PipelineState {
    RECEIVED,
    INGESTED,
    ANALYZED,
    VISUALS_PROCESSED,
    AUDIO_TEXT_PROCESSED,
    COMPLIANCE_CHECKED,
    PACKAGED,
    FAILED,
    FINISHED
}