import java.util.Scanner; 

public class Calculator {
	
	private double result;
	
	private double precision=0.000001; 
	
	public Calculator()
	{
		this.result=0; 
	}
	
	public Calculator(double xResult)
	{
		//to do
	}
	
	public double getResult()
	{
		return this.result;
	}

	public void setResult(double xResult)
	{
		this.result=xResult;
	}
	
	public void calculate()
	{
		Scanner key=new Scanner(System.in); 
		
		boolean done=false; 
		
		while(!done)
		{
			System.out.println("Result= "+this.result);
			
			char op=key.next().charAt(0); 
			
			if(op=='e' || op=='E')
				
			{
				System.out.println("Exiting the program");
				done=true; 
			}
			
			else 
			{
				double num2=key.nextDouble(); 
				
				try 
				{
					this.result=evaluate(op, this.result, num2); 
				
				}
				
				catch(DivisionByZeroException e) 
				{
					System.out.println(e.getMessage()); 
				}
				catch(UnknownOperatorException e)
				{
					System.out.println(e.getMessage());
				}
				catch(Exception e)
				{
					System.out.println(e.getMessage()); 
				}
				finally {
					//code that always runs
					System.out.println("End of program!");
				}
			
			
					
					
		}
	}

	}
public double evaluate(char op, double num1, double num2) throws 
DivisionByZeroException, UnknownOperatorException
{
	double answer=0; 
	switch(op)
	{
	case'+': //addition
		answer=num1+num2;
		break;
	case'-': 
			//subtraction
	answer=num1-num2;
	break;
	case'*'://multiplication
		answer=num1*num2;
		break;
	case'/': //division
		if(num2<precision&&num2>-precision)
		{
			throw new DivisionByZeroException(); 
		}
		
		else
		{
			answer=num1/num2; 
		}
		break; 
		default: 
			throw new UnknownOperatorException();
	}
	return answer;
	
}
}


