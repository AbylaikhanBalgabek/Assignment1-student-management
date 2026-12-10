
public class Main {
    public static void main(String[] args) {
        Student s=new Student("Ali",5,"Software Engineer");
        System.out.println(s.getMajor());
        s.addCredits(10);
        s.setGpa(3.5);
        s.setGpa(10);
        s.setCredits(20);
        System.out.println(s.getGpa());
        System.out.println(s.getCredits());
        System.out.println(s.isHonors());
        System.out.println(s.toString());
    }
}
