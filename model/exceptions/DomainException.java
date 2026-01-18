package model.exceptions;

public class DomainException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String msg = "Withdraw Error : ";
	
	public DomainException(String msg) {
		super(msg);
		this.setMsg(this.getMsg() + msg);
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}
	
}
