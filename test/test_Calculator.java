public class test_Calculator {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        if(calculator.add(2, 3) != 5){
            throw new AssertionError("Addition test failed");
        }
       // assert calculator.add(2, 3) == 5 ;
        assert calculator.subtract(5, 3) == 2 : "Subtraction test failed";
        assert calculator.multiply(4, 3) == 12 : "Multiplication test failed";
        assert calculator.divide(10, 2) == 5 : "Division test failed";
        try {
            calculator.divide(10, 0);
            assert false : "Division by zero test failed";
        } catch (IllegalArgumentException e) {
            assert e.getMessage().equals("Cannot divide by zero") : "Division by zero exception message incorrect";
        }
        
        System.out.println("All tests passed!");
    }
}