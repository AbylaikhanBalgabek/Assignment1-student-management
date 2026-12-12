public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String _courseName, String _instructor, int arraysize) {
        courseName = _courseName;
        instructor = _instructor;
        students = new Student[arraysize];
    }
    /*Добавляет нового студента*/
    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Error: " + index);
        }
    }
    /*Считает среднее кол-во GPA студентов*/
    public double courseAverageGPA() {
        double sum = 0.0;
        int cnt = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                cnt += 1;
                sum += students[i].getGpa();
            }
        }
        if (cnt == 0) {
            System.out.println(0.0);
        }
        double res = sum / cnt;
        return res;
    }
    /*Определяет студента у которого самый высокий GPA*/
    public Student highestCreditStudent() {
        Student max_credit = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] == null) {
                continue;
            }
            if (max_credit == null) {
                max_credit = students[i];
            } else if (max_credit != null) {
                if (max_credit.getCredits() < students[i].getCredits()) {
                    max_credit = students[i];
                }
            }
        }
        return max_credit;
    }
    /*Выводит Итог по Курсу*/
    @Override
    public String toString() {
        int cnt = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                cnt += 1;
            }
        }
        return "CourseName: " + courseName + " , " + "Instructor: " + instructor + " , " + "Count of students: " + cnt;
    }
}