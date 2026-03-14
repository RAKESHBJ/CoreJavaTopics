package ConditionalStatements;

/* IfElseIf - Checks multiple conditions in sequence.
 */

public class IfElseIf {

	public static void main(String[] args) {

		int score=85;
		if(score>=90)
		{
			System.out.println("Grade: A");
		}else if(score>=75) {
			System.out.println("Grade B");
		}else if(score>=60) {
			System.err.println("Grade C");
		}
		else {
			System.out.println("Grade D");
		}
	}
}
