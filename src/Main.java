
public class Main {
    public static void main(String[] args) {
        Student[] students= new Student[5];
        Student a = new Student("Ali", 1, "Software Engineer");
        Student b = new Student("Thomas", 2, "Computer Science");
        Student s = new Student("Kolya", 3, "Big Data Analysis");
        Student d=new Student("Ivan",4,"Cybersecurity");
        Student e=new Student("Kairat",5,"Software Engineer");
        students[0]=a;
        students[1]=b;
        students[2]=s;
        students[3]=d;
        students[4]=e;
        Course c = new Course("ICT", "Professor James", 5);
        a.updateGPA(3.1);
        b.updateGPA(2.85);
        s.updateGPA(3.2);
        d.updateGPA(4.0);
        e.updateGPA(4.0);
        a.addCredits(5);
        b.addCredits(10);
        s.addCredits(0);
        d.addCredits(20);
        e.addCredits(15);
        System.out.println(a.toString());
        System.out.println(b.toString());
        System.out.println(s.toString());
        c.addStudent(a, 0);
        c.addStudent(b, 1);
        c.addStudent(s, 2);
        System.out.println("Highest Credit Student: "+c.highestCreditStudent());
        System.out.println(c);
        System.out.println("Total Credits: "+totalCredits(students));
        System.out.println("Count of Honors: "+countHonors(students));
        System.out.println("Best Student: "+getTopStudent(students));
        System.out.println("Average GPA: "+c.courseAverageGPA());
    }
    /*Вычисляет общее кол-во кредитов студентов*/
    public static int totalCredits(Student[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=null){
                sum+=arr[i].getCredits();
            }
        }
        return sum;
    }
    /*Считает кол-во студентов у которых GPA больше 3.5*/
    public static int countHonors(Student[] arr){
        int cnt=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=null&&arr[i].isHonors()){
                cnt+=1;
            }
        }
        return cnt;
    }
    /*Определяет лучшего студента*/
    public static Student getTopStudent(Student[] arr){
        Student max_gpa=null;
        for(int i=0;i< arr.length;i++){
            if(arr[i]==null){
                continue;
            }
            if(max_gpa==null){
                max_gpa=arr[i];
            }else{
                if(max_gpa.getGpa()<arr[i].getGpa()){
                    max_gpa=arr[i];
                }
            }
        }
        return max_gpa;
    }
}
