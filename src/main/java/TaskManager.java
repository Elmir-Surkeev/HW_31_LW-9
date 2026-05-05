import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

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
            int choice = sc.nextInt();
            try {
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
        for(int i=0; i<10; i++){
            tasks.add(new Task("default", "def desk", now, now, Priority.LOW, Mark.IN_WORKING ));
            tasks.add(new Task("default", "def desk", now, now, Priority.LOW ));
        }
    }

    public void printAllTasks(List<Task> tasks){
        tasks.forEach(task -> System.out.println(task.toString()));
    }

    public void addNewTask(){
        Task newTask;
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
