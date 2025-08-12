
public class stringsTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        // The string to be analyzed
		        String str = "Java Programming is Fun!";
		        
		        // Counter to store the number of vowels
		        int vowelCount = 0;

		        // Convert the string to lowercase to simplify vowel checking
		        String lowerCaseStr = str.toLowerCase();

		        // Loop through each character of the string
		        for (int i = 0; i < lowerCaseStr.length(); i++) {
		            // Get the character at the current index
		            char ch = lowerCaseStr.charAt(i);

		            // Check if the character is a vowel
		            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
		                // If it is a vowel, increment the counter
		                vowelCount++;
		            }
		        }

		        // Print the original string and the total vowel count
		        System.out.println("Original String: " + str);
		        System.out.println("Number of vowels: " + vowelCount);
		    }
		
	}


