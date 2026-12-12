public class Student {
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String _name, int _id, String _major) {
        name = _name;
        id = _id;
        major = _major;
        gpa = 0.0;
        credits = 0;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setName(String _name) {
        name = _name;
    }

    public void setId(int _id) {
        id = _id;
    }

    public void setMajor(String _major) {
        major = _major;
    }

    public void setGpa(double _gpa) {
        if (_gpa >= 0.0 && _gpa <= 4.0) {
            gpa = _gpa;
        } else {
            System.out.println("Error: " + _gpa);
        }
    }

    public void setCredits(int _credits) {
        if (_credits >= 0) {
            credits = _credits;
        } else {
            System.out.println("Error: " + _credits);
        }
    }

    /*Вычисляет сколько кредитов у студента.*/
    public void addCredits(int c) {
        if (c >= 0) {
            credits = credits + c;
        } else {
            System.out.println("Error: " + c);
        }
    }

    /*Обновляет GPA студента, если он был изменёню */
    public void updateGPA(double newGPA) {
        if (newGPA >= 0.0 && newGPA <= 4.0) {
            gpa = newGPA;
        } else {
            System.out.println("Error: " + newGPA);
        }
    }

    /*Проверяет GPA студента выше ли чем 3.5*/
    public boolean isHonors() {
        return (gpa >= 3.5);
    }

    /*Выводит всю необходимую информацию о студенте*/
    @Override
    public String toString() {
        return "Name: " + name + " " + "Id: " + id + " " + "Major: " + major + " " + "GPA: " + gpa + " " + " Credits: " + credits;
    }
}
