import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

public class NumberCheck {

    public boolean isOdd(int num) {
        if (num % 2 != 0)
            return true;
        else
            return false;
    }

    public boolean isEven(int num) {
        if (num % 2 == 0)
            return true;
        else
            return false;
    }

    public boolean isPrime(int num) {
        int count = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }
        if (count == 2)
            return true;
        else
            return false;
    }

    public int factorial(int num) {
        int fact = 1;
        for (int i = 1; i <= num; i++) {
            fact = fact * i;
        }
        return fact;
    }
}

class OddTest {

    @Test
    public void testOdd() {
        NumberCheck obj = new NumberCheck();
        assertEquals(true, obj.isOdd(5));
    }
}

class EvenTest {

    @Test
    public void testEven() {
        NumberCheck obj = new NumberCheck();
        assertEquals(true, obj.isEven(10));
    }
}

class PrimeTest {

    @Test
    public void testPrime() {
        NumberCheck obj = new NumberCheck();
        assertEquals(true, obj.isPrime(7));
    }
}

class FactorialTest {

    @Test
    public void testFactorial() {
        NumberCheck obj = new NumberCheck();
        assertEquals(120, obj.factorial(5));
    }
}

@RunWith(Suite.class)
@Suite.SuiteClasses({
        OddTest.class,
        EvenTest.class,
        PrimeTest.class,
        FactorialTest.class
})
class AllTestSuite {
}
