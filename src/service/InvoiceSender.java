package service;

import model.Invoice;

public class InvoiceSender {

    private InvoiceFormatter formatter = new InvoiceFormatter();

    public void sendByEmail(Invoice invoice, String email) {
        String formattedInvoice = formatter.format(invoice);

        System.out.println("Sending invoice to " + email + ":\n" + formattedInvoice);
    }
}
