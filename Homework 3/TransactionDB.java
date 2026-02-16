import java.util.ArrayList;

public class TransactionDB
{
    ArrayList<Transaction> purchases;
    public TransactionDB(){
        purchases = new ArrayList<Transaction>();
    }
    public void add(Transaction newTr){
        purchases.add(newTr);
    }
    public String toString(){
        String all = "";
        int i;
        for(i = 0; i < purchases.size(); i++){
            all += purchases.get(i) + "\n";
        }
        return all;
    }
    public int numTransactions(){
        int length;
        length = purchases.size();
        return length;
    }
    public double durationCost(int startYear, int endYear){
        double cost = 0;
        for(int i = 0; i < purchases.size(); i++){
            if(purchases.get(i).year >= startYear && purchases.get(i).year <= endYear){
                cost += purchases.get(i).sales;
            }
        }
        return cost; 
    }
}