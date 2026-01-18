import java.util.Scanner;



public static void main(String[] args) {
    Scanner nthTermScanner = new Scanner(System.in);
    System.out.println("enter the term u looking for");
    String nthTermString = nthTermScanner.nextLine();
    int nthTerm = Integer.parseInt(nthTermString);
    int firstTerm = 1;
    int secondTerm = 1;
    int finalTerm = 0;
    if (nthTerm == 1) {
        System.out.println(firstTerm);
    }
    else if (nthTerm == 2) {
        System.out.println(secondTerm);
    }
    else   {
        for ( int inc = 0; inc < nthTerm - 2; inc++) {
            finalTerm = firstTerm + secondTerm;
            firstTerm = secondTerm;
            secondTerm = finalTerm;
        }
        System.out.println(finalTerm);
    }
}

