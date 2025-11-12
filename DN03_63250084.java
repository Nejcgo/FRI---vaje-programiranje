import java.util.Scanner;

public class DN03_63250084 {
	public static void main(String[] args) {
		Scanner sconner = new Scanner(System.in);
		
		long pod0lgaC = sconner.nextLong();
		long povisinitkdegregor = sconner.nextLong();
		int ka = sconner.nextInt();
		
		long kokJeZeZafillenuNaX = 0;
		long kokJeZeZafillenuNaY = 0;
		long cokoladice = 0;
		
		for (int i = ka; i >= 0; i--) {
		    //if (kokJeZeZafillenuNaX == pod0lgaC && kokJeZeZafillenuNaY == povisinitkdegregor) break;
		    long[] infoArray = kokCokoladicRabmo(pod0lgaC,povisinitkdegregor,kokJeZeZafillenuNaX,kokJeZeZafillenuNaY, i, ka);
		    cokoladice += infoArray[0];
		    kokJeZeZafillenuNaX += infoArray[1];
		    kokJeZeZafillenuNaY += infoArray[2];
		}
		
		System.out.println(cokoladice);
	}
	
	public static long[] kokCokoladicRabmo(long w, long h, long fillX, long fillY, int velikost, int maxVelikost) {
	    long cokoladice = 0;
	    long cokoladicePoX = 0;
	    long cokoladicePoY = 0;
	    long cokoladicaSize = (long) Math.pow(2, velikost);
	    if (w-fillX < cokoladicaSize || h-fillY < cokoladicaSize) return new long[3];
	    
	    if (velikost == maxVelikost) {
	        cokoladice += (w/cokoladicaSize)*(h/cokoladicaSize);
	        System.out.printf("Colokadic velikosti %d smo jih dal %d, (%d*%d)%n", cokoladicaSize, cokoladice, w-fillX, h-fillY);
	    
	        return new long[]{cokoladice, w/cokoladicaSize*cokoladicaSize, h/cokoladicaSize*cokoladicaSize};
	    }
	    
	    cokoladicePoX = w-fillX >= cokoladicaSize ? h/cokoladicaSize : 0;
	    System.out.println("po dolgač: " + cokoladicePoX);
	    cokoladicePoY = h-fillY >= cokoladicaSize ? w/cokoladicaSize : 0;
	    System.out.println("po višin: " + cokoladicePoY);
	    cokoladice = cokoladicePoX > 0 && cokoladicePoY > 0 ? cokoladicePoX + cokoladicePoY - 1 : cokoladicePoX + cokoladicePoY;
	    
	    System.out.printf("Colokadic velikosti %d smo jih dal %d, (%d*%d)%n", cokoladicaSize, cokoladice, w-fillX, h-fillY);
	    
	    return new long[]{cokoladice, cokoladicePoX != 0 ? cokoladicaSize : 0 ,
	    cokoladicePoY != 0 ? cokoladicaSize : 0};
	}
}