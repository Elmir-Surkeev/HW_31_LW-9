import java.time.LocalDateTime;

public class Task {
    private final String title;
    private String description;
    private final LocalDateTime createDataTask;
    private final LocalDateTime finishDataTask;
    private Priority priority;
    private Mark mark;


    //Перегрузка конструкторов ps удалить нижний когда подключим tasks.json file
    public Task(String title, String description, LocalDateTime createDataTask, LocalDateTime finishDataTask, Priority priority) {
        this.title = title;
        this.description = description;
        this.createDataTask = createDataTask;
        this.finishDataTask = finishDataTask;
        this.priority = priority;
        this.mark = Mark.DEFAULT;
    }

    public Task(String title, String description, LocalDateTime createDataTask, LocalDateTime finishDataTask, Priority priority, Mark mark) {
        this.title = title;
        this.description = description;
        this.createDataTask = createDataTask;
        this.finishDataTask = finishDataTask;
        this.priority = priority;
        this.mark = mark;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setMark(Mark mark) {
        this.mark = mark;
    }

    public Mark getMark() {
        return mark;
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
                mark,
                priority,
                createDataTask.toString().replace("T", " ") // Убираем лишнюю T из даты
        );
    }
}
