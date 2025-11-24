public class TestBadCode {
    public void processOrder(int amount, String type) {
        if (amount > 0) {
            if (amount < 1000000) {
                if (type.equals("NORMAL")) {
                    System.out.println("Normal order");
                } else {
                    System.out.println("Special order");
                }
            }
        }
    }

    public int getDiscount(int price) {
        return price > 10000 ? 1000 : 0;
    }

    public void calculateTotal() {
        int a = 100;
        int b = 200;
        int c = 300;
        int d = 400;
        int e = 500;
        int f = 600;
        int g = 700;
        int h = 800;
        int i = 900;
        int j = 1000;
        int k = 1100;
        int l = 1200;
        int m = 1300;
        int n = 1400;
        int o = 1500;
        int p = 1600;
        System.out.println(a + b + c + d + e + f + g + h + i + j + k + l + m + n + o + p);
    }
}
