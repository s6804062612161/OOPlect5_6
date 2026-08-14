/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lect6;

/**
 *
 * @author student
 */
public class Account {
    private int id;
    private double balance;
    private double annualInterestRate;

    private Date bDate;
    private Person objPerson;
    
    public Account(){
        this.id=0;
        this.balance=0.0;
        this.annualInterestRate=0.0;
        this.objPerson= new Person();
        this.bDate = new Date();
    }
        
       
    
    public static void main(String[] args){
    
    }
}
