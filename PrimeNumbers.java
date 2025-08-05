
public class PrimeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Prime Numbers between 1-100 are:");
	
		for (int num = 2; num <= 100; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
            }
		}
	}
		public static boolean isPrime(int n) {
	        if (n < 2) {
	            return false; // Numbers less than 2 are not prime
	        }

	        for (int i = 2; i < n; i++) { // Checking divisibility
	            if (n % i == 0) {
	                return false; // Not a prime number
	            }
	        }
	        return true; // Prime number
	    }
	}
	

