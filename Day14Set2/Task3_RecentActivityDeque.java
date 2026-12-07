import java.util.*;

public class Task3_RecentActivityDeque {
    static class InventoryActivity {
        ArrayDeque<String> activityLog = new ArrayDeque<>();
        void addActivity(String activity) {
            activityLog.addFirst(activity);
            if (activityLog.size() > 10) activityLog.removeLast();
        }
        void display() {
            for (String activity : activityLog) System.out.println(activity);
        }
    }
    public static void main(String[] args) {
        InventoryActivity log = new InventoryActivity();
        for (int i=1; i<=12; i++) log.addActivity("Stock movement " + i);
        System.out.println("Last 10 stock movements:");
        log.display();
    }
}
