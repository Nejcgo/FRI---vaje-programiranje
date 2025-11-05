import java.util.Scanner;

public class DN02_63250084 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int keyboardType = scanner.nextInt();
		int keyboardLen = scanner.nextInt();

		int inputLen = scanner.nextInt();
		int[] keys = new int[inputLen];
		for (int i = 0; i < inputLen; i++) {
			keys[i] = scanner.nextInt();
		}
		// pa smo initializal yippeee!! :3 :3

		switch (keyboardType) {
			case 1:
				straight(populatedArray(keyboardLen), keys);
				break;
			case 2:
				gay(populatedArray(keyboardLen * keyboardLen), keys);
				break;
			case 3:
				bisexual(populatedArray(keyboardLen * (keyboardLen - 1) + 1), keys);
				break;
			case 4:
				transgender(populatedArray(keyboardLen * keyboardLen), keys);
				break;
		}
	}
		
	public static void straight(int[] keyboard, int[] keys) {
		int pathLen = 0;
		for (int i = 1; i < keys.length; i++) {
			pathLen += Math.abs(keys[i] - keys[i-1]);
		}

		System.out.println(pathLen);
	}

	public static void gay(int[] keyboard, int[] keys) {
		int pathLen = 0;
		int keyboardLen = (int) Math.sqrt(keyboard.length);
		for (int i = 1; i < keys.length; i++) {
			int[] num1Coords = {keys[i-1]%keyboardLen, keys[i-1]/keyboardLen};
			int[] num2Coords = {keys[i]%keyboardLen, keys[i]/keyboardLen};

			pathLen += Math.abs(num1Coords[0] - num2Coords[0]);
			pathLen += Math.abs(num1Coords[1] - num2Coords[1]);
		}

		System.out.println(pathLen);
	}

	public static void bisexual(int[] keyboard, int[] keys) {
		int pathLen = 0;
		for (int i = 1; i < keys.length; i++) {
			int layer1 = getPyramidLayer(keys[i-1]);
			int layer2 = getPyramidLayer(keys[i]);
			int num = keys[i-1];
			int layerDif = layer2-layer1;

			pathLen += Math.abs(layerDif);
			num += layer2*layer2 - layer1*layer1 + layerDif;
			pathLen += Math.abs(num - keys[i]);

			/*
			 * ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠛⠛⠛⠋⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠙⠛⠛⠛⠿⠻⠿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⠀⠀⠀⠀⠀⡀⠠⠤⠒⢂⣉⣉⣉⣑⣒⣒⠒⠒⠒⠒⠒⠒⠒⠀⠀⠐⠒⠚⠻⠿⠿⣿⣿⣿⣿⣿⣿⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣿⣿⠏⠀⠀⠀⠀⡠⠔⠉⣀⠔⠒⠉⣀⣀⠀⠀⠀⣀⡀⠈⠉⠑⠒⠒⠒⠒⠒⠈⠉⠉⠉⠁⠂⠀⠈⠙⢿⣿⣿⣿⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠔⠁⠠⠖⠡⠔⠊⠀⠀⠀⠀⠀⠀⠀⠐⡄⠀⠀⠀⠀⠀⠀⡄⠀⠀⠀⠀⠉⠲⢄⠀⠀⠀⠈⣿⣿⣿⣿⣿
			   ⣿⣿⣿⣿⣿⣿⠋⠀⠀⠀⠀⠀⠀⠀⠊⠀⢀⣀⣤⣤⣤⣤⣀⠀⠀⠀⢸⠀⠀⠀⠀⠀⠜⠀⠀⠀⠀⣀⡀⠀⠈⠃⠀⠀⠀⠸⣿⣿⣿⣿
			   ⣿⣿⣿⣿⡿⠥⠐⠂⠀⠀⠀⠀⡄⠀⠰⢺⣿⣿⣿⣿⣿⣟⠀⠈⠐⢤⠀⠀⠀⠀⠀⠀⢀⣠⣶⣾⣯⠀⠀⠉⠂⠀⠠⠤⢄⣀⠙⢿⣿⣿
			   ⣿⡿⠋⠡⠐⠈⣉⠭⠤⠤⢄⡀⠈⠀⠈⠁⠉⠁⡠⠀⠀⠀⠉⠐⠠⠔⠀⠀⠀⠀⠀⠲⣿⠿⠛⠛⠓⠒⠂⠀⠀⠀⠀⠀⠀⠠⡉⢢⠙⣿
			   ⣿⠀⢀⠁⠀⠊⠀⠀⠀⠀⠀⠈⠁⠒⠂⠀⠒⠊⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠀⠀⠀⠀⠀⢀⣀⡠⠔⠒⠒⠂⠀⠈⠀⡇⣿
			   ⣿⠀⢸⠀⠀⠀⢀⣀⡠⠋⠓⠤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠄⠀⠀⠀⠀⠀⠀⠈⠢⠤⡀⠀⠀⠀⠀⠀⠀⢠⠀⠀⠀⡠⠀⡇⣿
			   ⣿⡀⠘⠀⠀⠀⠀⠀⠘⡄⠀⠀⠀⠈⠑⡦⢄⣀⠀⠀⠐⠒⠁⢸⠀⠀⠠⠒⠄⠀⠀⠀⠀⠀⢀⠇⠀⣀⡀⠀⠀⢀⢾⡆⠀⠈⡀⠎⣸⣿
			   ⣿⣿⣄⡈⠢⠀⠀⠀⠀⠘⣶⣄⡀⠀⠀⡇⠀⠀⠈⠉⠒⠢⡤⣀⡀⠀⠀⠀⠀⠀⠐⠦⠤⠒⠁⠀⠀⠀⠀⣀⢴⠁⠀⢷⠀⠀⠀⢰⣿⣿
			   ⣿⣿⣿⣿⣇⠂⠀⠀⠀⠀⠈⢂⠀⠈⠹⡧⣀⠀⠀⠀⠀⠀⡇⠀⠀⠉⠉⠉⢱⠒⠒⠒⠒⢖⠒⠒⠂⠙⠏⠀⠘⡀⠀⢸⠀⠀⠀⣿⣿⣿
			   ⣿⣿⣿⣿⣿⣧⠀⠀⠀⠀⠀⠀⠑⠄⠰⠀⠀⠁⠐⠲⣤⣴⣄⡀⠀⠀⠀⠀⢸⠀⠀⠀⠀⢸⠀⠀⠀⠀⢠⠀⣠⣷⣶⣿⠀⠀⢰⣿⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣧⠀⠀⠀⠀⠀⠀⠀⠁⢀⠀⠀⠀⠀⠀⡙⠋⠙⠓⠲⢤⣤⣷⣤⣤⣤⣤⣾⣦⣤⣤⣶⣿⣿⣿⣿⡟⢹⠀⠀⢸⣿⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣿⣧⡀⠀⠀⠀⠀⠀⠀⠀⠑⠀⢄⠀⡰⠁⠀⠀⠀⠀⠀⠈⠉⠁⠈⠉⠻⠋⠉⠛⢛⠉⠉⢹⠁⢀⢇⠎⠀⠀⢸⣿⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣦⣀⠈⠢⢄⡉⠂⠄⡀⠀⠈⠒⠢⠄⠀⢀⣀⣀⣰⠀⠀⠀⠀⠀⠀⠀⠀⡀⠀⢀⣎⠀⠼⠊⠀⠀⠀⠘⣿⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣄⡀⠉⠢⢄⡈⠑⠢⢄⡀⠀⠀⠀⠀⠀⠀⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠁⠀⠀⢀⠀⠀⠀⠀⠀⢻⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣦⣀⡈⠑⠢⢄⡀⠈⠑⠒⠤⠄⣀⣀⠀⠉⠉⠉⠉⠀⠀⠀⣀⡀⠤⠂⠁⠀⢀⠆⠀⠀⢸⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣦⣄⡀⠁⠉⠒⠂⠤⠤⣀⣀⣉⡉⠉⠉⠉⠉⢀⣀⣀⡠⠤⠒⠈⠀⠀⠀⠀⣸⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣶⣤⣄⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⣿⣿⣿
			   ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣶⣶⣶⣶⣤⣤⣤⣤⣀⣀⣤⣤⣤⣶⣾⣿⣿⣿⣿⣿ 
			   I am efficiency
			 */
		}

		System.out.println(pathLen);
	}

	public static void transgender(int[] keyboard, int[] keys) {
		int pathLen = 0;
		for (int i = 1; i < keys.length; i++) {
			int[] num1Coords = getSpiralNumCoords(keys[i-1]);
			int[] num2Coords = getSpiralNumCoords(keys[i]);

			pathLen += Math.abs(num1Coords[0] - num2Coords[0]);
			pathLen += Math.abs(num1Coords[1] - num2Coords[1]);
		}

		System.out.println(pathLen);
	}

	public static int[] populatedArray(int num) {
		int[] array = new int[num];
		for (int i = 0; i < num; i++) {
			array[i] = i;
		}
		return array;
	}

	public static int getPyramidLayer(int num) {
		int layer = 0;

		while ((layer+1)*(layer+1) <= num) {
			layer++;
		}

		return layer;
	}

	public static int getSpiralRing(int num) {
		int ring = 0;
		int i = 1;

		while (i*i <= num) {
			ring++;
			i += 2;
		}

		return ring;
	}

	public static int[] getSpiralNumCoords(int num) {
		if (num == 0) return new int[] {0,0};

		int ring = getSpiralRing(num);
		int side = 0;

		while (num > ((2*ring-1)*(2*ring-1) + 2*ring*(side+1))) { // so clean
			side++;
		}

		int x = 0;
		int y = 0;

		switch (side) {
			case 0:
				y = ring;
				x = -ring - (2*ring-1)*(2*ring-1) + num;
				break;
			case 1:
				y = ring + (2*ring-1)*(2*ring-1) + 2*ring - num;
				x = ring;
				break;
			case 2:
				y = -ring;
				x = ring + (2*ring-1)*(2*ring-1) + 4*ring - num;
				break;
			case 3:
				y = -ring - (2*ring-1)*(2*ring-1) - 6*ring + num;
				x = -ring;
				break;
		}

		//System.out.printf("%d is on (%d, %d), on ring %d, side %d%n", num, x, y, ring, side);

		return new int[] {x, y};
	}
}