/**
* Record.java
* 
* The Record class represents a key-data pair that will be stored in the dictionary ADT 
* implemented using a hash table. Each Record object contains a String key and an integer data value. 
* This class works as the basic unit of storage for the dictionary structure and includes methods 
* to access the key and data, as well as compare two Record objects for equality.
* 
* Author: Omar Elfekky
* Date: June 27th 2025
*/

public class Record {
    private String key;
    private int data;
    //constructor
    public Record(String theKey, int theData) {
        this.key = theKey;
        this.data = theData;
    }
    //returns the key
    public String getKey() {
        return key;
    }
    //returns data
    public int getData() {
        return data;
    }
    //checks if two Record objects have the same key and data
    public boolean same(Record secondObject) {
        if (secondObject == null) return false;
        return this.key.equals(secondObject.getKey()) && this.data == secondObject.getData();
    }
}