public class Task {

    private String desc;

    private int id;

    private boolean completed;

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Task(String desc, int id, boolean completed) {
        this.desc = desc;
	this.id = id;
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "$ Task [desc = " + desc + ", id = " + id + ", completed = " + completed + "]";
    }

    
}
