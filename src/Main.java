import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();

        System.out.println("=== 1. KIEM TRA TRANG THAI (STATUS) ===");

        // Constructor 3 tham so: khong co thoi gian -> PENDING
        Task taskPending = new Task("Doc sach", 1, "Khong gioi han thoi gian");
        testStatus("PENDING - Khong thoi gian", taskPending, Status.Condition.PENDING);

        // Constructor 4 tham so: chi co startTime
        Task taskUpcomingOnlyStart = new Task("Hop nhom", 2, "Bat dau sau 1 gio", now.plusHours(1));
        testStatus("UPCOMING - Chi co startTime o tuong lai", taskUpcomingOnlyStart, Status.Condition.UPCOMING);

        Task taskActiveOnlyStart = new Task("Viet bao cao", 3, "Da bat dau 1 gio truoc", now.minusHours(1));
        testStatus("ACTIVE - Chi co startTime o qua khu", taskActiveOnlyStart, Status.Condition.ACTIVE);

        // Constructor 5 tham so: chi co endTime (deadline)
        Task taskActiveOnlyEnd = new Task("Nop bai tap", 4, "Con han 2 gio", null, now.plusHours(2));
        testStatus("ACTIVE - Chi co endTime o tuong lai", taskActiveOnlyEnd, Status.Condition.ACTIVE);

        Task taskOutdatedOnlyEnd = new Task("Dong tien dien", 5, "Da tre han 1 gio", null, now.minusHours(1));
        testStatus("OUTDATED - Chi co endTime o qua khu", taskOutdatedOnlyEnd, Status.Condition.OUTDATED);

        // Constructor 5 tham so: du ca startTime va endTime
        Task taskUpcomingFull = new Task("Thi cuoi ky", 6, "Chua toi gio", now.plusHours(1), now.plusHours(3));
        testStatus("UPCOMING - Du 2 moc o tuong lai", taskUpcomingFull, Status.Condition.UPCOMING);

        Task taskActiveFull = new Task("Lam du an Java", 7, "Dang trong khung gio", now.minusHours(1), now.plusHours(1));
        testStatus("ACTIVE - Dang trong khung gio", taskActiveFull, Status.Condition.ACTIVE);

        Task taskOutdatedFull = new Task("Gui email", 8, "Da het han", now.minusHours(3), now.minusHours(1));
        testStatus("OUTDATED - Da qua khung gio", taskOutdatedFull, Status.Condition.OUTDATED);

        // Kiem tra do uu tien cua FINISHED (uu tien cao nhat)
        taskPending.setDone(true);
        testStatus("FINISHED - Task khong gio da xong", taskPending, Status.Condition.FINISHED);

        taskUpcomingFull.setDone(true);
        testStatus("FINISHED - Task chua toi gio nhung lam xong som", taskUpcomingFull, Status.Condition.FINISHED);

        taskOutdatedFull.setDone(true);
        testStatus("FINISHED - Task qua han nhung da xong", taskOutdatedFull, Status.Condition.FINISHED);

        System.out.println("\n=== 2. KIEM TRA CAP NHAT TREN CUNG 1 STATUS ===");
        Status tracker = new Status();
        Task dynamicTask = new Task("Tap the duc", 9, "Doi trang thai dong", now.minusMinutes(10), now.plusMinutes(50));
        tracker.update(dynamicTask);
        System.out.println("Truoc khi xong: " + tracker.getCondition());

        dynamicTask.setDone(true);
        tracker.update(dynamicTask);
        System.out.println("Sau khi xong:   " + tracker.getCondition());

        System.out.println("\n=== 3. KIEM TRA BAT LOI DAU VAO (VALIDATION) ===");
        testInvalidCase("Name la null", () ->
                new Task(null, 10, "Mo ta"));
        testInvalidCase("Name chi co khoang trang", () ->
                new Task("   ", 11, "Mo ta"));
        testInvalidCase("endTime truoc startTime", () ->
                new Task("Task loi gio", 12, "Mo ta", now.plusHours(2), now.plusHours(1)));
        testInvalidCase("Status.update(null)", () -> {
            Status s = new Status();
            s.update(null);
        });
    }

    private static void testStatus(String label, Task task, Status.Condition expected) {
        Status status = new Status();
        status.update(task);
        Status.Condition actual = status.getCondition();
        String result = (actual == expected) ? "[PASS]" : "[FAIL]";
        System.out.printf("%s %s -> mong doi: %s | thuc te: %s%n", result, label, expected, actual);
    }

    private static void testInvalidCase(String label, Runnable action) {
        try {
            action.run();
            System.out.printf("[FAIL] %s -> Khong nem loi nhu mong doi%n", label);
        } catch (IllegalArgumentException e) {
            System.out.printf("[PASS] %s -> Da bat dung loi: %s%n", label, e.getMessage());
        } catch (Exception e) {
            System.out.printf("[FAIL] %s -> Nem sai loai loi: %s (%s)%n",
                    label, e.getClass().getSimpleName(), e.getMessage());
        }
    }
}
