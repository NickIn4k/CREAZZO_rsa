public class WrongNumberException extends Exception{
    public WrongNumberException(String m){
        super(m);
    }

    public WrongNumberException(){
        super("K inserito non è un numero primo.");
    }
}
