

	public static void main(String[] args) {
		
		Scanner a = new Scanner(System.in);
		System.out.print("정수 입력");
		int n = a.nextInt();

		
		int val = 0;
		
		for(int i =1; i<=n; i++) {
			val += i;
			
		}
		System.out.printf("1부터 %f까지의 합은 : %f%n" ,n,val);
		

	}


    public static void main(String[] args) {
    	
        Scanner a = new Scanner(System.in);
        System.out.print("정수 입력: ");
        int n = a.nextInt();
        
        int val = 0;
        
        for (int i = 1; i <= n; i++) {
            val += i;
        }
        
        System.out.printf("1부터 %d까지의 합은: %d%n", n, val);
        
    }
}