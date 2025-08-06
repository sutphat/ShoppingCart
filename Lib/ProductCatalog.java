package Lib;

import java.util.ArrayList;

/**
 * คลาสที่ทำหน้าที่เป็นแคดตาล็อกสินค้า (Repository)
 * @param product สินค้าที่ต้องการเพิ่ม
 */
public class ProductCatalog {
    private ArrayList<Product> products=new ArrayList<>();
//RI : products list is not null, contains no null elements, and no duplicate products.
// AF: AF(products) = A catalog of all available products.
    private void checkRep()
    {
        if(products == null)
        {
            throw new RuntimeException("RI violated: product");
        }
        //Check for duplicate products
        for(int i=0;i<products.size();i++){
        for(int j=i+1;j<products.size();j++)
        {
          if(products.get(i).equals(products.get(j)))
          {
            throw new RuntimeException("RI violated: product");
          }
        }}
    }
    public ProductCatalog()
    {
        checkRep();
    }
    public void addProduct(Product product){
    if(product!=null&&!products.contains(product))
    {
        products.add(product);
    }
    checkRep();}
    /**
     * ค้นหาสินค้าจากรหัสสินค้า
     * @param productId รหัสสินค้าที่ต้องการค้นหา
     * @return อ๊อบเจกต์ Product หากพบ, หรือ null//////////
     */
    public Product findById(String productId)
    {
        for(Product p : products)
        if(p.getProductId().equals(productId))
        {
            return p;
        }
        return null;
    }

}