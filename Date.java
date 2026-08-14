/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lect6;

/**
 *
 * @author student
 */
public class Date {
    private int day;
    private int month;
    private int year;
    
    public Date (){
        this.day=14;
        this.month=8;
        this.year=2026;
    }
    public Date (int day, int month, int year){
        this.day=day;
        this.month=month;
        this.year=year;
    }
    
    @Override
    public String toString(){
        return String.format("%02d/%02d/%04d", this.day,this.month,this.year);
    }
}
