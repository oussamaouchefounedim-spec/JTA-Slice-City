public class Vest extends Item{
    private int protection;

    public Vest(String name,int price,int protection){
        super(name,price);
        this.protection=protection;
    }

    public int getProtection(){return protection;}
}
