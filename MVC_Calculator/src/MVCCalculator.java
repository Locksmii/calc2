public class MVCCalculator {

    public static void main(String[] args){

        CalculatorView theView = new CalculatorView();
        CalculatorModel theModel = new CalculatorModel();
        CalculationController theController = new CalculationController(theView, theModel);
        theView.setVisible(true);
    }
}
