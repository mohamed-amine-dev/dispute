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
public class NotAsDescriptedNoAddress {
    private String refundAndReturnPolicyURL;
    private String customerName;

    public void loadDataIntoFile(){
//        if(refundAndReturnPolicyURL.isBlank() || customerName.isBlank()){
//            throw new RuntimeException("You Have To Provide All Data");
//        }
        var text = """
                Dear %s,
                
                I hope this message finds you well. We appreciate your prompt communication regarding the issue you've encountered with the product you purchased from us. We sincerely apologize for any inconvenience this may have caused.
                
                To ensure a swift resolution, we kindly ask you to review our return policy, which outlines the necessary steps for returning the item. You can find the details on our website at the following link: %s
                
                In accordance with our policy, we request that you return the product to the specified address provided in the return instructions. Once we receive the returned item and confirm its condition, we will process a full refund to your PayPal account.
                
                We understand the importance of resolving this matter promptly and want to assure you that we are committed to providing a satisfactory resolution. If you encounter any difficulties or have further questions during the return process, please don't hesitate to contact our customer support team
                
                We value your business and appreciate your understanding as we work to rectify this situation. Thank you for your cooperation, and we look forward to resolving this matter to your satisfaction.
                
                
                """.formatted(customerName,refundAndReturnPolicyURL);
        Path filePath = Path.of("Dispute-payp",customerName+"not-as-described-no-address.txt");
        try{
            Files.writeString(filePath, text);
            System.out.println("file created successfully");

        }catch(Exception e){
            System.out.println("Something went wrong");
        }
    }
}
