import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JsonStorage {
    private static final String FILE_NAME = "src/main/data/tasks.json";

    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
            .setPrettyPrinting()
            .create();
    public static void save(List<Task> tasks){

        try (FileWriter writer = new FileWriter(FILE_NAME)){

            gson.toJson(tasks, writer);
        } catch (Exception e){
            System.out.println("Ошибка сохранения");
        }
    }

    public static List<Task> load() {

        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                System.out.println("Список задач пока пуст.");
                System.out.println("Создайте первую задачу.");

                return new ArrayList<>();
            }

            FileReader reader = new FileReader(FILE_NAME);

            Type taskListType = new TypeToken<List<Task>>() {}.getType();

            List<Task> tasks = gson.fromJson(reader, taskListType);

            if (tasks != null) {
                tasks.forEach(Task::restoreState);
            }

            return tasks != null ? tasks : new ArrayList<>();

        } catch (Exception e){
            System.out.println("Ошибка загрузки");

            return new ArrayList<>();
        }
    }
}
