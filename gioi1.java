import java.util.Scanner;

public class gioi1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap kich thuoc mang: ");
        int n =  sc.nextInt();
        int[] a  = new int[n];
        for(int i=0;i<n;i++){
            System.out.println("nhap phan tu cua mang: ");
            a[i] = sc.nextInt();
        }
        for (int i=0;i<n-1;i++){
            int max = i;
            for (int j=i+1;j<n;j++){
                if (a[j]>a[i]){
                    max = j;
                }
            }
            int  temp = a[max];
            a[i] = a[max];
            a[max] = a[i];
        }
        System.out.println("mang sau khi sap xep giam dan:");
        for (int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println("\nnhap so can tim:");
        int x = sc .nextInt();
        int vttuyentinh = -1;
        for (int i=0;i<n;i++){
            if (a[i]==x){
                vttuyentinh = i;
                break;

            }
        }
        int left = 0, right = n-1;
        int vtnhiphan = -1;
        while (left<=right){
            int mind =  (left+right)/2;
            if (a[mind]==x){
                vtnhiphan = mind;
                break;
            }
            else if (a[mind]<x){
                right = mind-1;

            }else {
                left = mind+1;
            }
        }
    }
}
