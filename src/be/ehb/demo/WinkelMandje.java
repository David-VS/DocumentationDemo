package be.ehb.demo;

import java.util.HashMap;


/**
 *
 * This class represents a users specific shopping basket.
 * It uses a <b>hashmap</b> to ensure every product is unique and adds a counter to it
 *
 * @author david.van.steertegem
 * @version 1.0.0*/
public class WinkelMandje {

    private HashMap<Product, Integer> mandje;

    public WinkelMandje() {
        this.mandje = new HashMap<>();
    }

    /**
     * This method checks whether a product can be added to your shopping basket.
     *
     * @param p the product to add, fails if the product is already in the basket
     * @param amount how many items should be added. This amount should be positive
     *
     * @return true if the product is succesfully added, false if at least one constraint is violated
     * */
    public boolean addProduct(Product p, int amount){
        if(mandje.containsKey(p)){
            return false;
        }
        if(amount <= 0){
            return false;
        }
        mandje.put(p, new Integer(amount));
        return true;
    }
}
