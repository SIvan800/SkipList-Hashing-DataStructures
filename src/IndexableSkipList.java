public class IndexableSkipList extends AbstractSkipList {
    final protected double p;	// p is the probability for "success" in the geometric process generating the height of each node.
    public IndexableSkipList(double probability) {
        super();
        this.p = probability;
    }
	
	@Override
    public void decreaseHeight() {
		head.removeLevel();
		tail.removeLevel();
	}

    @Override
    public SkipListNode find(int key) {
    	SkipListNode curr=head;
    	SkipListNode next=curr;
    	while(next.key()<=key) {
    		curr=next;
    		next=successor(next);
    	}
    	return curr;
    }

    @Override
    public int generateHeight() {
        int height = 1; 
        while (Math.random() > p) { 
            height++;
        }
        return height;    
    }

    public int rank(int key) {
        int ans=0;
        SkipListNode curr=head.getNext(0);
        while(curr.key()<key&&curr!=tail){
            curr=curr.getNext(0);
            ans++;
        }
        return ans;
    }

    public int select(int index) {
        SkipListNode curr=head.getNext(0);
        int rank=0;
        while(rank<index&&curr!=tail){
            curr=curr.getNext(0);
            rank++;
        }        
        return curr.key();
    }

}
