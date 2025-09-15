import java.util.Random;

public class MultiplicativeShiftingHash implements HashFactory<Long> {
    private HashingUtils utils;
    final private Random rand;


    public MultiplicativeShiftingHash() {
        rand = new Random(System.currentTimeMillis());
        utils=new HashingUtils();
    }

    @Override
    public HashFunctor<Long> pickHash(int k) {
    	return new Functor(k);
    }

    public class Functor implements HashFunctor<Long> {
        final public static long WORD_SIZE = 64;
        final private long a;
        final private long k;
        final private int w;


        public Functor(int k) {
        	a=rand.nextInt();
        	this.k = k;
        	this.w= Long.SIZE;
        	}
        @Override
        public int hash(Long key) {
        	return (int)(a*key)>>>(w-k);
        }

        public long a() {
            return a;
        }

        public long k() {
            return k;
        }
    }
}
