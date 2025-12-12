package h1;

public class Bruch{

    int zaehler;
    int nenner;

    public Bruch (int zaehler, int nenner){
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    private int ggT(int x, int y){
        if(y==0) {return 1;}
        if(x==0) {return y;}
        int a = Math.abs(x);
        int b = Math.abs(y);

        while(b!=0){
            int rest = a % b;
            a = b;
            b = rest;
        }

        return a;
    }

    public void shorten(){
        zaehler = zaehler/ggT(zaehler, nenner);
        nenner = nenner/ggT(zaehler, nenner);
    }

    public boolean hasSameValueAs(Bruch b){
        Bruch temp = new Bruch(zaehler, nenner);
        Bruch temp2 = new Bruch(b.zaehler, b.nenner);
        temp.shorten();
        temp2.shorten();
        if(temp.getZaehler()==temp2.getZaehler()){
            if(temp.getNenner()==temp2.getNenner()){
                return true;
            }
        }
        return false;
    }

    public int getZaehler() {
        return zaehler;
    }
    public int getNenner() {
        return nenner;
    }
}
