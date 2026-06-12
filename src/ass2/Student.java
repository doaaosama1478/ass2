/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ass2;
import java.io.Serializable;
import java.time.Year;
import java.util.ArrayList;

/**
 *
 * @author hp
 */

    


public class Student implements Serializable {

    private String id;
    private String name;
    private String gender;
    private ArrayList<String> programmingLanguages = new ArrayList<>();

    public static int counter = 0;

    public Student(String name, String gender) {
        this.name = name;
        this.gender = gender;

        String prefix = gender.equals("male") ? "1" : "2";
        this.id = prefix + Year.now().getValue() + String.format("%04d", counter++);
    }

    // getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public ArrayList<String> getProgrammingLanguages() {
        return programmingLanguages;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setProgrammingLanguages(ArrayList<String> programmingLanguages) {
        this.programmingLanguages = programmingLanguages;
    }

    @Override
    public String toString() {
        return name + " - " + id;
    }
}

