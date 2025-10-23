public class ArrayHewan {
    public static void main(String[] args) {
        String [] namaHewan = {"Kucing","Hamster","Kelinci","Ikan","Kura-Kura"};

        System.out.println("Hewan dengan nama lebih dari 4 huruf : ");
        for(int i = 0; i < namaHewan.length; i++) {
            if (namaHewan[i].length() > 4) {
                System.out.println(namaHewan[i]);
            }
        }
    }
}
