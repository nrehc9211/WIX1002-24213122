/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tutorial.pkg8;

/**
 *
 * @author User
 */
class Animal {
    private String name;

    Animal(){
        this.name = null;
    }

    Animal(String name){
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
class Student {
    private String contactNumber;

    Student(){
        this.contactNumber = null;
    }

    Student(String contactNumber){
        this.contactNumber = contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getContactNumber() {
        return contactNumber;
    }
}


public class T8Q1 {

    /**
     * @param args the command line arguments
     */
    public static void displayContactNumber(Student student) {
        if (student.getContactNumber() == null) {
            System.out.println("No contact number available.");
        } else {
            System.out.println("Contact Number: " + student.getContactNumber());
        }
    }
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.setContactNumber("123-456-7890");
        displayContactNumber(student1);

        Animal cat = new Animal();
        cat.setName("cat");
    }
    
}
