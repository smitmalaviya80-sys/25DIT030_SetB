package model;
public class ItemUnavailableException extends Exception {
    
    ItemUnavailableException(String name) {
        super("Item '" + name + "' is not on the menu");
    }
}
