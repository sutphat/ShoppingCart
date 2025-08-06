package Lib;
import java.util.*;
public class ShoppingCart {
     private List<CartItem> items;
    private PricingService pricingService;
    private ProductCatalog catalog;
    
     
    public ShoppingCart(PricingService pricingService, ProductCatalog catalog) {
        this.items = new ArrayList<>();
        this.pricingService = pricingService;
        this.catalog = catalog;
    }
    public int getItemCount() {
        return items.size();
    }
    public double getTotalPrice() {
        double total = 0.0;
        for (CartItem item : items) {
            total += pricingService.calculateItemPrice(item);
        }
        return total;
    }
    public void addItem(String productId, int quantity) {
    if (quantity <= 0) return;

    Product product = catalog.findById(productId);
    if (product == null) return;

    for (CartItem item : items) {
        if (item.getProduct().getProductId().equals(productId)) {
            item.increaseQuantity(quantity);
            return;
        }
    }

    items.add(new CartItem(product, quantity));
}
public void removeItem(String productId) {
    for (int i = 0; i < items.size(); i++) {
        if (items.get(i).getProduct().getProductId().equals(productId)) {
            items.remove(i);
            return;
        }
    }
}
public void clearCart() {
    items.clear();
}}