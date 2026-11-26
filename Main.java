void main() {
//Q-1:
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a number: ");
    int num = input.nextInt();
    System.out.println("Enter the second number: ");
    int num2 = input.nextInt();
    System.out.println(num + " + " + num2 + " = " + (num + num2));
    System.out.println(num + " - " + num2 + " = " + (num - num2));
    System.out.println(num + " x " + num2 + " = " + (num * num2));
    System.out.println(num + " / " + num2 + " = " + (num / num2));
    System.out.println(num + " mod " + num2 + " = " + (num % num2));

//Q-2:
    System.out.println("Enter a number:");
    int number6 = input.nextInt();
    int i = 1;
    int result = 0;
    while (i <= 10) {
        result = number6 * i;
        System.out.println(number6 + " x " + i + " = " + result);
        i++;
    }

//Q-3:
    System.out.println("Enter The Radius:");
    double r = input.nextDouble();
    System.out.println("Perimeter is= " + r * 2 * Math.PI);
    System.out.println("Area is= " + (r * r) * Math.PI);

//Q-4:

System.out.println("Enter a count of number: ");
int i4 = 1;
double count =Math.random();
while(i4>count) {
    i4 = input.nextInt();
    int sum = i4 + i4;
    double avr = (int) (sum / count);
    System.out.println("The Average is: " + avr);
    i4--;

//Q-5:
    System.out.println("Enter The first number:");
    int f1 = input.nextInt();
    System.out.println("Enter The second number:");
    int f2 = input.nextInt();
    System.out.println("Enter The third number:");
    int f3 = input.nextInt();

    if ((f1 += f2) == f3) {
        System.out.print("The result is " + true);
    } else {
        System.out.print("The result is " + false);

    }

//Q-6

//Q-7
    System.out.println("\nEnter a number: ");
    int number = input.nextInt();
    if (number % 2 == 0) {
        System.out.println("The number is Even");
    } else {
        System.out.println("The number ih odd");
    }

//Q-8
    System.out.println("Enter the temperature in Centigrade:");
    double C = input.nextDouble();
    System.out.println("Temperature in Fahrenheit is: " + (32 + C * 1.8));

//Q-9 i did not finsh
    System.out.println("Enter a text: ");
    String text = input.nextLine();
    input.nextLine();
    System.out.println("Enter a index: ");
    int index = input.nextInt();
      do{
        System.out.print(text.charAt(index));

    }
     while(text.length()==text.charAt(index));


//Q-10
    System.out.println("Enter the width: ");
    double width = input.nextDouble();
    System.out.println("Enter the Heigh: ");
    double height = input.nextDouble();
    System.out.println("Area is= " + width * height);
    System.out.println("Perimeter is= " + 2 * (width + height));

//Q-11
    System.out.println("Enter the first number:");
    int number1 = input.nextInt();
    System.out.println("Enter the second number:");
    int number2 = input.nextInt();
    if (number1 > number2) {
        System.out.println(number1 + " > " + number2);
        System.out.println(number1 + " != " + number2);
        System.out.println(number1 + " >= " + number2);

    } else if (number2 > number1) {
        System.out.println(number2 + " > " + number1);
        System.out.println(number2 + " != " + number1);
        System.out.println(number2 + " >= " + number1);

    }

//Q-12
    System.out.println("Enter Seconds: ");
    int seconds = input.nextInt();
    int mins = seconds / 3600;
    int hours = seconds / 3600;
    System.out.println((hours) + ":" + (mins) + ":" + seconds / 3600);


//Q-13
    System.out.println("Enter The first number: ");
    int first = input.nextInt();
    System.out.println("Enter The second number: ");
    int second = input.nextInt();
    System.out.println("Enter The third number: ");
    int third = input.nextInt();
    System.out.println("Enter The fourth number: ");
    int fourth = input.nextInt();
    if (first == second && first == third && third == fourth) {
        System.out.println("Numbers are equal.");
    } else {
        System.out.println("Numbers are not equal!");

    }

//Q-14
    System.out.println("Enter a number: ");
    int n2 = input.nextInt();
    if (n2 > 0) {
        System.out.println("Number is positive.");
    } else if (n2 == 0) {
        System.out.println("Number is zero.");
    } else {
        System.out.println("Number is negative.");
    }
//Q-15
//Q-16
//Q-17
//Q-18


}
}

