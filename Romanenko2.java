import java.util.Scanner;

public class Romanenko2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть текст:");
        String text = sc.nextLine();
        int c = 0;
        int i = 0;

        while(i < text.length()){
            char ch = text.charAt(i);
            if(ch=='.' || ch=='!' || ch=='?') c++;
            i++;
        }

        System.out.println("Кількість речень (while): " + c);

        int j=0, c2=0;
        if(text.length()>0){
            do{
                char ch2 = text.charAt(j);
                if(ch2=='.'||ch2=='!'||ch2=='?') c2++;
                j++;
            }while(j<text.length());
        }

        System.out.println("Кількість речень (do-while): " + c2);
    }
}
