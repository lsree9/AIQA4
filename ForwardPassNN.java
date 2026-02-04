public class ForwardPassNN {

    // Sigmoid activation function
    static double sigmoid(double x) {
        return 1 / (1 + Math.exp(-x));
    }

    public static void main(String[] args) {

        // Input values
        double input1 = 0.5;
        double input2 = 0.8;

        // Weights and bias for hidden layer
        double w1 = 0.4;
        double w2 = 0.6;
        double biasHidden = 0.1;

        // Hidden layer calculation
        double hiddenInput = (input1 * w1) + (input2 * w2) + biasHidden;
        double hiddenOutput = sigmoid(hiddenInput);

        // Weights and bias for output layer
        double w3 = 0.7;
        double biasOutput = 0.2;

        // Output layer calculation
        double outputInput = (hiddenOutput * w3) + biasOutput;
        double finalOutput = sigmoid(outputInput);

        // Display all calculations
        System.out.println("----- Neural Network Forward Pass -----");
        System.out.println("Input 1: " + input1);
        System.out.println("Input 2: " + input2);

        System.out.println("\nHidden Layer Calculation:");
        System.out.println("Hidden Input (weighted sum): " + hiddenInput);
        System.out.println("Hidden Output (after sigmoid): " + hiddenOutput);

        System.out.println("\nOutput Layer Calculation:");
        System.out.println("Output Input (weighted sum): " + outputInput);
        System.out.println("Final Output (after sigmoid): " + finalOutput);
    }
}
