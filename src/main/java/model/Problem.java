package model;

public class Problem {

    private int problemId;
    private String platform;
    private int problemNo;
    private String title;
    private String difficulty;
    private String topic;

    public Problem() {
    }

    public Problem(int problemId, String platform, int problemNo,
                   String title, String difficulty, String topic) {

        this.problemId = problemId;
        this.platform = platform;
        this.problemNo = problemNo;
        this.title = title;
        this.difficulty = difficulty;
        this.topic = topic;
    }

    public int getProblemId() {
        return problemId;
    }

    public void setProblemId(int problemId) {
        this.problemId = problemId;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public int getProblemNo() {
        return problemNo;
    }

    public void setProblemNo(int problemNo) {
        this.problemNo = problemNo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }
}