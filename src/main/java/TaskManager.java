import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class TaskManager {
    private LocalDateTime now = LocalDateTime.now();
    private List<Task> tasks = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    public void startApp() {

        //тип уже импортировали json ку
        addTasksForCheck();

        while (true) {
            System.out.println("Введите выборку" +
                    "\n 1 для отображения всех задач" +
                    "\n 2 для добавления новой задачи" +
                    "\n 3 для изменения задачи" +
                    "\n 4 для пометки задачи" +
                    "\n 5 удаления задачи" +

                    //Влад
                    "\n 6 сортировка ");
            try {
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice){
                    case 0:
                        break;
                    case 1:
                        System.out.println("Вывод всех задач");
                        printAllTasks(tasks);
                        break;
                    case 2:
                        System.out.println("Добавим новую задачу");
                        addNewTask();
                        break;
                    case 3:
                        System.out.println("Изменим данные введите название задания");
                        updateTask();
                        break;
                    case 4:
                        System.out.println("пометим задачу");
                        updateMark();
                        break;
                    default:
                        System.out.println("Введите корректное значение");

                }
            }catch (InputMismatchException e){
                System.out.println("Введите корректное значение");
                sc.nextLine();
            }

        }
    }


    public void addTasksForCheck(){
        tasks.add(new Task("default", "def desk", now, now, Priority.LOW, Mark.IN_WORKING ));
        tasks.add(new Task("super", "def desk", now, now, Priority.LOW ));
    }

    public void printAllTasks(List<Task> tasks){
        tasks.forEach(task -> System.out.println(task.toString()));
    }

    public void updateTask(){
        while(true){
            try {
                System.out.println("Введите имя задачи");
                String nameTask = sc.nextLine();

                boolean found = tasks.stream()
                        .filter(t -> t.getTitle().toLowerCase().contains(nameTask.toLowerCase()))
                        .peek(t -> {
                            System.out.println("Найдена: " + t.getTitle());
                            System.out.println("Введите новое описание:");
                            String newDesc = sc.nextLine();
                            t.setDescription(newDesc);
                            System.out.println("Успешно изменено на " + t.getDescription());
                        })
                        .count() > 0;

                if (!found){
                    System.out.println("Такой задачи не существует");
                }
                break;

            }catch (InputMismatchException e){
                System.out.println("Корректное значение введите");
                sc.nextLine();
            }
        }
    }

    public void updateMark(){
        while(true){
            try {
                System.out.println("Введите имя задачи");
                String nameTask = sc.nextLine();

                boolean found = tasks.stream()
                        .filter(t -> t.getTitle().toLowerCase().contains(nameTask.toLowerCase()))
                        .peek(t -> {
                            System.out.println("Найдена: " + t.getTitle());
                            System.out.println("Введите метку");
                            System.out.println("1 для метки NEW" +
                                    "\n 2 для метки IN_WORKING" +
                                    "\n 3 для метки FINISHED");
                            while(true){
                                try {
                                    int choiceMark = sc.nextInt();
                                    sc.nextLine();
                                    switch (choiceMark){
                                        case 0:
                                            System.out.println("Вы вышли");
                                            break;
                                        case 1:
                                            t.setMark(Mark.NEW);
                                            break;
                                        case 2:
                                            t.setMark(Mark.IN_WORKING);
                                            break;
                                        case 3:
                                            t.setMark(Mark.FINISHED);
                                            break;
                                        default:
                                            System.out.println("Есть только выведенные метки");
                                            continue;
                                    }
                                    break;

                                }catch (InputMismatchException e){
                                    System.out.println("Введите корректно");
                                    sc.nextLine();
                                }
                            }

                            System.out.println("Успешно изменено на " + t.getMark());
                        })
                        .count() > 0;

                if (!found){
                    System.out.println("Такой задачи не существует");
                }
                break;

            }catch (InputMismatchException e){
                System.out.println("Корректное значение введите");
                sc.nextLine();
            }
        }
    }


    public void addNewTask(){
        System.out.println("Введите название задачи");
        String nameTask = sc.nextLine();

        System.out.println("Введите описание задачи");
        String deskTask = sc.nextLine();

        System.out.println("Введите приоритет задачи HIGH, LOW, MEDIUM");
        Priority priority = Priority.valueOf(sc.nextLine());

        tasks.add(new Task(nameTask, deskTask, now, now, priority, Mark.NEW));
        List<Task> forSortedByPriority = new ArrayList<>();
        //forSortedByPriority.метод сортировки у Влада взять
        printAllTasks(forSortedByPriority);
    }

}
