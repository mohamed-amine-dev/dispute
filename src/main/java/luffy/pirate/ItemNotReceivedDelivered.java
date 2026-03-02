package luffy.pirate;

import lombok.*;

import java.nio.file.Files;
import java.nio.file.Path;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter @ToString @Builder
public class ItemNotReceivedDelivered {
    private String customerName;
    private String orderNumber;
    private String orderDate;
    private String shippingCarrierName;
    private String shippingDate;
    private String deliveryDate;
    private String customerAddress;
    private String shippingPolicyURL;
    private String trackingNumber;
    private String trackingURL;
    private String customerEmail;
    public void loadDataIntoFile(){
//        if(customerAddress.isBlank()|| shippingCarrierName.isBlank()  || customerEmail.isBlank()||
//                trackingNumber.isBlank() ||
//                trackingURL.isBlank()|| customerName.isBlank() || shippingPolicyURL.isBlank()
//                || shippingDate.isBlank() || orderNumber.isBlank() || orderDate.isBlank()|| deliveryDate.isBlank() ){
//            throw new RuntimeException("You Have To Provide All Data");
//
//        }
        var text = """
                Thank you for reaching out about this matter.
                
                I see that %s has initiated a dispute for Order number %s on the basis that they did not receive the item. We strive for customer satisfaction, and I am happy to elaborate on
                the situation from our perspective.
                
                This order was placed on %s. According to records from %s, the item was shipped on %s, and arrived on %s at %s, the address provided by the customer at the time of the order.
                
                These dates fall within our Shipping and Delivery Policies, outlined here: %s.
                
                The customer received a shipping notification, including the tracking number %s and the following URL %s via email at %s.
                
                Here, I have attached screenshots of the tracking URL, screenshots of the customer’s order confirmation page, and screenshots of our shipping and delivery policies.
                
                I feel that this dispute should be resolved in favor of the seller. If you do not determine there is enough information to resolve the issue at this time, please let me know what else I can provide to assist in this matter.
                
                Thank you.
                """.formatted(customerName,orderNumber,orderDate,shippingCarrierName,shippingDate,deliveryDate,customerAddress,shippingPolicyURL,trackingNumber,trackingURL,customerEmail);;

        Path filePath = Path.of("Dispute-payp",customerName+"item-not-received-delivered.txt");
        try{
            Files.writeString(filePath, text);
            System.out.println("file created successfully");

        }catch(Exception e){
            System.out.println("Something went wrong");
        }
    }
}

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