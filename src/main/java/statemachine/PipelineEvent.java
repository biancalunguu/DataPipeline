package statemachine;

public enum PipelineEvent {
    INGEST,
    ANALYZE,
    PROCESS_VISUALS,
    PROCESS_AUDIO_TEXT,
    CHECK_COMPLIANCE,
    PACKAGE_FILES,
    COMPLETE,
    REPORT_ERROR
}
