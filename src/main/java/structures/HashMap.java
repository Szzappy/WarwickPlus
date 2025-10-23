package structures;
import interfaces.*;

@SuppressWarnings("unchecked") 
public class HashMap<K extends Comparable<K>,V> implements IMap<K,V> 
{
    protected KeyValuePairLinkedList[] table;

    public HashMap(int size) 
    {   // a size that is big and a prime number
        // This is fine because accessing individual elements in a hash table can be done in O(1) however if elements are added to 
        // a linked list together then accessing them is O(n), so it is better to have a bigger hash table than more linked lists
        table = new KeyValuePairLinkedList[size];
        initTable();
    }

    // removes a value from the hash table
    public boolean removeV(K key)
    {
        int hashValue = hash(key) % table.length;

        return table[hashValue].remove(key);
    }
    
    // this is called in the constructor which creates linked lists for all of the indexes.
    protected void initTable() 
    {
        for(int i = 0; i < table.length; i++) {
            table[i] = new KeyValuePairLinkedList<>();
        }
    }
    
    // hashes a key, the math.abs() was used to prevent negative numbers as during
    // certain scenarios, negative numbers were generated
    protected int hash(K key) 
    {
        int code = key.hashCode();
        return Math.abs(code);    
    }
    
    // adds a key-value pair to the linked list
    public void add(K key, V value) 
    {
        int hash_code = hash(key);
        int location = hash_code % table.length;
        
        table[location].add(key, value);
    }

    // used to get the value given a particular key. If no value can be found, we return null
    public V get(K key) 
    {
        int hash_code = hash(key);
        int location = Math.abs(hash_code) % table.length;
        
        KeyValuePair<K,V> ptr = table[location].get(key);
        
        if (ptr == null) 
        {
            return null;
        }

        return (V) ptr.getValue();
    }
}
