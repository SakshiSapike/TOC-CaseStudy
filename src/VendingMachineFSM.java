import java.util.Scanner;
public class VendingMachineFSM {
    enum State {
        IDLE, MONEY_COLLECTION, SELECTION, VALIDATION,
        DISPENSE, CHANGE_RETURN, ERROR
    }

    private State currentState = State.IDLE;
    private int balance = 0; private int
            productPrice = 20; // Example price
    public void insertCoin(int coin) { if
    (currentState == State.IDLE || currentState ==
                    State.MONEY_COLLECTION) {
        currentState = State.MONEY_COLLECTION;
        balance += coin;
        System.out.println("Coin inserted: ₹" + coin);
        System.out.println("Total Balance: ₹" + balance);
    }
    }
    public void selectProduct() { if (currentState ==
            State.MONEY_COLLECTION) {
        currentState = State.SELECTION;
        System.out.println("Product selected."); validate();
    }
    }
    private void validate() {
        currentState = State.VALIDATION;
        if (balance >= productPrice) {
            currentState = State.DISPENSE;
            dispenseProduct();
        } else {
            currentState = State.ERROR;
            System.out.println("Error: Insufficient Balance!");
        }
    }
    private void dispenseProduct() {
        System.out.println("Dispensing product...");
        balance -= productPrice;
        currentState = State.CHANGE_RETURN;
        returnChange();
    }
    private void returnChange() {

        System.out.println("Returning Change: ₹" + balance);
        balance = 0;
        currentState = State.IDLE;
        System.out.println("Back to IDLE state.\n");
    }
    public static void main(String[] args) {
        VendingMachineFSM vm = new VendingMachineFSM();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Insert Coin (1,2,5,10)");
            System.out.println("2. Select Product");
            System.out.println("3. Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter coin: ");
                    int coin = sc.nextInt();
                    vm.insertCoin(coin);
                    break;
                case 2:
                    vm.selectProduct();
                    break;
                case
                        3:
                    System.exit(0);

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}