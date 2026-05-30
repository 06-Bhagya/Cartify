package com.m15.cartify.service;

import com.m15.cartify.entity.Order;

public interface InvoiceService {
    byte[] generateInvoice(Order order) throws Exception;
}
