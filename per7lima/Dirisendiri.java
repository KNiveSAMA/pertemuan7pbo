package per7lima;

public class Dirisendiri{
    public int faktorial(int n) {
        if (n == 1) {
            return 1; 
        } else {
            return n * faktorial(n - 1); 
        }
    }
}
