import java.util.Scanner;
import java.util.Random;

public class juegoDados {
	public static boolean numeros(char num) {
		if (num >= 0 || num <= 9)
			return true;
		else
			return false;
	}

	public static boolean letras(char letra) {
		if (letra >= 'A' || letra >= 'a' || letra <= 'z' || letra <= 'Z')
			return true;
		else
			return false;
	}

	public static String[] seleccion(String letra) {
		String[] participantes = { "X123", "Z3423", "J111_Ma", "X322", "J222_IV", "J123_Ca", "J341_Ja", "Zdsfa", "Xdfa",
				"zeree", "X111_Lu", "X222_Mi", "X256_PP", "X299_An", "Juan999", "LuisaCC2", "XX1234", "Z23", "X_3234",
				"Z876_Mi", "Z100_TN", "Z987_He", "Z299_Rw", "JJJ22" };
		String[] jugadores = new String[4];
		int cont = 0;
		char inicio = letra.charAt(0);

		for (int i = 0; i < participantes.length; i++)
			if (participantes[i].charAt(0) == inicio && participantes[i].length() == 7)
				if (numeros(participantes[i].charAt(1)) && numeros(participantes[i].charAt(2))
						&& numeros(participantes[i].charAt(3)))
					if (participantes[i].charAt(4) == '_')
						if (letras(participantes[i].charAt(5)) && letras(participantes[i].charAt(6))) {
							jugadores[cont] = participantes[i];
							cont++;
						}
		return jugadores;
	}

	public static void jugadores(String[] jugadores) {
		for (int i = 0; i < jugadores.length; i++)
			System.out.println("El jugador " + (i + 1) + " es: " + jugadores[i]);
	}

	public static int[][] lanzamientos() {
		Random ram = new Random();
		int[][] dados = new int[4][10];

		for (int j = 0; j < dados.length; j++)
			for (int i = 0; i < dados[j].length; i++)
				dados[j][i] = ram.nextInt(6) + 1;

		return dados;
	}

	public static void partidas(int[][] dados) {
		System.out.println("********************************Lanzamientos********************************");
		for (int j = 0; j < dados.length; j++) {
			for (int i = 0; i < dados[j].length; i++) {
				System.out.print(dados[j][i] + "\t");
			}
			System.out.println("\n");
		}
		System.out.println("****************************************************************************");
	}

	public static boolean sumaCons(int[][] dados, int jugador) {
		int a = dados[jugador][0];
		int b = dados[jugador][1];
		int c = dados[jugador][2];
		int d = dados[jugador][3];
		int e = dados[jugador][4];
		int f = 0;

		for (int i = 2; i < dados[jugador].length; i++) {
			f = dados[jugador][i];
			if (a + b == c && d + e == f)
				return true;
			else {
				a = b;
				b = c;
				c = d;
				d = e;
				e = f;
			}

		}
		return false;
	}

	public static boolean sumaImp(int[][] dados, int jugador) {
		int suma = dados[jugador][1];
		for (int i = 3; i < dados[jugador].length; i += 2)
			suma += dados[jugador][i];

		if (suma % 2 == 0)
			return true;
		else
			return false;
	}

	public static void reparto(int[] gana, double totalApostado, double[] apuestas) {
		int ganadores = 0;
		for (int i = 0; i < gana.length; i++)
			if (gana[i] == 1)
				ganadores++;
		if (ganadores == 0)
			System.out.println("Gana la banca");
		else {
			totalApostado = totalApostado / ganadores;
			System.out.println("El nº de ganadores equivale a: " + ganadores);
			for (int i = 0; i < gana.length; i++)
				if (gana[i] == 1) {
					apuestas[i] += totalApostado;
					System.out.println("El jugador " + (i + 1) + " gana: " + totalApostado);
				}
		}

	}

	public static void resultados(double[] apuestas, String[] jugadores) {
		for (int i = 0; i < jugadores.length; i++)
			System.out.println(jugadores[i] + ": " + apuestas[i]);
	}

	public static void main (String [] args){
		Scanner sc= new Scanner(System.in);
		int [] ganadores = new int [4];
		int apuesta=0, gana=0;;
		int [][] dados= new int [4][10];
		double totalApostado=0;
		double [] apuestas = new double[4];
		String inicio, opcion;

		for(int i=0; i<apuestas.length; i++)
			apuestas[i]=500;

		do{
                	System.out.println("Elija una letra que sea 'J' o 'X' o 'Z'");
			inicio=sc.nextLine();

		}while(inicio.charAt(0)!='J'&& inicio.charAt(0)!='X'&& inicio.charAt(0)!='Z');

		jugadores(seleccion(inicio));
		do{
			totalApostado=0;
			dados=lanzamientos();
			do{
				apuesta=0;
				try{
					for(int i=0; i<apuestas.length; i++){
						System.out.println("Jugador "+(i+1)+" ¿cuánto desea apostar? Debe ser entre 1€ y 100€");
						apuesta=sc.nextInt();
						if(apuesta>100 || apuesta<0)
								throw new IllegalArgumentException("La cantidad apostada debe ser mayor que 1 y menor que 100");
						System.out.println("El jugador "+(i+1)+" apuesta: "+ apuesta);
						apuestas[i]-=apuesta;
						totalApostado+=apuesta;
					}
				}
				catch (IllegalArgumentException e){
					System.out.println("Error: "+ e.getMessage());
				}

			}while(apuesta>101 || apuesta<0);
			System.out.println("El total apostado son: "+ totalApostado);
                	partidas(dados);

			System.out.println("A)Dos números suman el siguiente");
                        System.out.println("B)Tirada impar suma par");
                      	System.out.println("C)Salir");
			System.out.println("Elija una opción");
			sc.nextLine();
			opcion=sc.nextLine();
			opcion=opcion.toLowerCase();

			switch (opcion.charAt(0)){
				case 'a':
					for(int i=0; i<ganadores.length; i++){
						if(sumaCons(dados, i)){
							ganadores[i]=1;
							gana++;
						}
						else{
							ganadores[i]=0;
							System.out.println("no hay suma de numeros conseutivos que resulten el siguiente del jugador: "+ (i+1));
						}
					}
					reparto(ganadores, totalApostado, apuestas);
				break;
				case 'b':
                                       for(int i=0; i<ganadores.length; i++){
                                                if(sumaImp(dados, i)){
                                                        ganadores[i]=1;
							gana++;
						}
                                                else{
                                                        ganadores[i]=0;
                                                        System.out.println("no hay suma tiradas impares que resunten en par  del jugador: "+ (i+1));
						}
					}
					reparto(ganadores, totalApostado, apuestas);
				break;
				case 'c':
					resultados(apuestas, seleccion(inicio));
				break;
			}
		}while(opcion.charAt(0)!='c');
	}
}
