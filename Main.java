//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
class CampusLifeApp {

    static class Course {
        private String name;
        private String instructor;
        private int credits;

        public Course(String name, String instructor, int credits) {
            this.name = name;
            this.instructor = instructor;
            this.credits = credits;
        }
        public String getName() {
            return name;
        }

        public String toString() {
            return "Course{name='" + name + "', instructor='" + instructor + "', credits=" + credits + "}";
        }
    }

    static abstract class PlanItem {
        protected String title;
        protected Course course;
        protected int estimatedHours;
        protected int daysLeft;
        protected boolean completed;

        public PlanItem(String title, Course course, int estimatedHours, int daysLeft) {
            this.title = title;
            this.course = course;
            this.estimatedHours = estimatedHours;
            this.daysLeft = daysLeft;
            this.completed = false;
        }
        public void markCompleted() {
            completed = true;
        }
        public boolean isCompleted() {
            return completed;
        }
        public int getEstimatedHours() {
            return estimatedHours;
        }
        public String getTitle() {
            return title;
        }
        public abstract int calculateUrgency();
        public abstract String toString();
    }

    static class AssignmentTask extends PlanItem {
        public AssignmentTask(String title, Course course, int estimatedHours, int daysLeft) {
            super(title, course, estimatedHours, daysLeft);
        }
        @Override
        public int calculateUrgency() {
            if (completed) return 0;
            return daysLeft <= 2 ? 10 : 5;
        }
        @Override
        public String toString() {
            return "Assignment{title='" + title +
                    "', course='" + course.getName() +
                    "', hours=" + estimatedHours +
                    ", dueIn=" + daysLeft +
                    ", urgency=" + calculateUrgency() +
                    ", completed=" + completed + "}";
        }
    }

    static class ExamPreparation extends PlanItem {

        public ExamPreparation(String title, Course course, int estimatedHours, int daysLeft) {
            super(title, course, estimatedHours, daysLeft);
        }
        @Override
        public int calculateUrgency() {
            if (completed) return 0;
            return daysLeft <= 1 ? 15 : 7;
        }
        @Override
        public String toString() {
            return "ExamPrep{title='" + title +
                    "', course='" + course.getName() +
                    "', hours=" + estimatedHours +
                    ", daysLeft=" + daysLeft +
                    ", urgency=" + calculateUrgency() +
                    ", completed=" + completed + "}";
        }
    }

    static class ClubEvent extends PlanItem {
        public ClubEvent(String title, Course course, int estimatedHours, int daysLeft) {
            super(title, course, estimatedHours, daysLeft);
        }
        @Override
        public int calculateUrgency() {
            if (completed) return 0;
            return daysLeft == 0 ? 8 : 3;
        }
        @Override
        public String toString() {
            return "ClubEvent{title='" + title +
                    "', course='" + course.getName() +
                    "', duration=" + estimatedHours +
                    ", daysLeft=" + daysLeft +
                    ", urgency=" + calculateUrgency() +
                    ", completed=" + completed + "}";
        }
    }
    //main

    public static void main(String[] args) {
        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course math = new Course("Discrete Math", "Dr. Max", 5);
        ArrayList<PlanItem> items = new ArrayList<>();
        items.add(new AssignmentTask("Lab 1", oop, 3, 1));
        items.add(new ExamPreparation("Midterm Exam", math, 5, 1));
        items.add(new ClubEvent("Programming Club", oop, 2, 3));

        items.get(0).markCompleted();

        System.out.println("PLAN ITEMS:");
        for (PlanItem item : items) {
            System.out.println(item);
        }
        int totalHours = 0;
        PlanItem mostUrgent = null;
        int maxUrgency = -1;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
            }
            if (item.calculateUrgency() > maxUrgency) {
                maxUrgency = item.calculateUrgency();
                mostUrgent = item;
            }
        }
        System.out.println("\nTotal remaining hours: " + totalHours);
        if (mostUrgent != null) {
            System.out.println("Most urgent item: " + mostUrgent.getTitle());
        }
    }
}