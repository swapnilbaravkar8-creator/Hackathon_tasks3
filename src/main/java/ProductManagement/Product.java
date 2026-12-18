package ProductManagement;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int productId;

	private String productName;
	private String category;
	private double price;
	private int quantity;

	public Product() {
	}

	public Product(String productName, String category, double price, int quantity) {

		this.productName = productName;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
	}

	public int getProductId() {
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public String getCategory() {
		return category;
	}

	public double getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}

	@Override
	public String toString() {
		return productId + " | " + productName + " | " + category + " | " + price + " | " + quantity;
	}
}
