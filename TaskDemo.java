import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Task {
    private String title;
    private boolean done;

    public Task(String title, boolean done) {
        this.title = title;
        this.done = done;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return done;
    }

    @Override
    public String toString() {
        return (done ? "[V] " : "[ ] ") + title;
    }
}

public class TaskDemo {
    public static void main(String[] args) {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("完成 Git 分支練習", true));
        tasks.add(new Task("複習 Java 集合與類別", false));
        tasks.add(new Task("建立第一個 API 專案", false));

        Map<String, Integer> summary = new HashMap<>();
        summary.put("done", 0);
        summary.put("todo", 0);

        for (Task t : tasks) {
            System.out.println(t);
            if (t.isDone()) {
                summary.put("done", summary.get("done") + 1);
            } else {
                summary.put("todo", summary.get("todo") + 1);
            }
        }

        System.out.println("已完成：" + summary.get("done") + "，待完成：" + summary.get("todo"));
    }
}