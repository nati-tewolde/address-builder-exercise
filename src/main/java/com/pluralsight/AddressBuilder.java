package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Please provide the following information: \nFull name: ");
        String name = input.nextLine();

        StringBuilder address = new StringBuilder();
        address.append("\n");
        address.append(name);
        address.append("\n\n");

        System.out.print("\nBilling Street: ");
        String billingStreet = input.nextLine();

        address.append("Billing Address: \n");
        address.append(billingStreet);
        address.append("\n");

        System.out.print("Billing City: ");
        String billingCity = input.nextLine();

        address.append(billingCity);

        System.out.print("Billing State: ");
        String billingState = input.nextLine();

        address.append(", ");
        address.append(billingState);

        System.out.print("Billing Zip: ");
        String billingZip = input.nextLine();

        address.append(" ");
        address.append(billingZip);
        address.append("\n\n");

        System.out.print("\nShipping Street: ");
        String shippingStreet = input.nextLine();

        address.append("Shipping Address: \n");
        address.append(shippingStreet);
        address.append("\n");

        System.out.print("Shipping City: ");
        String shippingCity = input.nextLine();

        address.append(shippingCity);

        System.out.print("Shipping State: ");
        String shippingState = input.nextLine();

        address.append(", ");
        address.append(shippingState);

        System.out.print("Shipping Zip: ");
        String shippingZip = input.nextLine();

        address.append(" ");
        address.append(shippingZip);
        address.append("\n");

        String fullAddress = address.toString();
        System.out.println(fullAddress);

        input.close();

    }
}
