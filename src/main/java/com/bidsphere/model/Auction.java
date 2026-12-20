package com.bidsphere.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Auction {

	private int id;
	private int productId;
	private String productName;
	private BigDecimal startingPrice;
	private BigDecimal currentPrice;
	private BigDecimal minIncrement;
	private String productDescription;
	private int sellerId;
	private String sellerName;
	private LocalDateTime startTime;
	private LocalDateTime endTime;

	private Integer winnerId;
	private String winnerName;
	private BigDecimal winningAmount;

	private String status;

	public Auction() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public BigDecimal getStartingPrice() {
		return startingPrice;
	}

	public void setStartingPrice(BigDecimal startingPrice) {
		this.startingPrice = startingPrice;
	}

	public BigDecimal getCurrentPrice() {
		return currentPrice;
	}

	public void setCurrentPrice(BigDecimal currentPrice) {
		this.currentPrice = currentPrice;
	}

	public BigDecimal getMinIncrement() {
		return minIncrement;
	}

	public void setMinIncrement(BigDecimal minIncrement) {
		this.minIncrement = minIncrement;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public LocalDateTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public String getSellerName() {
		return sellerName;
	}

	public void setSellerName(String sellerName) {
		this.sellerName = sellerName;
	}

	public int getSellerId() {
		return sellerId;
	}

	public void setSellerId(int sellerId) {
		this.sellerId = sellerId;
	}

	public Integer getWinnerId() {
		return winnerId;
	}

	public void setWinnerId(Integer winnerId) {
		this.winnerId = winnerId;
	}

	public String getWinnerName() {
		return winnerName;
	}

	public void setWinnerName(String winnerName) {
		this.winnerName = winnerName;
	}

	public BigDecimal getWinningAmount() {
		return winningAmount;
	}

	public void setWinningAmount(BigDecimal winningAmount) {
		this.winningAmount = winningAmount;
	}

}
