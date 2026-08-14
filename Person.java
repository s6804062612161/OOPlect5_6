/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lect6;

/**
 *
 * @author student
 */
public class Person extends objPerson {   
    private String name;
    private String surname;
    private int age;
    private Date bDate;
    
    public Person(){
        this.name = "unknow";
        this.surname = "unknow";
        this.age = 0;
        this.bDate = new Date();
    }
    public Person(String name, String surname){
        this.name=name;
        this.surname = surname;
    }
    
}
