package Lib;
/**
 * ADT ที่ไม่เปลี่ยนรูป (Immutable) สำหรับข้อมูลสินค้า
 * คลาสนี้เป็น final เพื่อป้องกันการสืบทอดและรับประกัน Immutability
 */
public final class Product {
    private final String productId;
    private final String productName;
    private final double price;
    // Rep Invariant (RI)
    // - productId and productName are not null or blank.
    // - price>0
    //
    // Abstraction Function (AF):
    // - AF(productId, productName, price) = A product with the given ID, name, and price.

    /**
     * ตรวจสอบว่า Rep Invariant เป็นจริงหรือไม่
     */
    private void checkRep()
    {
        if(productId == null || productId.isBlank())
        {
            throw new RuntimeException("RI violated: product");
        }
        if(productName == null || productName.isBlank())
        {
            throw new RuntimeException("RI violated: product");
        }
        if(price<0){
            throw new RuntimeException("RI violated: product");
        }
        
    }
    /**
         * @param productedId รหัสสินค้า ห้ามเป็นค่าว่าง
         * @param productName ชื่อสินค้า ห้ามเป็นค่าว่าง
         * @param price ราคา ต้องไม่ติดลบ
         */
    public Product(String productId,String productName, double price)
    {this.productId=productId;
        this.productName=productName;
        this.price=price;
        checkRep();//ตรวจสอบความถูกต้องทุกครั้งที่สร้าง

    }
    /**
     * @return รหัสสินค้า
     */
    public String getProductId() {return productId;}
    public String getProductName() {return productName;}
    public double getPrice() {return price;}
    /**
     * เปรียบเทียบ Product สองขึ้นโดยใช้ productId
     * @param obj ออบเจกต์ที่ต้องการเปรียบเทียบ
     * @return true หาก productId เหมือนกัน
     */
    @Override
    public boolean equals(Object obj)
    {
        if(this==obj) return true;
        if(obj==null||getClass()!=obj.getClass()) return false;
        Product product=(Product) obj;
        return productId.equals(product.productId);
        

    
    }
    
}

