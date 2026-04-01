
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Scanner scandouble = new Scanner(System.in);
        Scanner scanString = new Scanner(System.in);
        System.out.println("введие сколько файов ");
        int x = scan.nextInt();
        File [] arr = new  File[x];
        for (int i = 0 ; i < arr.length ; i ++)
        {
            System.out.println("Введите имя ");
            String name = scanString.nextLine();
            System.out.println("введите размер ");
            double razmer = scandouble.nextDouble();
            System.out.println("введите дату создания ");
            double date = scandouble.nextDouble();
            System.out.println("введите колиество обращений ");
            int obr = scan.nextInt();
            arr[i] = new File(name, razmer, date,obr);
        }
        System.out.println("Ввдите минимальный размер файла ");
        double hab_razmer = scandouble.nextDouble();
        System.out.println("введите максимальное число обращений ");
        int hab_obr = scan.nextInt();
        System.out.println("файлы больше заданного рзмера ");
        for (int j = 0; j < arr.length; j ++)
        {
            if (arr[j].razmer >= hab_razmer) {
                System.out.println(arr[j].neme);
            }
        }
        System.out.println("файлы с чслом обращений болше введённого ");
        for (int l = 0; l < arr.length; l ++)
        {
            if (arr[l].obr >= hab_obr)

            {
                System.out.println(arr[l].neme);
            }
        }
    }
}
class  File
{
    String neme ;
    double razmer;
    double date ;
    int obr ;
    public File(String neme, double razmer ,double date, int obr)
    {
        this.neme =neme;
        this.razmer = razmer;
        this.date =date;
        this.obr =obr;
    }
}