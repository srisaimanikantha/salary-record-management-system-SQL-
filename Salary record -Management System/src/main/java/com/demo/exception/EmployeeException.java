package com.demo.exception;

public class EmployeeException extends Exception {
	public EmployeeException(String msg) {
		super(msg);
	}
	public EmployeeException(String msg, Throwable cause) {
		super(msg, cause);
	}
}