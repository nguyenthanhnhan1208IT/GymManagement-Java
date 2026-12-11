package nguyenthanhnhanGiT2;

public class savingaccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		private String id;
		private String name;
		private double balance ;
	public savingaccount (String id,String name ,double balance ) {
		this.id = id;
		this.name=name;
		this.balance=balance;
	}
	  public String getId() {return id;}
	  String getName() {return name;}
	  public double getBalance() {return balance;}
	  
	  @Override
	  public String toString () {
		  return"Mã TK:"+id+"|tên:"+name+"|số dư :"+balance;
	  }
	

	


