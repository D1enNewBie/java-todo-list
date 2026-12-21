import java.time.LocalDateTime;
public class Task {
    private String name;
    private final int id;
    private String description;
    private boolean isDone;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    Task (String name, int id, String description){
        this (name, id, description, null, null);
    }
    Task (String name, int id, String description, LocalDateTime time) {
        this(name, id, description, time, null);
    }
    Task (String name, int id, String description, LocalDateTime startTime, LocalDateTime endTime){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Không được để trống tên!");
        }
        if (startTime != null && endTime != null && endTime.isBefore(startTime)){
            throw new IllegalArgumentException("Thời gian kết thúc không được xảy ra trước thời gian bắt đầu!");
        }
        this.name = name;
        this.id = id;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        isDone = false;
    }
    public LocalDateTime getStartTime(){
        return startTime;
    }
    public LocalDateTime getEndTime(){
        return endTime;
    }
    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    public String getDescription() {
        return description;
    }
    public boolean isDone(){
        return isDone;
    }
    public void setDone(boolean done) {
        this.isDone = done;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setDescription(String description){
        this.description = description;
    }
}

