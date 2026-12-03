import java.util.Scanner;
public class Pegawai_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int jml_pegawai ;

        System.out.print("Masukkan jumlah pegawai: ");
        jml_pegawai = sc.nextInt();
        sc.nextLine();

        String nama[] = new String [jml_pegawai];
        int jam[][] = new int[jml_pegawai][5];

        for (int i =0 ;i < jml_pegawai; i++){
            System.out.print("Masukkan nama pekerja: ");
            nama[i] = sc.nextLine();
            
            for (int j =0 ; j< 5; j++){
                do{
                    System.out.print("Jam kerja Hari ke- "+(j+1) +": ");
                    jam[i][j] = sc.nextInt();
                    sc.nextLine();

                    if(jam[i][j] < 0 || jam[i][j] > 12){
                        System.out.println("jam tidak valid, ulangi (1-12)");
                    }
                }while(jam[i][j] < 0 || jam[i][j] > 12);
                
            }
        }

        System.out.println();
        for (int i =0 ;i < jml_pegawai; i++ ){
            int total =0;
            for(int j =0 ; j< 5;j++){
                total += jam[i][j];
            }
            int terbanyak = carijamTerbanyak(jam[i]);
            String status = statusLembur(total);

            
            System.out.println("Nama: " + nama[i]);
            System.out.println("Jam kerja terbanyak: " + terbanyak);
            System.out.println("Total jam kerja: "+ total);
            System.out.println("Status: " +status);
        }
        System.out.println();
        int max_total=-1;
        int max_hari = 0;
        
        for(int j=0 ;j< 5;j++){
            int sum_hari=0;
            for(int i =0 ; i< jml_pegawai;i++){
                sum_hari += jam[i][j];
            }
            System.out.println("Total jam hari ke- "+ (j+1)+ ": " + sum_hari);
            if (sum_hari > max_total){
                max_total = sum_hari;
                max_hari = j+1;
            }
        }
        System.out.println();
        System.out.println("Hari tersibuk");
        System.out.println("hari ke-"+ max_hari+ " dengan total jam kerja tertinggi : "+ max_total);

        sc.close();
    }
    public static int carijamTerbanyak(int[] jam){
        int terbanyak = jam[0];
        for(int i =1 ; i<jam.length; i++){
            if (jam [i] > terbanyak){
                terbanyak= jam[i];
            }
        }
        return terbanyak ;
    }

    public static String statusLembur(int total){
        String status="";

        if (total > 40){
            status = "LEMBUR";
        }
        else{
            status = "TIDAK LEMBUR";
        }
        return status;
    }
}
