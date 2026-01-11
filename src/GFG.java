public class GFG {

    //recursive method example
    int fact(int n) {

        int result;

        if (n == 1) {
            return 1;
        }
        //bilgisayar ilk n i görüyor ve sonra yanındakiyle çarpıcam diyor
        // ama yanındakini hesaplamak için işlemi askıya alkıp recursive fonksiyona dalıyor
        // böyle böyle en aşşa yani n == 1 olana kadar gidiyor sonra adım adım değerleri geri döndürüyor.
        result = n * fact(n-1);
        return result;

    }
}

class Recursion {
    public static void main(String[] args) {
        GFG f = new GFG();

        System.out.println("Factorial of 3 "+ f.fact(3));
        System.out.println("Factorial of 5 "+ f.fact(5));
    }
}
