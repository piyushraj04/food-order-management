package com.foodorder.management.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.foodorder.management.dao.MenuItemDao;
import com.foodorder.management.dao.OrderDao;
import com.foodorder.management.dto.ResponseStructure;
import com.foodorder.management.entity.MenuItem;
import com.foodorder.management.entity.Order;
import com.foodorder.management.entity.OrderItem;
import com.foodorder.management.entity.Payment;
import com.foodorder.management.entity.PaymentMethod;
import com.foodorder.management.entity.PaymentStatus;

@Service
public class OrderService {

	@Autowired
	private OrderDao orderDao;

	@Autowired
	private MenuItemDao menuItemDao;

	public ResponseEntity<ResponseStructure<Order>> placeOrder(Order order) {
		ResponseStructure<Order> response = new ResponseStructure<Order>();

		// for checking item available or not and menuitem id is there or not
		for (OrderItem oi : order.getOrderItems()) {

			if (oi.getMenuItem() == null || oi.getMenuItem().getItemId() == null) {
				throw new RuntimeException("Menu item not found");
			}

			Optional<MenuItem> opt = menuItemDao.getMenuItemById(oi.getMenuItem().getItemId());

			if (opt.isEmpty()) {
				throw new RuntimeException("Menu item not found for id: " + oi.getMenuItem().getItemId());
			}
			MenuItem mi = opt.get();
			if (mi.isAvailability() == false) {
				throw new RuntimeException("Item is not available...");
			}

			oi.setMenuItem(mi); // set menu item full record with the help of id for future uses
		}

		order.setOrderDateTime(LocalDateTime.now());
		Double totalPrice = 0.0;
		// calculate price
		for (OrderItem oi : order.getOrderItems()) {
			MenuItem item = oi.getMenuItem();
			if (item == null) {
				throw new RuntimeException("Menu item not found");
			}
			Double price = item.getPrice();

			oi.setPrice(price);
			Integer qty = oi.getQuantity();
			if (qty == null || qty <= 0) {
				throw new RuntimeException("Quantity of item must be minimum 1");
			}
			if (price == null || price < 0) {
				throw new RuntimeException("Invalid price...");
			}
			Double subtotal = price * qty;

			oi.setSubtotal(subtotal);

			totalPrice += oi.getSubtotal();

		}

		Payment payment = new Payment();
		payment.setAmount(totalPrice);
		payment.setPaymentMethod(PaymentMethod.NET_BANKING);
		payment.setPaymentStatus(PaymentStatus.PENDING);
		payment.setOrder(order);

		order.setPayment(payment);

		// set total amount of order
		order.setTotalAmount(totalPrice);

		if (order.getPayment().getAmount() != totalPrice) {
			throw new RuntimeException("Payment mismatch...");
		}

		if (order.getPayment() == null || order.getPayment().getPaymentStatus().equals("SUCCESS")
				|| order.getCustomer() == null || order.getOrderItems() == null) {
			throw new RuntimeException("Required filled are missed...");
		} else {
			orderDao.placeOrder(order);
		}

	}
}
