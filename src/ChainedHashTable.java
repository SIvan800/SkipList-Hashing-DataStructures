import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;

public class ChainedHashTable<K, V> implements HashTable<K, V> {
    final static int DEFAULT_INIT_CAPACITY = 4;
    final static double DEFAULT_MAX_LOAD_FACTOR = 2;
    final private HashFactory<K> hashFactory;
    final private double maxLoadFactor;
    private int capacity;
    private HashFunctor<K> hashFunc;
    private List<Element<K,V>>[] table;
    private int n=0;

    /*
     * You should add additional private fields as needed.
     */

    public ChainedHashTable(HashFactory<K> hashFactory) {
        this(hashFactory, DEFAULT_INIT_CAPACITY, DEFAULT_MAX_LOAD_FACTOR);
    }

    public ChainedHashTable(HashFactory<K> hashFactory, int k, double maxLoadFactor) {
        this.hashFactory = hashFactory;
        this.maxLoadFactor = maxLoadFactor;
        this.capacity = 1 << k;
        this.hashFunc = hashFactory.pickHash(k);
        this.table = new List[this.capacity];
        for (int i = 0; i < this.capacity; i++) {
            this.table[i] = new LinkedList<>(); // or new ArrayList<>()
        }
    }

    public V search(K key) {
    	List<Element<K,V>> list=table[hashFunc.hash(key)];
    	boolean found=false;
    	for(int i=0;i<list.size()&&!found;i++) {
    		if(list.get(i).key()==key) {
    			return list.get(i).satelliteData();
    		}
    	}
    	return null;
    }

    public void insert(K key, V value) {
    	n++;
    	rehashIfNeeded();
    	table[hashFunc.hash(key)].add(0, new Element(key,value));
    }

    public boolean delete(K key) {
    	List<Element<K,V>> list=table[hashFunc.hash(key)];
    	int index=searchForDelete(key,list);	
    	if(index==-1) {
    		return false;
    	}    	
    	list.remove(index);
    	n--;
    	return true;
    }

    public HashFunctor<K> getHashFunc() {
        return hashFunc;
    }

    public int capacity() { return capacity; }
    
    private void rehashIfNeeded() {
    	double loadFactor= (double) n/capacity;
    	if(loadFactor<maxLoadFactor) {
    		return;
    	}
    	List<Element<K,V>>[] newTable=new List[table.length*2];
    	capacity=newTable.length;
        for (int i = 0; i < this.capacity; i++) {
            newTable[i] = new LinkedList<>(); // Initialize each bucket as a LinkedList
        }
        this.hashFunc = hashFactory.pickHash((int)(Math.log(newTable.length)/Math.log(2)));
        for(List<Element<K,V>> list:table) {
        	for(Element<K,V> element:list) {
            	int location=hashFunc.hash(element.key());    		
            	newTable[location].add(0, element);
        	}
        }
        table=newTable;    
        }
    
    private int searchForDelete(K key,List<Element<K,V>> list) {
    	for(int i=0;i<list.size();i++) {
    		if(list.get(i).key()==key) {
    			return i;
    		}
    	}
    	return -1;
    }
}
