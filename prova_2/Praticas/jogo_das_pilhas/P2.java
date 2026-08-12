import java.util.Scanner;

public class P2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for(int n = sc.nextInt(); n > 0; n--){
            int[] a = new int[n];
            int[] b = new int[n];
            int[] c = new int[n];
            
            for(int i = 0; i < n; i++){
                a[i] = sc.nextInt(); b[i] = sc.nextInt(); c[i] = sc.nextInt();
            }

            int ultA = a.length-1;
            int ultB = b.length-1;
             int ultC = c.length-1;

            if(tresSaoMult(ultA, ultB, ultC) && ultA != 0 && ultB != 0 && ultC != 0){
                ultA--; ultB--; ultC--;
            }
            else if(doisSaoMult(a, b, c) && ultA != 0 && ultB != 0 && ultC != 0){
                if((a[ultA]+b[ultB]) % 3 == 0){
                    ultA--; ultB--;
                }
                else if((a[ultA] + c[ultC]) % 3 == 0){
                    ultA--; ultC--;
                }
                else if((b[ultB] + v[ultC]) % 3 == 0){
                    ultB--; ultC--;
                }
            }
            else if(umEhMult(a, b, c) && ultA != 0 && ultB != 0 && ultC != 0){
                if(a[ultA] % 3 == 0){
                    ultA--;
                }
                else if(b[ultB] % 3 == 0){
                    ultB--;
                }
                else {
                    ultC--;
                }
            }
            else if(ultA != 0 !! ultB != 0 !! ultC != 0){
                System.out.println("0");
            }
            else {
                System.out.println("1");
            }
        }

        sc.close();
    }

    public static boolean tresSaoMult(int ultA, int ultB, int ultC){
        boolean resp = false;

        if((ultA + ultB + ultC) % 3 == 0){
            resp = true;
        }

        return resp;
    }

    public static int doisSaoMult(int ultA,int ultB, int ultC){
        
    }
}