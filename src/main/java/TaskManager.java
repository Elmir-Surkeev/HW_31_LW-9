import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class TaskManager {
    private List<Task> tasks = JsonStorage.load();
    private final Scanner sc = new Scanner(System.in);

    public void startApp() {

        while (true) {
            System.out.println("Введите выборку" +
                    "\n 0 для выхода из приложения" +
                    "\n 1 для отображения всех задач" +
                    "\n 2 для добавления новой задачи" +
                    "\n 3 для изменения задачи" +
                    "\n 4 для пометки задачи" +
                    "\n 5 удаления задачи" +
                    "\n 6 сортировка " +
                    "\n 7 изменения статуса задачи (завершения или не завершенной)");
            try {
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 0:
                        return;
                    case 1:
                        printAllTasks(tasks);
                        break;
                    case 2:
                        addNewTask();
                        break;
                    case 3:
                        updateTask();
                        break;
                    case 4:
                        updateMark();
                        break;
                    case 5:
                        deleteTask();
                        break;
                    case 6:
                        sortTasks();
                        break;
                    case 7:
                        toggleTask();
                        break;
                    default:
                        System.out.println("Введите корректное значение");

                }
            } catch (InputMismatchException e) {
                System.out.println("Введите корректное значение");
                sc.nextLine();
            }

        }
    }
    public void toggleTask() {
        System.out.println("Введите имя задачи");
        String nameTask = sc.nextLine();

        tasks.stream()
                .filter(task -> task.getTitle().equals(nameTask))
                .findFirst()
                .ifPresentOrElse(task -> {
                    task.getStatus().toggle();
                    saveTasks();
                    System.out.println("Задача изменила статус " + task.getTitle());
                }, () -> System.out.println("Задача не найдена"));
    }

    private void saveTasks() {
        JsonStorage.save(tasks);
    }

    public void printAllTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст");
            return;
        }

        String format = "| %-30s | %-55s | %-15s | %-10s | %-22s | %-58s |";
        String line = "-".repeat(190);

        System.out.printf(format + "%n", "Задача", "Описание", "Статус", "Приоритет", "Создана", "Дедлайн");
        System.out.println(line);

        tasks.forEach(task -> {
            if (task.getFinishDataTask().isBefore(LocalDateTime.now())
                    && task.getMark() != Mark.DONE) {
                System.out.println(task + "Задача просрочена");
                if (task.getStatus() != Status.FINISH ){
                    System.out.println(task+ "Задача просрочена" + "✅ Завершена");
                }
                if (task.getStatus() != Status.UNFINISHED ){
                    System.out.println(task+ "Задача просрочена" + "Не завершена");
                }

            }
            if (task.getStatus() != Status.FINISH ){
                System.out.println(task + "✅ Завершена");
            }
            else {
                System.out.println(task);
            }
        });

        System.out.println(line);
    }

    public void updateTask() {
        while (true) {
            try {
                System.out.println("Введите имя задачи");
                String nameTask = sc.nextLine();

                boolean found = tasks.stream()
                        .filter(t -> t.getTitle().toLowerCase().contains(nameTask.toLowerCase()))
                        .peek(t -> {
                            System.out.println("Найдена: " + t.getTitle());
                            System.out.println("Введите новое описание:");
                            String newDesc = sc.nextLine();
                            t.updateDescriptionByState(newDesc);
                            saveTasks();
                            System.out.println("Успешно изменено на " + t.getDescription());
                        })
                        .count() > 0;

                if (!found) {
                    System.out.println("Такой задачи не существует");
                }
                break;

            } catch (InputMismatchException e) {
                System.out.println("Корректное значение введите");
                sc.nextLine();
            }
        }
    }

    public void updateMark() {
        while (true) {
            try {
                System.out.println("Введите имя задачи");
                String nameTask = sc.nextLine();

                boolean found = tasks.stream()
                        .filter(t -> t.getTitle().toLowerCase().contains(nameTask.toLowerCase()))
                        .peek(t -> {
                            System.out.println("Найдена: " + t.getTitle());
                            System.out.println("Введите метку");
                            System.out.println("1 для метки NEW" +
                                    "\n 2 для метки IN_PROGRESS" +
                                    "\n 3 для метки DONE" +
                                    "\n 0 для выхода из программы");
                            boolean exit = false;
                            while (!exit) {
                                try {
                                    int choiceMark = sc.nextInt();
                                    sc.nextLine();
                                    switch (choiceMark) {
                                        case 0:
                                            exit = true;
                                            System.out.println("Вы вышли");
                                            break;
                                        case 1:
                                            t.changeStatus(Mark.NEW);
                                            saveTasks();
                                            break;
                                        case 2:
                                            t.changeStatus(Mark.IN_PROGRESS);
                                            saveTasks();
                                            break;
                                        case 3:
                                            t.changeStatus(Mark.DONE);
                                            saveTasks();
                                            break;
                                        default:
                                            System.out.println("Есть только выведенные метки");
                                            continue;
                                    }
                                    break;

                                } catch (InputMismatchException e) {
                                    System.out.println("Введите корректно");
                                    sc.nextLine();
                                }
                            }

                            System.out.println("Успешно изменено на " + t.getState().getStateName());
                        })
                        .count() > 0;

                if (!found) {
                    System.out.println("Такой задачи не существует");
                }
                break;

            } catch (InputMismatchException e) {
                System.out.println("Корректное значение введите");
                sc.nextLine();
            }
        }
    }


    public void addNewTask() {
        System.out.println("Добавим новую задачу");

        System.out.println("Введите название задачи");
        String nameTask = sc.nextLine();

        System.out.println("Введите описание задачи");
        String deskTask = sc.nextLine();

        Priority priority;

        while (true) {
            System.out.println("Введите приоритет HIGH, MEDIUM, LOW");
            try {

                priority = Priority.valueOf(sc.nextLine().trim().toUpperCase());

                break;

            } catch (IllegalArgumentException e) {
                System.out.println("Неверный приоритет");
            }
        }

        LocalDateTime finishDate;

        while (true) {
            try {

                System.out.println("Введите дату завершения в формате dd.MM.yyyy:");
                String date = sc.nextLine();

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                finishDate = java.time.LocalDate.parse(date, formatter).atStartOfDay();

                if (finishDate.isBefore(LocalDateTime.now())) {
                    System.out.println("Дата не может быть в прошлом");
                    continue;
                }
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Неверный формат даты");
            }
        }

        LocalDateTime now = LocalDateTime.now();
        tasks.add(new Task(nameTask, deskTask, now, finishDate, priority, Mark.NEW, Status.UNFINISHED));

        saveTasks();
        printAllTasks(sortByPriority(tasks));

    }

    public void deleteTask() {
        while (true) {
            System.out.println("Введите имя задачи");
            String nameTask = sc.nextLine();

            Task foundTask = tasks.stream()
                    .filter(t -> t.getTitle().equalsIgnoreCase(nameTask))
                    .findFirst()
                    .orElse(null);

            if (foundTask == null) {
                System.out.println("Такой задачи не существует, попробуйте снова");
                continue;
            }

            if (!foundTask.canDelete()) {
                System.out.println("Нельзя удалить задачу в состоянии " + foundTask.getState().getStateName());
                return;
            }

            tasks.remove(foundTask);
            saveTasks();
            System.out.println("Задача удалена");
            break;
        }
    }

    public void sortTasks() {

        System.out.println("""
                
                Выберите сортировку:
                1 по приоритету
                2 по дате создания
                3 по описанию
                4 по ключевому слову
                5 для сортировки по дедлайну
                """);

        try {
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    printAllTasks(sortByPriority(tasks));
                    break;
                case 2:
                    printAllTasks(sortByCreateDate(tasks));
                    break;
                case 3:
                    printAllTasks(sortByDescription(tasks));
                    break;
                case 4:
                    printAllTasks(sortByPriority(sortByFindKeyWords()));
                    break;
                case 5:
                    printAllTasks(sortByData());
                    break;
                default:
                    System.out.println("Нет такой сортировки");
            }
        } catch (InputMismatchException e) {
            System.out.println("Введите корректное значение");
            sc.nextLine();
        }
    }

    public List<Task> sortByFindKeyWords() {
        System.out.println("Введите ключевое слово то есть слово в описаний или в заголовке задачи");
        String keyWord =  sc.nextLine().toLowerCase().trim();

        return tasks.stream()
                .filter(task -> task.getDescription().toLowerCase().contains(keyWord) || task.getTitle().toLowerCase().contains(keyWord))
                .collect(Collectors.toList());
    }


    public List<Task> sortByData() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        LocalDateTime deadlineTo = null;

        while (true) {
            System.out.print("Дедлайн ДО (dd.MM.yyyy, или Enter): ");
            String deadlineStr = sc.nextLine().trim();

            if (deadlineStr.isEmpty()) {
                break;
            }

            try {
                deadlineTo = LocalDate.parse(deadlineStr, fmt).atTime(23, 59, 59);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Неверный формат! Введите дату в формате dd.MM.yyyy (например: 25.01.2024)");
            }
        }

        LocalDateTime finalDeadlineTo = deadlineTo;

        return sortByDescription(this.tasks).stream()
                .filter(task -> finalDeadlineTo == null || !task.getFinishDataTask().isAfter(finalDeadlineTo))
                .collect(Collectors.toList());
    }


    private List<Task> sortByPriority(List<Task> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getPriority))
                .toList();

    }


    private List<Task> sortByCreateDate(List<Task> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getCreateDataTask))
                .toList();

    }

    private List<Task> sortByDescription(List<Task> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getDescription))
                .toList();
    }
}
