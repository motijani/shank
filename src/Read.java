import java.util.List;
import java.util.Scanner;

public class Read extends BuiltInFunctionNode {
	public Read()
	{
		super("read");
		this.isVariadic = true;
	}
	@Override
	public void Execute(List<InterpreterDataType> collection) throws Exception {
		Scanner read = new Scanner(System.in);
		for(var i = 0; i < collection.size(); i++)
		{
			System.out.println("Enter next value to read");
			String input = read.nextLine();
			if(input.contains("."))
			{
				try
				{
					((FloatDataType) collection.get(i)).FromString(input);
				}
				catch(Exception e)
				{
					throw new Exception("Invalid input");
				}
			}
			else
				try {
					((IntDataType) collection.get(i)).FromString(input);
				}
				catch(Exception e) {
					throw new Exception("Invalid Input");
				}
				
		}
		for(var i: collection)
		{
			System.out.println(i + " ");
		}
		read.close();
			
		
	}

}
