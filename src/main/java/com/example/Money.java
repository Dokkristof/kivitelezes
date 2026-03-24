// 6.) Írjon programot, ami nyilvántartja a mennyi pénzünk van. Lehessen pénzt utalni, amivel csökkentjük az egyenleget. Ha Nincs elég pénz
// , dobjon egy saját kivételt, például InsufficientFundsException-t.

// Ha egy ügyfél negatív összeget próbál meg utalni, dobjunk például InvalidAmountexception-t.

// Mentés: penztar

package com.example;

public class Money {
    int amount;
    public void transfer(int amount){
        int tmp = this.amount;
        if((tmp-amount)<0){
            throw new InsufficientFundsException("Túl kevés pénz!"); 
        }
        if (amount<0){
            throw InvalidAmountexception("Nem lehet negativ szám!");
        }
        this.amount -= amount;
    }
}
