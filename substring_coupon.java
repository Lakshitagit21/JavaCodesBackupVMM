/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
import java.util.*;

public class substring_coupon {

    public static void main(String[] args) {
        /*
        
        String s2 = "Hey, I thought you may like this Airtel Prepaid voucher on Google Pay!\n"
                + "New Prepaid SIM\n"
                + "Get Unlimited 5G + 2GB data & Home Delivery\n"
                + "Expiring in 1 day\n"
                + "https://www.airtel.in/new-connection/prepaid-sim/?utm_source=pfx_prepaid_GPay&utm_medium=Gpay&utm_campaign=Pfx_Airtel_Prepaid_All_May24_2GB_offer\n"
                + "\n"
                + "Voucher Code: QVS7258455724296";
        System.out.println(s2);
        System.out.println("");

        String s3 = """
                   Hey, I thought you may like this Airtel Prepaid voucher on Google Pay!
                   New Prepaid SIM
                   Get Unlimited 5G + 2GB data & Home Delivery
                   Expiring in 1 day
                   https://www.airtel.in/new-connection/prepaid-sim/?utm_source=pfx_prepaid_GPay&utm_medium=Gpay&utm_campaign=Pfx_Airtel_Prepaid_All_May24_2GB_offer
                   
                   Voucher Code: QVS7258455724296""";
        System.out.println(s3);
        System.out.println("");
         */

//        String s2 = """
//                  Hey, I thought you may like this MoonStore voucher on Google Pay!
//                  Get free
//                  Hydration Stick, pay only shipping ₹79
//                  Expiring in 7 days
//                  https://themoonstore.in/collections/hydration-stick-offer?utm_source=GPAY&utm_medium=SAMSTICK&utm_campaign=JUNE&utm_id=AFFLIATE
//                  
//                  Voucher code: GPAY78658NSTK""";
//        System.out.println(s2);

        //for scanner input:
        Scanner sc = new Scanner(System.in);
        System.out.println("enter code");
        String s2 = "";
        while (sc.hasNextLine()) {
            s2 += sc.nextLine() + "\n";
            if (s2.contains("ode:")) {
                break;
            }
        }
        System.out.println("\n\n\n" + s2 + "\n\n\n");

        System.out.println("\nstarted:");
        String companyName = s2.substring(s2.indexOf("this") + 5, s2.indexOf("voucher") - 1);
        System.out.println("company name: " + companyName);

        String benefit = s2.substring(s2.indexOf("Pay!") + 5, s2.indexOf("Expiring") - 1);
        benefit = benefit.replace("\n", ": ");
        System.out.println("benefit: " + benefit);

        String expiration = s2.substring(s2.indexOf("Expiring in") + 12, s2.indexOf("day") - 1);
        System.out.println("expiration: " + expiration);

        String link = s2.substring(s2.indexOf("http"), s2.indexOf("Voucher") - 2);
        System.out.println("link: " + link);

        String voucherCode = s2.substring(s2.indexOf("ode:") + 5);
        System.out.println("voucher: " + voucherCode);
    }
}
