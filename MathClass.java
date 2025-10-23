package HelloWorld;

public class MathClass {
    public static void main(String[] args) {
        int res = Math.round(3.1F);
        int ceilRes = (int) Math.ceil(3.1F);
        int floorRes = (int) Math.floor(3.9F);
        double powerRes = Math.pow(2,3);
        double sqrtRes = Math.sqrt(16);
        double maxRes = Math.max(10,20);
        double minRes = Math.min(10,20);
        double randomRes = Math.random(); // 0.0 to 1.0
        double scaledRandomRes = randomRes * 100; // 0.0 to 100.0
        double finalRandomRes = Math.round(scaledRandomRes); // 0 to 100        
        System.out.println(res);
        System.out.println(ceilRes);
        System.out.println(floorRes);
        System.out.println(powerRes);
        System.out.println(sqrtRes);
        System.out.println(maxRes);
        System.out.println(minRes);
        System.out.println(randomRes);
        System.out.println(scaledRandomRes);
        System.out.println(finalRandomRes);

        

    }
    
}
