package refan;


	
		
		public class app {
			
			public static void main(String[] args) {
				
			String [] names = {"Refan", "Aljohara", "Khalid"};
			printable<String> stringList = new printable<> (names);
				stringList.printAll();
				
				Integer [] numbers = {1, 2, 3};
				printable<Integer> intList = new printable<> (numbers);
					stringList.printAll();	
				
			}
	}

