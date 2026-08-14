
package lect6;
import java.util.Date;

class Account{
    private int id;
    private double balance;
    private double annualInterestRate;
    private Date dateCreated;
    
    public Account (){
        this.id = 0;
        this.balance= 0;
        this.annualInterestRate=0;
        this.dateCreated = new Date();
    }
    public Account(int id, double balance ){
        this();
        this.id=id;
        this.balance=balance;
    }
    public int getId(){
        return this.id;
    }
    public void setId(int id){
        this.id = id;
    }
    public double getbalance(){
        return this.balance;
    }
    public void setbalance(double balance){
        this.balance = balance;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public Date getDateCreated() {
        return dateCreated;
    }
    
    public double getMonthlyInterestRate(){
        return (this.annualInterestRate/100)/12.0;
    }
    public double getMonthlyInterest(){
        return this.balance * getMonthlyInterestRate();
    }
    public void withdraw(double withdraw){
        if (withdraw < this.balance){
            this.balance = this.balance-withdraw;
        }else
            System.err.println("not enough balance");
    }
    public void deposit(double deposit){
        if (deposit > 0){
            this.balance += deposit;
        }
    }
  
}
public class lab605 {
    public static void main(String[] args) {
        Account account = new Account(1122, 20000.0);

        account.setAnnualInterestRate(4.5);
        account.withdraw(2500.0);
        account.deposit(3000.0);

        System.out.println("ID : " + account.getId());
        System.out.println("Balance : " + account.getbalance());
        System.out.println("MonthlyInterestRate : " + (account.getMonthlyInterestRate() * 100) + " %");
        System.out.println("MonthlyInterest : " + account.getMonthlyInterest());
        System.out.println("DateCreated : " + account.getDateCreated());
    }        
}
