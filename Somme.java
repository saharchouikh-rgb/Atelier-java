public class Somme {
    public static void main(String[] args) {
        int x = 1;
        int somme = 0;

        while (x < 11) {
            somme += x;
            x++;
        }

        System.out.println("la somme vaut : " + somme);
    }
}
