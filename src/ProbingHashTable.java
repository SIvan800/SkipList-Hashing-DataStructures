import java.util.List;
import java.util.LinkedList;
import java.util.ArrayList;

public class ProbingHashTable<K, V> implements HashTable<K, V> {
    final static int DEFAULT_INIT_CAPACITY = 4;
    final static double DEFAULT_MAX_LOAD_FACTOR = 0.75;
    final private HashFactory<K> hashFactory;
    final private double maxLoadFactor;
    private int capacity;
    private HashFunctor<K> hashFunc;
    private Element<K,V>[] table;
    private int n=0;
    private Element<K,V> DEL;


    /*
     * You should add additional private fields as needed.
     */

    public ProbingHashTable(HashFactory<K> hashFactory, int k, double maxLoadFactor) {
        this.hashFactory = hashFactory;
        this.maxLoadFactor = maxLoadFactor;
        this.capacity = 1 << k;
        this.hashFunc = hashFactory.pickHash(k);
        this.table = new Element[capacity];
        this.DEL=new Element(null,null);

    }
	
	public ProbingHashTable(HashFactory<K> hashFactory) {
        this(hashFactory, DEFAULT_INIT_CAPACITY, DEFAULT_MAX_LOAD_FACTOR);
    }

    public V search(K key) {
    	int location = hashFunc.hash(key);
    	for(int i=0;i<capacity;i++) {
    		if(table[location]==null) {
    			return null;
    		}
    		else if(table[location]!=DEL&&table[location].key().equals(key)) {
    			return table[location].satelliteData();
    		}
    		location=(location+1)%capacity;
    	}
    	return null;
    }

    public void insert(K key, V value) {
    	n++;
    	rehashIfNeeded();
    	int location = hashFunc.hash(key);
    	for(int i=0;i<capacity;i++) {
    		if(table[location]==null) {
    			table[location]=new Element(key,value);
    			return;
    		}
    		location=(location+1)%capacity;
    	}
    }

    public boolean delete(K key) {
    	boolean found=false;
    	int location = hashFunc.hash(key);
    	for(int i=0;i<capacity&&!found;i++) {
    		if(table[location]!=DEL&&table[location].key().equals(key)) {
    			found=true;
    		}
    		else{
    			location=(location+1)%capacity;
    		}
    	}
    	if(found) {
    		table[location]=DEL;
    		return true;
    	}
    	return false;
    }

    public HashFunctor<K> getHashFunc() {
        return hashFunc;
    }

    public int capacity() { return capacity; }
    
    private void rehashIfNeeded() {
    	//check if needed
    	double loadFactor= (double) n/capacity;
    	if(loadFactor<maxLoadFactor) {
    		return;
    	}
    	//rehash
        Element<K,V>[] oldTable = table;
    	capacity*=2;
    	this.n=0;
    	table=new Element[capacity];
        this.hashFunc = hashFactory.pickHash((int)(Math.log(capacity)/Math.log(2)));
        for(Element<K,V> element:oldTable) {
            if (element != null && element != DEL) {
            	int location=hashFunc.hash(element.key());
            	boolean search=true;
            	for(int i=0;i<capacity && search;i++) {
            		if(table[location]==null) {
            			table[location]=element;
            			n++;
            			search=false;
            		}
            		location=(location+1)%capacity;
            	}
            }
        }
    	return;    }
    
    }
