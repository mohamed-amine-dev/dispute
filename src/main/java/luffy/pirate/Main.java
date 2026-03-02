package luffy.pirate;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        Path folderPath = Path.of("Dispute-payp");

        try (Stream<Path> paths = Files.list(folderPath)) {
            paths.filter(Files::isRegularFile)
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                            System.out.println("Deleted: " + path);
                        } catch (IOException e) {
                            System.err.println("Failed to delete: " + path);
                        }
                    });
        } catch (IOException e) {
            System.err.println("Error accessing folder: " + e.getMessage());
        }

        //----------------------------------------Transit-----------------------------------------------
        ItemNotReceivedInTransit inTransit = ItemNotReceivedInTransit.builder()
                .customerName("k")
                .customerAddress("")
                .customerEmail("")
                .orderNumber("")
                .shippingDate("")
                .shippingPolicyURL("")
                .shippingCarrierName("")
                .trackingNumber("")
                .trackingURL("")
                .orderDate("")
                .build();



        //------------------------------------No--Address-------------------------------
        NotAsDescriptedNoAddress noAddress =  NotAsDescriptedNoAddress.builder()
                .customerName("")
                .refundAndReturnPolicyURL("")
                .build();



        //-----------------------------------With---Shipping------Address-------------------------
        NotAsDescriptedWithShippingAddress shippingAddress =  NotAsDescriptedWithShippingAddress.builder()
                .customerName("")
                .shippingAddress("")
                .build();





        //------------------------------------------Delivered----------------------------------------------
        ItemNotReceivedDelivered delivered =   ItemNotReceivedDelivered.builder()
                .customerName("")
                .customerAddress("")
                .customerEmail("")
                .orderNumber("")
                .shippingDate("")
                .shippingPolicyURL("")
                .shippingCarrierName("")
                .trackingNumber("")
                .trackingURL("")
                .orderDate("")
                .deliveryDate("")
                .build();
        /*
* customer name :

order number :

order date :

shipping carrier:

shipping date :

Delivered date:

customer address:

shipping policies url:

tracking number:

tracking url:

customer email address:
* */
        delivered.loadDataIntoFile();
        inTransit.loadDataIntoFile();
        noAddress.loadDataIntoFile();
        shippingAddress.loadDataIntoFile();




    }
}