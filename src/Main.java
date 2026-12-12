
public class Main {
    public static void main(String[] args) {
        Student a=new Student("Ali",1,"Software Engineer");
        Student b=new Student("Thomas",2,"Computer Science");
        Student s=new Student("Kolya",3,"Big Data Analysis");
        Course c = new Course("ICT","Professor James",5);
        a.updateGPA(3.1);
        b.updateGPA(2.85);
        s.updateGPA(3.2);
        a.addCredits(5);
        b.addCredits(10);
        s.addCredits(0);
        System.out.println(a.toString());
        System.out.println(b.toString());
        System.out.println(s.toString());
        c.addStudent(a,0);
        c.addStudent(b,1);
        c.addStudent(s,2);
        System.out.println(c.courseAverageGPA());
        System.out.println(c.highestCreditStudent());
        System.out.println(c);
    }
}
