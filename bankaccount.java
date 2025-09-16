/*
Problem Statement: Create a BankAccount class with attributes accountHolder, accountNumber, and balance. Add methods for:
Depositing money.
Withdrawing money (only if sufficient balance exists).
Displaying the current balance.
Explanation: The BankAccount class stores bank account details as attributes. The methods allow interaction with these attributes to modify and view the account's state.
*/

import java.util.Scanner;

public class bankaccount{
    Scanner scan = new Scanner(System.in);
    String accountholder;
    double accountNumber;
    double withdraw;
    double balance;
    double Deposit;
    void Depositing (){
        System.out.println("Enter the amount you deposit");
             Deposit= scan.nextDouble();
    }
    void Withdrawing(){
        System.out.println(" enter the amount you want withdraw");
        withdraw=scan.nextDouble();
        if(withdraw>Deposit){
            System.out.println("balance is not sufficient");
        }
        if(withdraw<Deposit){
        System.out.println("current balance :" + (Deposit-withdraw));
            }    }
    public static void main(String[] args) {
        bankaccount b = new bankaccount();
        b.Depositing();
        b.Withdrawing();
    }
}