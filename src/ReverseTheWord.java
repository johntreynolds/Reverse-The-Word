import java.util.Scanner;
public class ReverseTheWord
	{
		static String word;
		static String[] reversedWord;
		
		public static void main(String[] args)
			{
				askForWord();
				changeWordAndAnswer();
			}

		private static void askForWord()
			{
				Scanner userStringInput = new Scanner(System.in);
				System.out.println("Give me a word and I'll reverse it");
				word = userStringInput.nextLine(); 
			}

		private static void changeWordAndAnswer()
			{
				String [] arrayWord = word.split(""); 
				reversedWord =  new String[arrayWord.length];
				for (int i = 0; i < arrayWord.length; i ++)
					{
						reversedWord[i] = arrayWord[ (arrayWord.length - 1) - i ];
						System.out.print(reversedWord[i]);
					}
			}

	}
