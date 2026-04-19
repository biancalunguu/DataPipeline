package model;

public class JobContext {
    private String movieId;
    private String inputFilePath;
    private boolean isValid;
    private boolean analysisComplete;

    public JobContext(String movieId, String inputFilePath) {
        this.movieId = movieId;
        this.inputFilePath = inputFilePath;
        this.isValid = false;
        this.analysisComplete = false;
    }

    public String getMovieId() {
        return movieId;
    }

    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }

    public String getInputFilePath() {
        return inputFilePath;
    }

    public void setInputFilePath(String inputFilePath) {
        this.inputFilePath = inputFilePath;
    }
}