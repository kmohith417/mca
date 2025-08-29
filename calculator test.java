calculator.java:
import org.junit.test;
import static org.junit.assert.assertEquals;
public class calculator test{
calculator calc=new calculator();
@test public void test addition() {assertEquals(15,calc.add(10,5));}
@test public void test subtraction() {assertEquals(5,calc.subtract(10,5));}
@test public void test multiplication() {assertEquals(50,calc.multiply(10,5));}
@test public void test division() {assertEquals(2,calc.divide(10,5));}}


