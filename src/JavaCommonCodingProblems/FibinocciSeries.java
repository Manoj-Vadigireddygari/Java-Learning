package JavaCommonCodingProblems;

public class FibinocciSeries {

    public int fibi(int n){

        if(n <= 1) return n;


       return fibi(n - 1) + fibi(n - 2);

    }

    public static void main(String[] args) {
        FibinocciSeries f = new FibinocciSeries();

        System.out.println(f.fibi(10));
    }
}
