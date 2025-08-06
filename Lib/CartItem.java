package Lib;
/**
 * ADT ที่เปลี่ยนแปลงได้ (Mutable) สำหรับข้อมูลสินค้า 1 รายการใน
 */
public class CartItem {
    private final Product product;
    private int quantity;
    // Rep Invariant (RI):
    // - product is not null.
    // - quantity > 0.
    //
    // Abstraction Function (AF)
    // - AF(product, quantity) =An item in a shopping cart with given 'product'
    //   with the specified quantity.

    /**
     * ตรวจสอบว่า Rep Invariant เป็นจริงหรือไม่
     */
    private void checkRep()
    {
        if(product==null)
        {
            throw new RuntimeException("RI violated: product");
        }
        if(quantity<=0)
        {
            throw new RuntimeException("RI violated: product");
        }
    }
    /**
     * สร้างรายการสินค้าในตะกร้า
     */
    public CartItem(Product product, int quantity)
    {
        this.quantity=quantity;
        this.product=product;
        checkRep();
    }

    public Product getProduct() {return product;}
    public int getQuantity(){return quantity;}

    public void increaseQuantity(int amount)
    {
        if(amount>0)
        {
            this.quantity +=amount;
        }
        checkRep();//ตรวจสอบหลังการเปลี่ยนแปลงสถานะ
    }
}