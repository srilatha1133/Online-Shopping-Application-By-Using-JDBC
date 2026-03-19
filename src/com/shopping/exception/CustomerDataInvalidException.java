package com.shopping.exception;

public class CustomerDataInvalidException extends RuntimeException {
	private String exceptionmsg;

	public CustomerDataInvalidException() {
		super();
	}

	public CustomerDataInvalidException(String exceptionmsg) {
		super();
		this.exceptionmsg = exceptionmsg;
	}

	public String getExceptionmsg() {
		return exceptionmsg;
	}

	public void setExceptionmsg(String cemailid) {
		this.exceptionmsg = exceptionmsg;
	}

	@Override
	public String toString() {
		return "CustomerDataInvalidException [exceptionmsg=" + exceptionmsg + "]";
	}
	

}
