import java.util.*;

class Course {
    private int courseId;
    private String courseName;
    private String courseAdmin;
    private int quiz;
    private int handson;

    public Course(int courseId, String courseName, String courseAdmin, int quiz, int handson) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseAdmin = courseAdmin;
        this.quiz = quiz;
        this.handson = handson;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseAdmin() {
        return courseAdmin;
    }

    public int getQuiz() {
        return quiz;
    }

    public int getHandson() {
        return handson;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseAdmin(String courseAdmin) {
        this.courseAdmin = courseAdmin;
    }

    public void setQuiz(int quiz) {
        this.quiz = quiz;
    }

    public void setHandson(int handson) {
        this.handson = handson;
    }
}

public class CourseProgram {

    public static int findAvgOfQuizByAdmin(Course[] arr, String admin) {
        int sum = 0;
        int count = 0;

        for (Course c : arr) {
            if (c.getCourseAdmin().equalsIgnoreCase(admin)) {
                sum += c.getQuiz();
                count++;
            }
        }

        if (count == 0)
            return 0;

        return sum / count;
    }

    public static Course[] sortCourseByHandsOn(Course[] arr, int handson) {

        int count = 0;

        for (Course c : arr) {
            if (c.getHandson() < handson)
                count++;
        }

        if (count == 0)
            return null;

        Course result[] = new Course[count];

        int index = 0;

        for (Course c : arr) {
            if (c.getHandson() < handson) {
                result[index++] = c;
            }
        }

        for (int i = 0; i < result.length - 1; i++) {
            for (int j = 0; j < result.length - 1 - i; j++) {
                if (result[j].getHandson() > result[j + 1].getHandson()) {

                    Course temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;

                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Course arr[] = new Course[4];

        for (int i = 0; i < 4; i++) {

            int id = sc.nextInt();
            sc.nextLine();

            String name = sc.nextLine();
            String admin = sc.nextLine();

            int quiz = sc.nextInt();
            sc.nextLine();
            int handson = sc.nextInt();
            sc.nextLine();

            arr[i] = new Course(id, name, admin, quiz, handson);

        }

        String admin = sc.nextLine();
        int handson = sc.nextInt();

        int avg = findAvgOfQuizByAdmin(arr, admin);

        if (avg == 0)
            System.out.println("No Course found");
        else
            System.out.println(avg);

        Course result[] = sortCourseByHandsOn(arr, handson);

        if (result == null)
            System.out.println("No Course found with mentioned attributes.");
        else {

            for (Course c : result) {
                System.out.println(c.getCourseName());
            }

        }
sc.close();
    }

}