import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private final String title;
    private String description;
    private final LocalDateTime createDataTask;
    private final LocalDateTime finishDataTask;
    private Priority priority;
    private Mark mark;
    private transient TaskState state;
    private Status status;

    public Task(String title, String description, LocalDateTime createDataTask, LocalDateTime finishDataTask, Priority priority, Mark mark, Status status) {
        this.title = title;
        this.description = description;
        this.createDataTask = createDataTask;
        this.finishDataTask = finishDataTask;
        this.priority = priority;
        this.mark = mark;
        this.status = status;

        initState();
    }

    public void setMark(Mark mark) {
        this.mark = mark;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreateDataTask() {
        return createDataTask;
    }

    public LocalDateTime getFinishDataTask() {
        return finishDataTask;
    }

    public Priority getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

        return String.format("| %-30s | %-55s | %-15s | %-10s | %-22s | %-22s |",
                title,
                description,
                state.getStateName(),
                priority,
                createDataTask.format(formatter),
                finishDataTask.format(formatter)
        );
    }

    public void setState(TaskState state) {
        this.state = state;

        if (state instanceof NewState) {
            this.mark = Mark.NEW;
        } else if (state instanceof InProgressState) {
            this.mark = Mark.IN_PROGRESS;
        } else if (state instanceof DoneState) {
            this.mark = Mark.DONE;
        }
    }

    public TaskState getState() {
        return state;
    }


    private void initState() {
        switch (mark) {
            case NEW -> this.state = new NewState();
            case IN_PROGRESS -> this.state = new InProgressState();
            case DONE -> this.state = new DoneState();
        }
    }

    public void restoreState() {
        initState();
    }

    public void updateDescriptionByState(String description) {
        state.updateDescription(this, description);
    }

    public void changeStatus(Mark mark) {
        state.changeStatus(this, mark);
    }

    public boolean canDelete() {
        return state.canDelete();
    }

    public Mark getMark() {
        return mark;
    }
}
