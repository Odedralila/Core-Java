class Minnumber{
static int a=5,b=2,c=7;
	public static void main(String[] args){
		if(a<b && a<c){
			System.out.println("Minimum value A is"+a);
		}
		else if(b<a && b<c){
			System.out.println("Minimum value B is"+b);
		}
		else{
			System.out.println("Minimum value C is"+c);
		}
	}
}