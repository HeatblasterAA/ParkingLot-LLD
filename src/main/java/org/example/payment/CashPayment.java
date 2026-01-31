package org.example.payment;

public class CashPayment implements Payment{

   public boolean pay(double amount){
        System.out.println("Amount of "+ amount +" paid by cash");
        return true;
    }
}
