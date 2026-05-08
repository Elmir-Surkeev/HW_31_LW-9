import java.time.LocalDateTime;

public class Task {
    private final String title;
    private String description;
    private final LocalDateTime createDataTask;
    private final LocalDateTime finishDataTask;
    private Priority priority;
    private Mark mark;
    private transient TaskState state;

    public Task(String title, String description, LocalDateTime createDataTask, LocalDateTime finishDataTask, Priority priority, Mark mark) {
        this.title = title;
        this.description = description;
        this.createDataTask = createDataTask;
        this.finishDataTask = finishDataTask;
        this.priority = priority;
        this.mark = mark;

        initState();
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
        // Вы можете изменить формат даты, если это необходимо
        return String.format("Задача: %s | Описание %s| Статус: %s | Приоритет: %s | Создана: %s",
                title,
                description,
                state.getStateName(),
                priority,
                createDataTask.toString().replace("T", " ") // Убираем лишнюю T из даты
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
