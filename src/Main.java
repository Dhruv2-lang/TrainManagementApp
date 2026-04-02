//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;

 class UseCase1TrainConsistMgmt {

    public static void main(String[] args) {

        List<String> trainConsist = new ArrayList<>();

        System.out.println("=== Train Consist Initialized ===");
        System.out.println("Total bogies: " + trainConsist.size());

        if (trainConsist.isEmpty()) {
            System.out.println("Train is currently empty.");
        } else {
            System.out.println("Train bogies: " + trainConsist);
        }

        System.out.println("=================================");
    }
}