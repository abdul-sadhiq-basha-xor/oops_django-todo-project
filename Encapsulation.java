package oops;
class Student {

    public String name;     
    private int marks;       

    
    
    public void set_marks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    }

    public int get_marks() {
        return marks;
    }

    public void check_result() {
        if (marks >= 35) {
            System.out.println(name + " is Passed...");
        } else {
            System.out.println(name + " is Faile.");
        }
    }
}


public class Encapsulation {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();
        s1.name = "Sadhiq";
        s1.set_marks(85);
        System.out.println(s1.name+" Marks: " + s1.get_marks());
        s1.check_result();
        
        s2.name="katta";
        //s2.marks  this will not work..error
        s2.set_marks(55);
        System.out.println(s2.name+" Marks: "+s2.get_marks());
        s2.check_result();
        
        
    }
}
