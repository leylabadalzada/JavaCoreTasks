import  java.util.Date;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//    System.out.println("Task 1. Find max of two numbers:");
//    System.out.println(FindMax(2, 3));
//
//    System.out.println("\nTask 2. Dividing");
      Scanner scanner = new Scanner(System.in);
//    System.out.println(IsDivided(scanner.nextInt(), scanner.nextInt()));


//    System.out.println("\nTask 4. Sign.");
//    System.out.println(DetectSign(scanner.nextInt()));

//    System.out.println("\nTask 5. Get day of week as string");
//    System.out.println(DayOfWeek(scanner.nextInt()));
    System.out.println("\nTask 6. Square of a number");
    System.out.println(CalculateSquare(scanner.nextInt()));
}

static int FindMax(int a, int b){
    return a >= b ? a : b;
}

static boolean IsDivided(int a, int b){
    return a % b == 0;
}

static String CompareWithHundred(int number){
    return number >= 100 ? "Greater" : "Less";
}

static String DetectSign(int number){
    return number == 0 ? "0 is not positive, nor negative" : number > 0 ? "Positive" : "Negative";
}

static  String DayOfWeek(int day){
    switch (day){
        case 1:
            return "Monday";
        case 2:
            return "Tuesday";
        case 3:
            return "Wednesday";
        case 4:
            return "Thursday";
        case 5:
            return "Friday";
        case 6:
            return "Saturday";
        case 7:
            return "Sunday";
        default:
            return "Incorrect day!";
    }
}

static int CalculateSquare(int number){
    return (int)Math.pow(number, 2);
}




