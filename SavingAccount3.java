package Bu_Pasha;

public class SavingAccount3 {
    public String name;
    public double balance; //jumlah uang 
    public double rate; //bunga
    public int term;// lama bulan
    public int monthsRemaining;// sisa bulan
    

    public void setTermAndRate(int t){
       if(t>=0 && t<12)
       rate = 0.005;
        else if(t>=12 && t<24)
       rate = 0.010;
       else if(t>=24 && t<36)
       rate = 0.015;
       else if(t>=36 && t<48)
       rate = 0.020;
       else if(t>=48 && t<=60)
       rate = 0.025;
       else{
        System.out.println("Invalid Term");
        t = 0;
}
term = t;
monthsRemaining = t;
  }//end method setTermAndRate

public void earnInterest(){
    if(monthsRemaining > 0){
        balance += balance * rate / 12;
        monthsRemaining--;
        System.out.println("balance: ");
    }
    else{
System.out.println("Bond Matured");
    }//endif
  }//end method earnInterest
}//end class Bond
