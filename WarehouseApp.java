public class WarehouseApp {
  
    static class Product {
        private String productName;
        private int quantity;
        private int threshold;

        
        public Product(String productName, int quantity, int threshold) {
            this.productName = productName;
            this.quantity = quantity;
            this.threshold = threshold;
        }

    
        public void checkStock() {
            if (quantity < threshold) {
                System.out.println("Product: " + productName + " - Low Stock Alert!");
            } else {
                System.out.println("Product: " + productName + " - Stock OK");
            }
        }

        
       public void displayProduct() {
            System.out.println("Product Name: " + productName);
            System.out.println("Quantity: " + quantity);
            System.out.println("Threshold: " + threshold);
            
        }
    }

   
    static class InventoryManager {
        private Product[] products;

       
        public InventoryManager(Product[] products) {
            this.products = products;
        }

        
        public void checkLowStock() {
            System.out.println("Checking Inventory\n");

            for (int i = 0; i < products.length; i++) {
                products[i].checkStock();
            }
        }

        
        public void displayInventory() {
            System.out.println("\nInventory Details:\n");

            for (int i = 0; i < products.length; i++) {
                products[i].displayProduct();
            }
        }
    }

    
    public static void main(String[] args) {
  
        Product p1 = new Product("Laptop", 10, 5);
        Product p2 = new Product("Mouse", 2, 5);
        Product p3 = new Product("Keyboard", 8, 3);

        Product[] productList = {p1, p2, p3};

        InventoryManager manager = new InventoryManager(productList);

        
        manager.checkLowStock();

        manager.displayInventory();
    }
}