//WAP to compute the sum of the first 100 prime numbers.
/*
 * Output :
 * Print first 100 Prime Number
2 3 5 7 11 13 17 19 23 29 
31 37 41 43 47 53 59 61 67 71 
73 79 83 89 97 101 103 107 109 113 
127 131 137 139 149 151 157 163 167 173 
179 181 191 193 197 199 211 223 227 229 
233 239 241 251 257 263 269 271 277 281 
283 293 307 311 313 317 331 337 347 349 
353 359 367 373 379 383 389 397 401 409 
419 421 431 433 439 443 449 457 461 463 
467 479 487 491 499 503 509 521 523 541 
547 
Sum of first 100 Prime Number is : 24680

 */
package Module_6;

public class Pr11_Sum_100_Prime_NO {

	public boolean isPrime(int num)
	{
		int count=0;
		boolean prime_no=false;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				count++;
				if(count>2)
					prime_no=false;
			}
				
		}
		if(count==2)
			prime_no=true;
		return prime_no;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Print first 100 Prime Number");
		int i=1,sum=0,prime_no=0;
		Pr11_Sum_100_Prime_NO p=new  Pr11_Sum_100_Prime_NO();
		
		
		while(prime_no<=100)
		{
			if(p.isPrime(i))
			{
				System.out.print(i+" ");
				sum+=i;
				prime_no++;
				if(prime_no%10==0)
					System.out.println();
			}
			
			i++;
		}
		System.out.println();
		System.out.println("Sum of first 100 Prime Number is : "+sum);
	}

}
