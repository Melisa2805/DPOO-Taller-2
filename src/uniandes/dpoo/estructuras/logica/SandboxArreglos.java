package uniandes.dpoo.estructuras.logica;

import java.util.HashMap;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre arreglos de enteros y de cadenas.
 *
 * Todos los métodos deben operar sobre los atributos arregloEnteros y arregloCadenas.
 * 
 * No pueden agregarse nuevos atributos.
 * 
 * Implemente los métodos usando operaciones sobre arreglos (ie., no haga cosas como construir listas para evitar la manipulación de arreglos).
 */
public class SandboxArreglos
{
    /**
     * Un arreglo de enteros para realizar varias de las siguientes operaciones.
     * 
     * Ninguna posición del arreglo puede estar vacía en ningún momento.
     */
    private int[] arregloEnteros;

    /**
     * Un arreglo de cadenas para realizar varias de las siguientes operaciones
     * 
     * Ninguna posición del arreglo puede estar vacía en ningún momento.
     */
    private String[] arregloCadenas;

    /**
     * Crea una nueva instancia de la clase con los dos arreglos inicializados pero vacíos (tamaño 0)
     */
    public SandboxArreglos( )
    {
        arregloEnteros = new int[]{};
        arregloCadenas = new String[]{};
    }

    /**
     * Retorna una copia del arreglo de enteros, es decir un nuevo arreglo del mismo tamaño que contiene copias de los valores del arreglo original
     * @return Una copia del arreglo de enteros
     */
    public int[] getCopiaEnteros( )
    {
    	int n = this.arregloEnteros.length;
    	int[] arregloEnterosCopia = new int[n];
    	for (int i = 0; i < n; i++)
    	{
    		arregloEnterosCopia[i] = this.arregloEnteros[i];
    	}
        return arregloEnterosCopia;
    }
 

	/**
	 * 
     * Retorna una copia del arreglo de cadenas, es decir un nuevo arreglo del mismo tamaño que contiene copias de los valores del arreglo original
     * @return Una copia del arreglo de cadenas
     */
    public String[] getCopiaCadenas( )
    {
    	int n = this.arregloCadenas.length;
    	String[] arregloCadenasCopia = new String[n];
    	for (int i = 0; i < n; i++)
    	{
    		arregloCadenasCopia[i] = this.arregloCadenas[i];
    	}
        return arregloCadenasCopia ;
    }

    /**
     * Retorna la cantidad de valores en el arreglo de enteros
     * @return
     */
    public int getCantidadEnteros( )
    {
        return this.arregloEnteros.length;
    }

    /**
     * Retorna la cantidad de valores en el arreglo de cadenas
     * @return
     */
    public int getCantidadCadenas( )
    {
        return this.arregloCadenas.length;
    }
    /**
     * Agrega un nuevo valor al final del arreglo. Es decir que este método siempre debería aumentar en 1 la capacidad del arreglo.
     * 
     * @param entero El valor que se va a agregar.
     */
    
    public void agregarEntero( int entero )
    {
    		int n = this.arregloEnteros.length;
    		int[] arregloEnterosCopia = new int[n+1];
    		for (int i = 0; i < n; i++)
    		{
    			arregloEnterosCopia[i] = this.arregloEnteros[i];
    		}
    		arregloEnterosCopia[n] = entero;
    		this.arregloEnteros = arregloEnterosCopia;
    }

    /**
     * Agrega un nuevo valor al final del arreglo. Es decir que este método siempre debería aumentar en 1 la capacidad del arreglo.
     * 
     * @param cadena La cadena que se va a agregar.
     */
    public void agregarCadena(String cadena)
    {
    		int n = this.arregloCadenas.length;
    		String[] arregloCadenasCopia = new String[n+1];
    		for (int i = 0; i < n; i++)
    		{
    			arregloCadenasCopia[i] = this.arregloCadenas[i];
    		}
    		arregloCadenasCopia[n] = cadena;
    		this.arregloCadenas = arregloCadenasCopia;
    		}

    /**
     * Elimina todas las apariciones de un determinado valor dentro del arreglo de enteros
     * @param valor El valor que se va eliminar
     */
    public void eliminarEntero( int valor )
    {
		int n = this.arregloEnteros.length;
		int contador = 0;
		for (int i = 0; i < n; i++)
		{
			if (this.arregloEnteros[i] != valor)
			{
				contador++;
			}
		}
		int[] arregloEnterosCopia = new int[contador];
		int indice = 0;
		for (int i = 0; i < n; i++)
		{
			if (this.arregloEnteros[i] != valor)
			{
				arregloEnterosCopia[indice] = this.arregloEnteros[i];
				indice++;
			}
		}
		this.arregloEnteros = arregloEnterosCopia;
	}

    /**
     * Elimina todas las apariciones de un determinado valor dentro del arreglo de cadenas
     * @param cadena La cadena que se va eliminar
     */
    public void eliminarCadena( String cadena )
    {
		int n = this.arregloCadenas.length;
		int contador = 0;
		for (int i = 0; i < n; i++)
		{
			if (this.arregloCadenas[i] != cadena)
			{
				contador++;
			}
		}
		String[] arregloCadenasCopia = new String[contador];
		int indice = 0;
		for (int i = 0; i < n; i++)
		{
			if (this.arregloCadenas[i] != cadena)
			{
				arregloCadenasCopia[indice] = this.arregloCadenas[i];
				indice++;
			}
		}
		this.arregloCadenas = arregloCadenasCopia;

    }

    /**
     * Inserta un nuevo entero en el arreglo de enteros.
     * 
     * @param entero El nuevo valor que debe agregarse
     * @param posicion La posición donde debe quedar el nuevo valor en el arreglo aumentado. Si la posición es menor a 0, se inserta el valor en la primera posición. Si la
     *        posición es mayor que el tamaño del arreglo, se inserta el valor en la última posición.
     */
    public void insertarEntero( int entero, int posicion )
    {
		int n = this.arregloEnteros.length;
		if (posicion > n)
		{
			posicion = n;
		}
		else if (posicion < 0)
		{
			posicion = 0;
		}
		
		int[] arregloEnterosCopia = new int[n+1];
		for (int i = 0; i < n; i++)
		{
			if (i < posicion)
			{
				arregloEnterosCopia[i] =  this.arregloEnteros[i];
			}
			else
			{
				arregloEnterosCopia[i+1] = this.arregloEnteros[i];
			}
		}
		arregloEnterosCopia[posicion] = entero;
		this.arregloEnteros = arregloEnterosCopia;
	}

    /**
     * Elimina un valor del arreglo de enteros dada su posición.
     * @param posicion La posición donde está el elemento que debe ser eliminado. Si el parámetro posicion no corresponde a ninguna posición del arreglo de enteros, el método
     *        no debe hacer nada.
     */
    public void eliminarEnteroPorPosicion( int posicion )
    {
		int n = this.arregloEnteros.length;
		if (0 <= posicion  && posicion < n)
		{
			int[] arregloEnterosCopia = new int[n-1];
			for (int i = 0; i < n; i++)
			{
				if (i < posicion)
				{
					arregloEnterosCopia[i] = this.arregloEnteros[i];
				}
				else if (i > posicion)
				{
					arregloEnterosCopia[i-1] = this.arregloEnteros[i];
				}
			}
			this.arregloEnteros = arregloEnterosCopia;
		}
    }

    /**
     * Reinicia el arreglo de enteros con los valores contenidos en el arreglo del parámetro 'valores' truncados.
     * 
     * Es decir que si el valor fuera 3.67, en el nuevo arreglo de enteros debería quedar el entero 3.
     * @param valores Un arreglo de valores decimales.
     */
    public void reiniciarArregloEnteros( double[] valores )
    {
		int n = valores.length;
		this.arregloEnteros = new int[n];
		for (int i = 0; i < n; i++)
		{
			this.arregloEnteros[i] = (int) valores[i];
		}
    }
    /**
     * Reinicia el arreglo de cadenas con las representaciones como Strings de los objetos contenidos en el arreglo del parámetro 'objetos'.
     * 
     * Use el método toString para convertir los objetos a cadenas.
     * @param valores Un arreglo de objetos
     */
    public void reiniciarArregloCadenas( Object[] objetos )
    {
		int n = objetos.length;
		this.arregloCadenas = new String[n];
		for (int i = 0; i < n; i++)
		{
			this.arregloCadenas[i] = objetos[i].toString();
		}

    }

    /**
     * Modifica el arreglo de enteros para que todos los valores sean positivos.
     * 
     * Es decir que si en una posición había un valor negativo, después de ejecutar el método debe quedar el mismo valor muliplicado por -1.
     */
    public void volverPositivos( )
    {
		int n = this.arregloEnteros.length;
		for (int i = 0 ; i < n; i++)
		{
			this.arregloEnteros[i] = Math.abs(this.arregloEnteros[i]);
		}
    }

    /**
     * Modifica el arreglo de enteros para que todos los valores queden organizados de menor a mayor.
     */
    public void organizarEnteros( )
    {
		int n = this.arregloEnteros.length;
		for (int i = 0; i < n; i++)
		{
			int minimo = this.arregloEnteros[i];
			int posMin = i;
			for (int j = i+1; j < n; j++)
			{
				if (this.arregloEnteros[j] < minimo)
				{
					minimo = this.arregloEnteros[j];
					posMin = j;
				}
			}
			this.arregloEnteros[posMin] = this.arregloEnteros[i];
			this.arregloEnteros[i] = minimo;
		}
    }


    /**
     * Modifica el arreglo de cadenas para que todos los valores queden organizados lexicográficamente.
     */
    public void organizarCadenas( )
    {
		int n = this.arregloCadenas.length;
		for (int i = 0; i < n; i++)
		{
			String minimo = this.arregloCadenas[i];
			int posMin = i;
			for (int j = i +1 ; j < n; j++)
			{
				if (this.arregloCadenas[j].compareTo(this.arregloCadenas[posMin]) < 0 )
				{
    				minimo = this.arregloCadenas[j];
    				posMin = j;
				}

			}
			this.arregloCadenas[posMin] = this.arregloCadenas[i];
			this.arregloCadenas[i] = minimo;    	
		}
    }

    /**
     * Cuenta cuántas veces aparece el valor recibido por parámetro en el arreglo de enteros
     * @param valor El valor buscado
     * @return La cantidad de veces que aparece el valor
     */
    public int contarApariciones( int valor )
    {
		int n = this.arregloEnteros.length;
		int contador = 0;
		for (int i = 0; i < n ; i++)
		{
			if (this.arregloEnteros[i] == valor)
			{
				contador++;
			}
		}
        return contador;
    }

    /**
     * Cuenta cuántas veces aparece la cadena recibida por parámetro en el arreglo de cadenas.
     * 
     * La búsqueda no debe diferenciar entre mayúsculas y minúsculas.
     * @param cadena La cadena buscada
     * @return La cantidad de veces que aparece la cadena
     */
    public int contarApariciones( String cadena )
    {
		int n = this.arregloCadenas.length;
		int contador = 0;
		for (int i = 0 ; i < n; i++)
		{
			if (this.arregloCadenas[i].equalsIgnoreCase(cadena)) 
			{
				contador++;    			
			}
		}
        return  contador;
    }

    /**
     * Busca en qué posiciones del arreglo de enteros se encuentra el valor que se recibe en el parámetro
     * @param valor El valor que se debe buscar
     * @return Un arreglo con los números de las posiciones del arreglo de enteros en las que se encuentra el valor buscado. Si el valor no se encuentra, el arreglo retornado
     *         es de tamaño 0.
     */
    public int[] buscarEntero( int valor )
    {
		int n = this.arregloEnteros.length;
		int contador = contarApariciones(valor);
		int[] posValor = new int[contador];
		int indice = 0;
		for (int i = 0; i < n; i++)
		{
			if (this.arregloEnteros[i] == valor)
			{
				posValor[indice] = i;
				indice++;
			}
		}
        return posValor;
    }

    /**
     * Calcula cuál es el rango de los enteros (el valor mínimo y el máximo).
     * @return Un arreglo con dos posiciones: en la primera posición, debe estar el valor mínimo en el arreglo de enteros; en la segunda posición, debe estar el valor máximo
     *         en el arreglo de enteros. Si el arreglo está vacío, debe retornar un arreglo vacío.
     */
    public int[] calcularRangoEnteros( )
    {
		int n = this.arregloEnteros.length;
		int[] maxMin = new int[0];
		if (n != 0) 
		{
			maxMin = new int[2];
			organizarEnteros();
			maxMin[0] = this.arregloEnteros[0];
			maxMin[1]= this.arregloEnteros[n-1];
		}
		return maxMin;
    }

    /**
     * Calcula un histograma de los valores del arreglo de enteros y lo devuelve como un mapa donde las llaves son los valores del arreglo y los valores son la cantidad de
     * veces que aparece cada uno en el arreglo de enteros.
     * @return Un mapa con el histograma de valores.
     */
    public HashMap<Integer, Integer> calcularHistograma( )
    {
    	HashMap<Integer, Integer> histograma = new HashMap<Integer, Integer>();
    	int n = this.arregloEnteros.length;
    	for (int i = 0; i < n; i++)
    	{
    		int v = this.arregloEnteros[i];
    		Integer c = histograma.get(v);
    		if (c == null)
    		{
    			histograma.put(v, 1);
    		}
    		else 
    		{
    			histograma.put(v, c + 1);
			}
    	}
        return histograma;
    }

    /**
     * Cuenta cuántos valores dentro del arreglo de enteros están repetidos.
     * @return La cantidad de enteos diferentes que aparecen más de una vez
     */
    public int contarEnterosRepetidos( )
    {
    	HashMap<Integer, Integer> histograma = calcularHistograma();
    	int contador = 0;
    	for (Integer value : histograma.values())
    	{
    		if (value > 1)
    		{
    			contador++;
    		}
    	}
    	return contador;
    }

    /**
     * Compara el arreglo de enteros con otro arreglo de enteros y verifica si son iguales, es decir que contienen los mismos elementos exactamente en el mismo orden.
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si los arreglos son idénticos y false de lo contrario
     */
    public boolean compararArregloEnteros( int[] otroArreglo )
    {
		int n1 = this.arregloEnteros.length;
		int n2 = otroArreglo.length;
		if (n1 != n2)
		{
			return n1 == n2;
		}
		else 
		{
			for (int i = 0; i < n1; i++ )
    		{
    			if (this.arregloEnteros[i] != otroArreglo[i] )
    			{
    				return false;
    			}
    		}
			return true;
	
		}

    }

    /**
     * Compara el arreglo de enteros con otro arreglo de enteros y verifica que tengan los mismos elementos, aunque podría ser en otro orden.
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si los elementos en los dos arreglos son los mismos
     */
    public boolean mismosEnteros( int[] otroArreglo )
    {		
		HashMap<Integer, Integer> histogramaArregloEnteros = calcularHistograma();
		int[] arregloEnterosCopia = getCopiaEnteros();
		this.arregloEnteros = otroArreglo;
		HashMap<Integer, Integer> histogramaOtroArreglo = calcularHistograma();
		this.arregloEnteros = arregloEnterosCopia;
        return histogramaArregloEnteros.equals(histogramaOtroArreglo);
    }

    /**
     * Cambia los elementos del arreglo de enteros por una nueva serie de valores generada de forma aleatoria.
     * 
     * Para generar los valores se debe partir de una distribución uniforme usando Math.random().
     * 
     * Los números en el arreglo deben quedar entre el valor mínimo y el máximo.
     * @param cantidad La cantidad de elementos que debe haber en el arreglo
     * @param minimo El valor mínimo para los números generados
     * @param maximo El valor máximo para los números generados
     */
    public void generarEnteros( int cantidad, int minimo, int maximo )
    {
    	this.arregloEnteros = new int[cantidad];
    	for (int i = 0; i < cantidad; i++) 
    	{
            this.arregloEnteros[i] = (int) (Math.random() * (maximo - minimo + 1)) + minimo;
        }
    }
}
