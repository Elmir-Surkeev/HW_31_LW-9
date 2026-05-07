public interface TaskState {
    void updateDescription (Task task, String newDescription);

    void changeStatus (Task task, Mark newMark);

    boolean canDelete();

    String getStateName();
}
