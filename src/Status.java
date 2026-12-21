import java.time.LocalDateTime;
public class Status {
    public enum Condition{PENDING, UPCOMING, ACTIVE, OUTDATED, FINISHED}
    private Condition condition =  Condition.PENDING;
    public void update(Task task){
        if (task == null){
            throw new IllegalArgumentException("Không được bỏ trống task!");
        }
        LocalDateTime startTime = task.getStartTime();
        LocalDateTime endTime = task.getEndTime();
        LocalDateTime currentTime = LocalDateTime.now();
        if (task.isDone()){
            condition = Condition.FINISHED;
            return;
        }
        if (startTime == null && endTime == null){
            condition = Condition.PENDING;
        }
        else if (startTime != null && endTime == null){
            if (startTime.isAfter(currentTime)){
                condition = Condition.UPCOMING;
            }
            else if (startTime.isBefore(currentTime) || startTime.equals(currentTime)){
                condition = Condition.ACTIVE;
            }
        }
        else if (startTime == null && endTime != null){
            if (endTime.isAfter(currentTime) || endTime.equals(currentTime)){
                condition = Condition.ACTIVE;
            }
            else if (endTime.isBefore(currentTime)){
                condition = Condition.OUTDATED;
            }
        }
        else{
            if (startTime.isAfter(currentTime)){
                condition = Condition.UPCOMING;
            }
            else if ((startTime.isBefore(currentTime) && endTime.isAfter(currentTime)) || startTime.equals(currentTime) || endTime.equals(currentTime)){
                condition = Condition.ACTIVE;
            }
            else if (endTime.isBefore(currentTime)){
                condition = Condition.OUTDATED;
            }
        }
    }
    public Condition getCondition(){
        return condition;
    }
}
