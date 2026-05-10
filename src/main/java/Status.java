public enum Status {
    FINISH, UNFINISHED;
    public Status toggle(){
        if(this == FINISH){
            return UNFINISHED;
        }else {
            return FINISH;
        }
    }
}
