import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws WrongNumberException {
        Scanner sc = new Scanner(System.in);

        // p e q per RSA
        System.out.println("Inserire p: ");
        BigInteger p  = BigInteger.valueOf(sc.nextInt());
        System.out.println("Inserire q: ");
        BigInteger q  = BigInteger.valueOf(sc.nextInt());

        RSA rsa = new RSA(p,q);
        ArrayList<ArrayList<BigInteger>> keys = rsa.creaChiavi();

        System.out.println("Inserire m: ");
        BigInteger m  = BigInteger.valueOf(sc.nextInt());

        BigInteger c = rsa.critta(m, keys.get(0));
        System.out.println("m crittato: " + c);

        m = rsa.critta(c, keys.get(1));
        System.out.println("m decrittato: " + m);
    }
}