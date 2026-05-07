public class InProgressState implements TaskState {

    @Override
    public void updateDescription(Task task, String newDescription) {
        System.out.println("Нельзя изменить описание");
    }

    @Override
    public void changeStatus(Task task, Mark newMark) {

        if (newMark == Mark.DONE){
            task.setState(new DoneState());
            System.out.println("Статус изменен на DONE");
        } else {
            System.out.println("Нельзя изменить статус");
        }
    }

    @Override
    public boolean canDelete() {
        return false;
    }

    @Override
    public String getStateName() {
        return "IN_PROGRESS";
    }
}
