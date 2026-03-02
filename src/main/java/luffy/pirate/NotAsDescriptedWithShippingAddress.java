package luffy.pirate;


import lombok.*;

import java.nio.file.Files;
import java.nio.file.Path;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class NotAsDescriptedWithShippingAddress {
    private String shippingAddress;
    private String customerName;

    public void loadDataIntoFile(){
//        if(shippingAddress.isBlank() || customerName.isBlank()){
//            throw new RuntimeException("You Have To Provide All Data");
//
//        }
        var text = """
                Dear %s,
                
                I hope this message finds you well. We understand your concerns regarding the product you received, and we sincerely apologize for any inconvenience caused. Resolving this matter promptly is our top priority, and we appreciate your cooperation in the process.
                
                To initiate the return and refund process, kindly follow the steps outlined below:
                
                Return Address:
                   %s
                
                Shipping Method:
                Use a reliable shipping method with tracking information. This will help both parties track the return and ensure the product reaches us safely.
                
                Refund Process:
                Once we receive the returned item and confirm its condition, we will initiate the refund process promptly.
                
                We appreciate your understanding and cooperation in resolving this matter. If you have any further questions or require assistance, feel free to contact our customer support team
                
                Thank you for your patience and cooperation.
                
                """.formatted(customerName, shippingAddress);
        Path filePath = Path.of("Dispute-payp",customerName+"not-as-described-with-shipping-address.txt");
        try{
            Files.writeString(filePath, text);
            System.out.println("file created successfully");

        }catch(Exception e){
            System.out.println("Something went wrong");
        }
    }
}
