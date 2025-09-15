import java.util.Random;


public class ModularHash implements HashFactory<Integer> {
    private Random rand;
    private HashingUtils utils;

    public ModularHash() {
        utils=new HashingUtils();
        rand = new Random();    
        }

    @Override
    public HashFunctor<Integer> pickHash(int k) {
    	return new Functor(k);
    }

    public class Functor implements HashFunctor<Integer> {
        final private int a;
        final private int b;
        final private long p;
        final private int m;

        public Functor(int k){
            m=2^k;
            b=rand.nextInt();
            a= rand.nextInt();
            p = utils.genPrime((long)Integer.MAX_VALUE + 1,Long.MAX_VALUE);
        }

        @Override
        public int hash(Integer key) {
        	long res= ((a*key)+b);
        	res= utils.mod(res,p);
        	return  (int)utils.mod(res, m);        
        }

        public int a() {
            return a;
        }

        public int b() {
            return b;
        }

        public long p() {
            return p;
        }

        public int m() {
            return m;
        }
    }
}
