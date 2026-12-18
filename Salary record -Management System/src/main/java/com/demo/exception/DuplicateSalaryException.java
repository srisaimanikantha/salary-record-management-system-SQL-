package com.demo.exception;

public class DuplicateSalaryException extends Exception {
	public DuplicateSalaryException(String msg) {
		super(msg);
	}
}