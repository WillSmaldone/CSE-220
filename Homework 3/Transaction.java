public class Transaction
{
    protected String pieceName;
    protected double sales;
    protected int year;
    protected Collector seller;
    protected Collector buyer;
    
    public Transaction(String pieceName, double sales, int year, Collector seller, Collector buyer){
        this.pieceName = pieceName;
        this.sales = sales;
        this.year = year;
        this.seller = seller;
        this.buyer = buyer;
    }


    public String toString(){
        return (pieceName + "sold for $" + sales + " by " + seller + " to " + buyer + " in " + year);
    }
}
