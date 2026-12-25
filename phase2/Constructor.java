// package phase2;

class Student{
    String name;
    int age;
    Student(){}
    Student(String name,int age){
        this.name = name;
        this.age = age;
    }
    Student(Student obj){
        this.name = obj.name;
        this.age = obj.age;
    }

    void info(){
        System.out.println(name + " is " + age + " years old.");
    }
}

public class Constructor {
    public static void main(String[] arg){
        Student s1 = new Student("Aarav",20);

        Student s2 = new Student(s1); // way1 -> more recomended in case of deep copy
        
        // Student s2 = s1; // way2 -> This is called reference aliasing it is shallow copy

        // Student s2; // way3 -> This is called reference aliasing it is shallow copy
        // s2 = s1;

        // in way1 and way2 both object has shared copy on heap change by one will affect another copy
        
        s1.info();
        s2.info();
    }
}
