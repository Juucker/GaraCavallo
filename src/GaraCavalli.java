import java.util.ArrayList;
import java.util.Scanner;

public class GaraCavalli {
    static String primo="";
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String tmpS;
        int tmp;
        ArrayList<Cavallo> listaCavallo = new ArrayList<Cavallo>();
        for (int i = 1; i <= 4; i++) {
            System.out.println("Inserisci il nome del cavallo " + i);
            tmpS =  input.nextLine();
            System.out.println("Inserisci la lentezza del cavallo " + i);
            tmp = input.nextInt();
            String v = input.nextLine(); //prende il \n
            Cavallo c=new Cavallo(tmpS, tmp);
            listaCavallo.add(c);
        }
        for(Cavallo c: listaCavallo){
            c.start();
        }
        for(Cavallo c: listaCavallo){
            try {
                c.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Il primo cavallo: " + primo);    }

    public static void azzoppaCavallo(ArrayList<listaCavallo> listaCavallo){
        int random = (int)(Math.random() * listaCavallo.size());
    }

    public static String getPrimo() {
        return primo;
    }
    public static void setPrimo(String primo) {
        GaraCavalli.primo = primo;
    }
}