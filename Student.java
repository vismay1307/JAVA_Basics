


public class Student {
    private String name;
    private int rollNumber;
    private int age;
    private String course;
    private double marks;

    public String getName(){
        return name;
    }
    public int getRollNumber(){
        return rollNumber;
    }

    public int getAge(){
        return age;
    }
    public String getCourse(){
        return course;
    }
    public double getMarks(){
        return marks;
    }

    Student(String name,int rollNumber,int age,String course,double marks){
        this.name=name;
        this.rollNumber=rollNumber;
        this.age=age;
        this.course=course;
        this.marks=marks;
    }

    public String setAge(int Age){
        if(Age<0||Age>100){
            return "Enter Valid Age";
        }
        else{
            age=Age;
            return "Age Added SuccessFully";
        }
    }
    public String setMarks(int Marks){
        if(Marks<0||Marks>100){
            return "Enter Valid Marks";
        }
        else{
            marks=Marks;
            return "Marks Added SuccessFully";
        }
    }

    public void displayProfile(){
        System.out.println("Name"+name);
        System.out.println("Roll No"+rollNumber);
        System.out.println("AGe"+age);
        System.out.println("Course"+course);
        System.out.println("Marks"+marks);
    }

    public static void main(String[] args) {
        Student student = new Student("Vismay", 101, 23, "Java", 85.5);

    student.setAge(24);
    student.setMarks(95);

    student.displayProfile();
    }
}
