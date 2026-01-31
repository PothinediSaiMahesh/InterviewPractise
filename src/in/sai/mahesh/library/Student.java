package in.sai.mahesh.library;

public class Student implements Comparable<Student> {
	
	int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int compareTo(Student s) {
        return Double.compare(s.marks, this.marks);
    }
}