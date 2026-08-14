public class Deadline extends Todo {
	private String by;

	public Deadline(String description, String by) {
		super(description);
		this.by = by;							
	}

	public String getBy() {
		return by;
	}

	public void setBy(String newBy) {
		by = newBy;
	}
}
