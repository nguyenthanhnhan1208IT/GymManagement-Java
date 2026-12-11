package nguyenthanhnhanGiT2;

public class book {
public static void main (String[] args){
			    private String id;
			    private String author;
			    private double price;
			    private int qty;

			    // Constructor không tham số
			    public Book() {
			    }

			    // Constructor đầy đủ tham số
			    public Book(String id, String author, double price, int qty) {
			        this.id = id;
			        this.author = author;
			        this.price = price;
			        this.qty = qty;
			    }

			    // Getters và Setters
			    public String getId() {
			        return id;
			    }

			    public void setId(String id) {
			        this.id = id;
			    }

			    public String getAuthor() {
			        return author;
			    }

			    public void setAuthor(String author) {
			        this.author = author;
			    }

			    public double getPrice() {
			        return price;
			    }

			    public void setPrice(double price) {
			        this.price = price;
			    }

			    public int getQty() {
			        return qty;
			    }

			    public void setQty(int qty) {
			        this.qty = qty;
			    }

			    // Phương thức tính tổng tiền của cuốn sách (price * qty)
			    public double getTotal() {
			        return this.price * this.qty;
			    }

			    // Phương thức toString
			    @Override
			    public String toString() {
			        return "Book [id=" + id + ", author=" + author + ", price=" + price + ", qty=" + qty + ", total=" + getTotal() + "]";
			    }
		 }		
	 
        
        
        
        


