public class InsufficientStockException extends Exception{
    public InsufficientStockException(String message){
        super(message);
    }
    public InsufficientStockException(Throwable cause){
        super(cause);
    }
}
