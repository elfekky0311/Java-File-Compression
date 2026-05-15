/**
* HashDictionary.java
*
* The HashDictionary class represents the dictionary ADT that stores Record objects 
* using a hash table with separate chaining to handle collisions. It implements the 
* DictionaryADT interface and allows insertion, removal, and lookup of records based 
* on their unique String key. This class uses a custom hash function and handles 
* duplicate keys and collisions while maintaining the count of total records.
*
* Author: Omar Elfekky
* Date: June 27th 2025
*/

public class HashDictionary implements DictionaryADT {

    //inner Node class to implement linked lists for separate chaining
    private class Node {
        //record stored in the node
        Record data;  
        //reference next node in the list
        Node next;    
        Node(Record data) {
            this.data = data;
        }
    }
    //implement the hash table as an array of linked list nodes
    private Node[] table;
    //size of the table
    private int size;  
    //amount of records stored currently
    private int numRecords;  
    //initialize the table with a given size
    public HashDictionary(int size) {
        this.size = size;
        this.table = new Node[size];
        this.numRecords = 0;
    }
    //hash function to compute an index for a given key
    private int hash(String key) {
        int hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash = (31 * hash + key.charAt(i)) % size;
        }
        //keep indexes positive
        return Math.abs(hash); 
    }
    //inserts a new Record into the dictionary
    public int put(Record pair) throws DictionaryException {
        int index = hash(pair.getKey());
        //if bucket is preoccupied then its true
        boolean collision = (table[index] != null);
        //check linked list for duplicates
        Node current = table[index];
        while (current != null) {
            if (current.data.getKey().equals(pair.getKey())) {
                throw new DictionaryException("Duplicate key");
            }
            current = current.next;
        }
        //insert it at the beginning of the list if there are no duplicates
        Node newNode = new Node(pair);
        newNode.next = table[index];
        table[index] = newNode;
        numRecords++;
        //return 1 if there was a collision and 0 if not
        return collision ? 1 : 0;
    }
    //removes a Record with the aforementionned key from the dictionary
    public void remove(String key) throws DictionaryException {
        int index = hash(key);
        Node prev = null;
        Node current = table[index];
        //traverse linked list looking for the key
        while (current != null) {
            if (current.data.getKey().equals(key)) {
                // If first node, adjust head pointer
                if (prev == null) {
                    table[index] = current.next;
                } 
                else {
                    prev.next = current.next;
                }
                numRecords--;
                return;
            }
            prev = current;
            current = current.next;
        }
        //message if key isnt found
        throw new DictionaryException("The key was not found!!");
    }
    //returns the Record associated with the given key, or null if it isn't found
    public Record get(String key) {
        int index = hash(key);
        Node current = table[index];
        //traverse the linked list at index to find the key
        while (current != null) {
            if (current.data.getKey().equals(key)) {
                return current.data;
            }
            current = current.next;
        }
        return null; // Not found
    }

    //returns the number of records currently stored in the dictionary
    public int numRecords() {
        return numRecords;
    }
}
