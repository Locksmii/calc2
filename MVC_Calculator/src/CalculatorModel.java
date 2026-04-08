
public class CalculatorModel {
    private int calculationValue; // storage location for data

    //Provide methods for the calculation
    public void addTwoNumbers(int firstNumber, int secondNumber){
        calculationValue = firstNumber + secondNumber;
    }
    //provision of access to the data
    public int getCalculationValue(){
        return calculationValue;
    }


}