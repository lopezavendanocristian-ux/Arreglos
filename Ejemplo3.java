import java.util.Scanner;
class Ejemplo3{
	public static void main(String args[]){
	int array[]=new int [5];
	Scanner sc=new Scanner(System.in);
	for(int i=0; i<5; i++){
		System.out.println("Introduce numero");
		array[i]=sc.nextInt();
	}
	for(int k=0; k<5; k++){
	System.out.println(array[k]);
	}
	}	
}