import java.util.List;
import java.util.Scanner;

public class AssetQueueDriver {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        AssetQueue queue = new AssetQueue();

        int choice = 0;

        while (choice != 8) {

            System.out.println("\n===== ASSET MANAGEMENT MENU =====");

            System.out.println("1. Add Asset");
            System.out.println("2. Remove Asset");
            System.out.println("3. Retrieve Front Asset");
            System.out.println("4. Display Queue Size");
            System.out.println("5. Display Sorted Assets");
            System.out.println("6. Add Dependency");
            System.out.println("7. Check Asset Retrieval");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter asset name: ");
                    String name = input.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = input.nextInt();
                    input.nextLine();

                    queue.addAsset(new Asset(name, quantity));

                    System.out.println("Asset added.");
                    break;

                case 2:

                    System.out.print("Enter asset name to remove: ");
                    String removeName = input.nextLine();

                    queue.removeAsset(removeName);

                    System.out.println("Asset removed.");
                    break;

                case 3:

                    Asset retrieved = queue.retrieveAsset();

                    if (retrieved != null) {
                        System.out.println("Retrieved: " + retrieved);
                    }
                    else {
                        System.out.println("Queue is empty.");
                    }

                    break;

                case 4:

                    System.out.println("Queue Size: " + queue.getQueueSize());

                    break;

                case 5:

                    List<Asset> sorted = queue.getSortedAssets();

                    System.out.println("Sorted Assets:");

                    for (Asset asset : sorted) {
                        System.out.println(asset);
                    }

                    break;

                case 6:

                    System.out.print("Enter asset needing dependency: ");
                    String asset1 = input.nextLine();

                    System.out.print("Enter dependency asset: ");
                    String asset2 = input.nextLine();

                    queue.addDependency(asset1, asset2);

                    System.out.println("Dependency added.");

                    break;

                case 7:

                    System.out.print("Enter asset name: ");
                    String check = input.nextLine();

                    if (queue.canRetrieveAsset(check)) {
                        System.out.println("Asset can be retrieved.");
                    }
                    else {
                        System.out.println("Asset cannot be retrieved yet.");
                    }

                    break;

                case 8:

                    System.out.println("Exiting program.");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}