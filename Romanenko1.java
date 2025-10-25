import java.util.Scanner;

public class Romanenko1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Введіть першу дату (день місяць рік):");
        int d1 = s.nextInt(), m1 = s.nextInt(), y1 = s.nextInt();
        System.out.println("Введіть другу дату (день місяць рік):");
        int d2 = s.nextInt(), m2 = s.nextInt(), y2 = s.nextInt();

        if(y1<y2)
            System.out.println("Перша дата раніша");
        else if(y1>y2)
            System.out.println("Друга дата раніша");
        else if(m1<m2)
            System.out.println("Перша дата раніша");
        else if(m1>m2)
            System.out.println("Друга дата раніша");
        else if(d1<d2)
            System.out.println("Перша дата раніша");
        else if(d1>d2)
            System.out.println("Друга дата раніша");
        else
            System.out.println("Дати однакові");
    }
}
