package JavaCommonCodingProblems;

public class PrimeNumber {


    public boolean prime(int n){

        if(n < 1){
            return false;
        }
        else {
            for (int i = 2; i < Math.sqrt(n); i++) {
                if (n % i == 0) {
                    return false;
                }
            }
        }

        return true;

    }

    public static void main(String[] args) {
        PrimeNumber p = new PrimeNumber();

        System.out.println(p.prime(6));
    }
}
