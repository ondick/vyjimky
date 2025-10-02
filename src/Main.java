import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws ZapornyDiskriminant, IllegalAccessException {
        Kvadraticka kvadraticka = new Kvadraticka(0,-10,25);

        System.out.println(kvadraticka);
        System.out.println(Arrays.toString(kvadraticka.reseni()));
    }
}