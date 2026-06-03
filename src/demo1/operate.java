package demo1;

public class operate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // 1. Arithmetic Operators
        int a = 10, b = 3;
        System.out.println("Arithmetic:");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));
        System.out.println();

        // 2. Unary Operators
        int x = 5;
        System.out.println("Unary:");
        System.out.println("x = " + x);
        System.out.println("++x = " + (++x));
        System.out.println("x++ = " + (x++));
        System.out.println("--x = " + (--x));
        System.out.println("x-- = " + (x--));
        System.out.println("Final x = " + x);
        System.out.println();

        // 3. Assignment Operators
        int y = 10;
        System.out.println("Assignment:");
        y += 5;  // y = y + 5
        System.out.println("y += 5 → " + y);
        y *= 2;  // y = y * 2
        System.out.println("y *= 2 → " + y);
        y -= 4;  // y = y - 4
        System.out.println("y -= 4 → " + y);
        System.out.println();

        // 4. Relational Operators
        System.out.println("Relational:");
        System.out.println("a > b : " + (a > b));
        System.out.println("a < b : " + (a < b));
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println();

        // 5. Logical Operators
        boolean p = true, q = false;
        System.out.println("Logical:");
        System.out.println("p && q : " + (p && q));
        System.out.println("p || q : " + (p || q));
        System.out.println("!p : " + (!p));
        System.out.println();

        // 6. Bitwise Operators
        int m = 5;   // 0101
        int n = 3;   // 0011
        System.out.println("Bitwise:");
        System.out.println("m & n : " + (m & n));   // AND
        System.out.println("m | n : " + (m | n));   // OR
        System.out.println("m ^ n : " + (m ^ n));   // XOR
        System.out.println("~m : " + (~m));         // NOT
        System.out.println();

        // 7. Shift Operators
        System.out.println("Shift:");
        System.out.println("m << 1 : " + (m << 1)); // left shift
        System.out.println("m >> 1 : " + (m >> 1)); // right shift
        System.out.println("m >>> 1 : " + (m >>> 1)); // un
        System.out.println();

        // 8. Ternary Operator
        int max = (a > b) ? a : b;
        System.out.println("Ternary:");
        System.out.println("Max of a and b is: " + max);
        System.out.println();

        // 9. Type Casting
        System.out.println("Type Casting:");
        double d = 10.75;
        int castInt = (int) d; // Narrowing
        System.out.println("double to int: " + castInt);

        int num = 50;
        double castDouble = num; // Widening
        System.out.println("int to double: " + castDouble);
        System.out.println();
	
       
        int v = 29;
        boolean isPrime = true;

        for (int o = 2; o < n; o++) {
            if (n % o == 0) {
                isPrime = false;
                break;
            }
        }

        System.out.println(isPrime ? "Prime" : "Not Prime");

    }


	}


