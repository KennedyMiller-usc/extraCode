
public class DivisionByZeroException extends Exception {
	
	//super-calls the Parent/super class "Exception's" constructor
	
	public DivisionByZeroException() 
	{
		super("Cannot divide by zero!"); 
	}
	
	public DivisionByZeroException(String msg)
	{
		super(msg); 
	}
	
	

}
