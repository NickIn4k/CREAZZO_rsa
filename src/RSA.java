import java.math.BigInteger;
import java.util.ArrayList;

public class RSA {
    private BigInteger p;
    private BigInteger q;

    public RSA(BigInteger p, BigInteger q) throws WrongNumberException {
        if(!p.isProbablePrime(100) || !q.isProbablePrime(100))
            throw new WrongNumberException();

        this.p = p;
        this.q = q;
    }

    // Return di una lista di liste (le chiavi sono una lista, e mi ritorna due chiavi)
    public ArrayList<ArrayList<BigInteger>> creaChiavi(){
        ArrayList<ArrayList<BigInteger>> keys = new ArrayList<>();

        BigInteger N = p.multiply(q);
        BigInteger V = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));

        // Ricerca di un Npriv che non abbia fattori comuni con V
        BigInteger Npriv = BigInteger.valueOf(3);
        while (!Npriv.gcd(V).equals(BigInteger.ONE)) {
            Npriv = Npriv.add(BigInteger.ONE);
        }

        // (Npub * Npriv) mod V = 1 => MODULO INVERSO
        BigInteger Npub = Npriv.modInverse(V);

        // chiave pubblica = [N, e]
        ArrayList<BigInteger> publicKey = new ArrayList<>();
        publicKey.add(N);
        publicKey.add(Npub);

        // chiave privata = [N, d]
        ArrayList<BigInteger> privateKey = new ArrayList<>();
        privateKey.add(N);
        privateKey.add(Npriv);

        keys.add(publicKey);
        keys.add(privateKey);

        return keys;
    }

    // modPow(esp, mod) = (n^esp) %mod
    // per decrittare, basta usare le chiavi private
    public BigInteger critta(BigInteger m, ArrayList<BigInteger> keys){
        return m.modPow(keys.get(1), keys.get(0));
    }

}
