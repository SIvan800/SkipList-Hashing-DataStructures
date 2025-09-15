import java.util.List;

import java.util.ArrayList;

public class MyDataStructure {
    /*
     * You may add any fields that you wish to add.
     * Remember that all the data-structures you use must be YOUR implementations,
     * except for the List and its implementation for the operation Range(low, high).
     */

    /***
     * This function is the Init function described in Part 4.
     *
     * @param N The maximal number of items that may reside in the DS.
     */
    public MyDataStructure(int N) {}
    IndexableSkipList skipList=new IndexableSkipList(0.5);
    ChainedHashTable hashTable=new ChainedHashTable(new MultiplicativeShiftingHash());
    /*
     * In the following functions,
     * you should REMOVE the place-holder return statements.
     */
    //Insert - insert to hash table - O(1) expected
    //insert to skip list - O(log(n)) expected
    //hence time complexity is O(log(n)) expected.
    public boolean insert(int value) {
    	long val=value;
        skipList.insert(value);
        hashTable.insert(val,null);
        return true;    }
    
    //Delete - check in the hash table for existance - O(1) expected
    //if not exists - return false - O(1) expected
    //if exists, search in the skip list - O(log(n)) expected, total - O(log(n)) expected.
    public boolean delete(int value) {
    	long val=value;
    	if(hashTable.search(val)==null) return false;
    	hashTable.delete(val);
    	skipList.delete(skipList.find(value));
    	return true;    }

    //Contains - search in the hash table - O(1) expected.
    public boolean contains(int value) {
    	long val=value;
    	return hashTable.search(val)!=null;    }

    //Rank - rank using the indexable skip list, O(log(n)) expected .
    public int rank(int value) {
    	return skipList.rank(value);
    }

    //Rank - select using the indexable skip list, O(log(n)) expected .
    public int select(int index) {
    	return skipList.select(index);
    }

    //NA
    public List<Integer> range(int low, int high) {
    	return null;
    }
}
