public class NewState implements TaskState{

    @Override
    public void updateDescription(Task task, String newDescription) {
        task.setDescription(newDescription);
        System.out.println("Описание обновлено");
    }

    @Override
    public void changeStatus(Task task, Mark newMark) {
        if (newMark == Mark.IN_PROGRESS){
            task.setState(new InProgressState());
            System.out.println("Статус изменен на IN_PROGRESS");
        } else {
            System.out.println("Нельзя изменить статус");
        }
    }

    @Override
    public boolean canDelete() {
        return true;
    }

    @Override
    public String getStateName() {
        return "NEW";
    }
}
