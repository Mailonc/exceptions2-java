package model.entities;

import model.exceptions.BusinessException;

public class Account {
	private Integer number;
	private String holder;
	private Double balance;
	private Double withdrawLimit;
	
	public Account(Integer namber, String holder, Double balance, Double withdrawLimit) {
		this.number = namber;
		this.holder = holder;
		this.balance = balance;
		this.withdrawLimit = withdrawLimit;
	}

	public Integer getNamber() {
		return number;
	}

	public void setNamber(Integer namber) {
		this.number = namber;
	}

	public String getHolder() {
		return holder;
	}

	public void setHolder(String holder) {
		this.holder = holder;
	}

	public Double getBalance() {
		return balance;
	}

	public Double getWithdrawLimit() {
		return withdrawLimit;
	}

	public void setWithdrawLimit(Double withdrawLimit) {
		this.withdrawLimit = withdrawLimit;
	} 
	
	public void deposit(double amount) {
		 balance += amount;
			
	}
	public void withdraw(double amount) throws BusinessException {
		if (amount > withdrawLimit) {
			
			throw new BusinessException("The amount exceeds withdraw limit");
		}
		if(amount > balance) {
			
			throw new BusinessException("Not enough balance");
		}
		
		
		balance -= amount;
	}

}
