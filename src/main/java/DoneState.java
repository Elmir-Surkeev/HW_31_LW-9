 public class DoneState implements TaskState {

     @Override
     public void updateDescription(Task task, String newDescription) {
         System.out.println("Нельзя изменить описание");
     }

     @Override
     public void changeStatus(Task task, Mark newMark) {
         System.out.println("Статус менять нельзя");
     }

     @Override
     public boolean canDelete() {
         return false;
     }

     @Override
     public String getStateName() {
         return "DONE";
     }
 }
