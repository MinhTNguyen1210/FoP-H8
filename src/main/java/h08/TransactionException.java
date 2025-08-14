package h08;

public class TransactionException extends Exception{
    public TransactionException (String message, long transactionNumber){
        super(message + " " + transactionNumber);
    }
    public TransactionException (Transaction[] transactions){
        super("Transaction numbers: " + getTransactionNumbersAsString(transactions));
    }
    private static String getTransactionNumbersAsString (Transaction[] transactions){
        StringBuilder builder = new StringBuilder("[");
        for (int i=0; i< transactions.length; i++){
            builder.append(transactions[i].transactionNumber());
            if (i < transactions.length -1){
                builder.append(", ");
            }
        }
        builder.append("]");
        return builder.toString();
    }
}
