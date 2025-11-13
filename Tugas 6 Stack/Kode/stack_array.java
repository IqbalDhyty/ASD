import java.util.Scanner;

public class stack_array {

  
    private static final int MAX_SIZE = 10; 

    Scanner masuk = new Scanner(System.in);
    int choice, i;
    char item;
    char arr_stack[] = new char[MAX_SIZE];
    int count = 0;
    int keluar = 0;

    public void push(char item) {
        if (count == MAX_SIZE) {
            System.out.print("\n# Stack Penuh");
        } else {
      
            for (i = count; i > 0; i--) {
                arr_stack[i] = arr_stack[i - 1];
            }
            arr_stack[0] = item; 
            System.out.print("\n# PUSH: " + item);
            count++;
        }
    }

    public void pop() {
        if (count == 0) {
            System.out.print("\n## Stack kosong");
        } else {
          
            char popped_item = arr_stack[0]; 
            System.out.print("\n## POP Value: " + popped_item);
            
      
            for (i = 0; i < count - 1; i++) {
                arr_stack[i] = arr_stack[i + 1];
            }
            count--;
        }
    }

    public void printAll() {
        System.out.print("\n## Stack Size : " + count);
       
        for (i = 0; i < count; i++) {
            System.out.print("\n## No Urut/index: " + i + ", Value: " + arr_stack[i]);
        }
    }

    public void menu() {
        System.out.print("\n\nMasukkan operasi yang akan dilakukan (1:push, 2:pop, 3:print, 4:exit): ");
        choice = masuk.nextInt();
        masuk.nextLine(); 

        switch (choice) {
            case 1: {
                System.out.print("\nMasukkan huruf yang akan dipush: ");
                item = masuk.nextLine().charAt(0); 
                push(item);
            }
            break;
            case 2:
                pop();
                break;
            case 3:
                printAll();
                break;
            case 4:
                keluar = 1;
                System.out.println("Keluar dari program.");
                break;
            default:
                System.out.print("\nPilihan tidak valid. Coba lagi.");
                break;
        }
    }

    public static void main(String[] args) {
        stack_array s = new stack_array();
        do {
            s.menu();
        } while (s.keluar == 0);
    }
}