
/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    private double balance;
    private double deposit;
    private double interest;
    private double withdraw;
    private double monthlyIntRate;

    public BankAccount(){
        balance = deposit = interest = withdraw = 0.0;
        monthlyIntRate = 0.044/12;
    }

    public BankAccount(int inBalance, double intRate){
        balance = inBalance;
        monthlyIntRate = intRate/100/12;
    }

    public BankAccount(double inBalance, double intRate){
        balance = inBalance;
        monthlyIntRate = intRate/100/12;
    }

    public void makeDeposit(double add){
        balance += add;
        deposit += add;
    }

    public void makeDeposit(int add){
        balance += add;
        deposit += add;
    }

    public void makeWithdraw(double sub){
        balance -= sub;
        withdraw += sub;
    }

    public void makeWithdraw(int sub){
        balance -= sub;
        withdraw += sub;
    }

    public void calcInterest(){
        if (balance > 0){
            balance += balance*monthlyIntRate;
            interest += balance*monthlyIntRate;
        }
    }

    public double getBalance(){
        return balance;
    }

    public double getDeposit(){
        return deposit;
    }

    public double getWithdraw(){
        return withdraw;
    }

    public double getInterest(){
        return interest;
    }
}//end bankAccount
