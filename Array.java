import java.util.Scanner;
class Array{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int dias[]=new int[12];
	for (int i=0; i<12; i++){
		System.out.println("Introduce numero");
		dias[i]=sc.nextInt();
	}
	System.out.println( );
	for(int b=0; b<12; b++){
		System.out.println(dias[b]);
	}
	}
}
	