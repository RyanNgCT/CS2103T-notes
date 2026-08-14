public class Todo extends Task {
	private boolean isDone = false;

	public Todo(String description) {
		super(description);
	}

	public boolean isDone(){
		return isDone;
	}

	public void setDone(boolean newVal) {
		isDone = newVal;
	}
}
