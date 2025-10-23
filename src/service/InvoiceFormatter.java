package service;

import model.Invoice;
import model.Item;

public class InvoiceFormatter {

    public String format(Invoice invoice) {
        StringBuilder formatted = new StringBuilder("Invoice for " + invoice.getCustomer() + "\n");

        for (Item item : invoice.getItems()) {
            formatted.append(item.getName())
                     .append(": ")
                     .append(item.getQuantity())
                     .append(" x ")
                     .append(item.getPrice())
                     .append(" = ")
                     .append(item.getQuantity() * item.getPrice())
                     .append("\n");
        }

        formatted.append("Total: ").append(invoice.calculateTotal());

        return formatted.toString();
    }
}
