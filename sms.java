import java.util.Scanner;


public class sms {
    private String studentName;
    private int rollNumber;
    private int marks;

    sms(String studentName,int rollNumber,int marks){
        this.studentName=studentName;
        this.rollNumber=rollNumber;
        this.marks=marks;

    }

    public  String getStudentName(){
        return studentName;
    }

    public int getStudentRollNumber(){
        return rollNumber;
    }
    public int getMarks(){
        return marks;
    }

    public String setMarks(int mrks){

        if(mrks<0||mrks>100){
            return "Invalid Marks";
        }
        else{
            marks=mrks;
            return "marks updated successfully";
        }

    }

    public String calculateGrade(int marks){
        if(marks>=90){
            return "A";
        }else
            if(marks>=75){
            return "B";
        }else
            if(marks>=60){
            return "C";
        }else
            if(marks>=35){
            return "D";
        }else{
            return "F";
        }
    } 

    public void displayDetails(){
        System.out.println("studentName"+studentName);
        System.out.println("Roll Number"+rollNumber);
        System.out.println("Marks"+marks);
        System.out.println("Grade"+calculateGrade(marks));
    }


    public static void main(String[] args) {
        sms student=new sms("Vismay", 101, 85);
        student.setMarks(90);
        student.setMarks(150);

        student.displayDetails();
    }
}
