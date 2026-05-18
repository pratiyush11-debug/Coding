import java.util.*;
public class objectAndClass_10 {
    public static class Student{
        String name;
        int rollno;
        double percentage;
         static int schoolname;
         final  String schname="lghs";
        public Student(){

        }
        public Student(String name,int roll,double percent){
            this.name=name;

            rollno=roll;
            percentage=percent;

           schoolname++;

        }

    }
    public static void main(String[] args) {
        Student s1=new Student("pratiyush",11,100.00);
        System.out.println(s1.name +" " + s1.rollno + s1.schname);
        System.out.println(s1.schoolname );
         Student s2=new Student("pratiyush",11,100.00);
         System.out.println(s2.schoolname);

        // s1.name="pratiyush";
        // s1.rollno=22;
        // s1.percentage=39.00;

        // Student s2=new Student();
        // s2.name="revanth";
        // System.out.println(s1.name +  " " + s2.name);

        
    }
    
}
