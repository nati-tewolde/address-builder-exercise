package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Please provide the following information: \nFull name: ");
        String name = input.nextLine();

        StringBuilder address = new StringBuilder();
        address.append("\n").append(name).append("\n\n");

        System.out.print("\nBilling Street: ");
        String billingStreet = input.nextLine();

        address.append("Billing Address: \n").append(billingStreet).append("\n");

        System.out.print("Billing City: ");
        String billingCity = input.nextLine();

        address.append(billingCity);

        System.out.print("Billing State: ");
        String billingState = input.nextLine();

        address.append(", ").append(billingState);

        System.out.print("Billing Zip: ");
        String billingZip = input.nextLine();

        address.append(" ").append(billingZip).append("\n\n");

        System.out.print("\nShipping Street: ");
        String shippingStreet = input.nextLine();

        address.append("Shipping Address: \n").append(shippingStreet).append("\n");

        System.out.print("Shipping City: ");
        String shippingCity = input.nextLine();

        address.append(shippingCity);

        System.out.print("Shipping State: ");
        String shippingState = input.nextLine();

        address.append(", ").append(shippingState);

        System.out.print("Shipping Zip: ");
        String shippingZip = input.nextLine();

        address.append(" ").append(shippingZip).append("\n");

        String fullAddress = address.toString();
        System.out.println(fullAddress);

        input.close();

    }
}
