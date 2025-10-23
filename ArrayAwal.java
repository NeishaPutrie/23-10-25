public class ArrayAwal {
    public static void main(String[] args) {
        String[] nama={"Anisa", "Rahma", "Indyra"};
        String alamat[]={"Pasuruan,Bandung,Jakarta"};
        int usia[]=new int[5];
        usia[0]=12;
        usia[1]=14;
        usia[2]=15;
        usia[3]=25; 
        usia[4]=18;

        System.out.println(alamat[1]);

       System.out.println("List Alamat"); 
        for (int i = 0; i < alamat.length; i++) {
            System.out.println(alamat[i]);
        }
    }
}
 