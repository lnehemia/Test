import java.util.Scanner;
public class challenge {public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    while(true){
    String depend;
    int bil;

        while (true){
            System.out.println("Masukkan bilangan ganjil");
            bil=s.nextInt();
                if (bil % 2 != 0) {
                    break;
                }
            System.out.println("Bilangan anda bukan bilangan ganjil");
            }
            //function 1
        
            for (int i = 1; i <= bil; i++){
                for(int j = 1; j <= i; j++){
                    System.out.print("&");
                }
            System.out.println("");
            }
            //function 2


            while (true){

                System.out.println("Again? (Y/N)");
                depend = s.next();
                    if (depend.equalsIgnoreCase("N")){
                        System.out.println("Done");
                        s.close();
                        return;
                    }
                    else if(depend.equalsIgnoreCase("Y")){
                        break;
                    }
                    else if (!depend.equalsIgnoreCase("N") && !depend.equalsIgnoreCase("Y")){
                        System.out.println("Anda tidak memasukkan Y/N, coba lagi");
                    }
            }
        }
    }
}
