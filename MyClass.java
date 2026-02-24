import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class MyClass{

    public static void main(String args[]) throws Exception {
        System.out.println("Java is running");

        Student student = new Student();
        student.name = "Gunjan";
        student.Age = 23;
        student.Address = "India";

        String filePath = "C:\\Users\\gunja\\OneDrive\\Desktop\\JavaOutputFile.txt";
        // Serialization
        FileOutputStream fileOutStrm = new FileOutputStream(filePath);
        ObjectOutputStream objOutStrm = new ObjectOutputStream(fileOutStrm);

        objOutStrm.writeObject(student);
        objOutStrm.flush();
        objOutStrm.close();

        System.out.println("Object written successfully!");
        //Deserialization
        System.out.println("Deserialization of object started..");
        FileInputStream fileInpStrm = new FileInputStream(filePath);
        ObjectInputStream objInpStrm = new ObjectInputStream(fileInpStrm);
        Student S1 = new Student();
        S1 = (Student)objInpStrm.readObject();
        objInpStrm.close();
        System.out.println("Deserialization of Completed");
        System.out.println("Student Name: "+S1.name+" Age: "+S1.Age+" Adress: "+S1.Address);
    }

    public static class Student implements Serializable {
        String name;
        int Age;
        String Address;
    }
}