import java.util.Random;


class Nodo<T> {

    private T valor;
    private Nodo<T> siguiente;

    public Nodo(T valor){
        this.valor = valor;
        this.siguiente = null;
    }

    public T getValor(){
        return valor;
    }

    public void setValor(T valor){
        this.valor = valor;
    }

    public Nodo<T> getSiguiente(){
        return siguiente;
    }

    public void setSiguiente(Nodo<T> siguiente){
        this.siguiente = siguiente;
    }
}


class PilaEnlazada<T>{
    private Nodo<T> tope;
    private int tamaño;

    public PilaEnlazada() //constructor
    {
        this.tope = null;
        this.tamaño = 0;
    }

    public void push(T valor){
        Nodo<T> topepila = new Nodo<>(valor);
        topepila.setSiguiente(tope);
        tope = topepila;
        tamaño++;
    }

    public T pop(){
        if (isEmpty()){
            throw new RuntimeException("pila vacia");

        } 
        T valorf = tope.getValor();
        tope = tope.getSiguiente();
        tamaño--;
        return valorf;
    }

    public T peek(){
        if (isEmpty()){
        throw new RuntimeException("Pila vacía");
        
        } 
        return tope.getValor();
    }

    public boolean isEmpty(){
        return tope == null;
    }

    public int size(){
        return tamaño;
    }

    public void vaciar(){
        tope = null;
        tamaño = 0;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder("[");
        Nodo<T> actual = tope;
        while (actual != null) {
            sb.append(actual.getValor());
            if (actual.getSiguiente() != null) sb.append(", ");
            actual = actual.getSiguiente();
        }
        sb.append("]");
        return sb.toString();
    }
}


class ColaEnlazada<T> {

    private Nodo<T> inicio;
    private Nodo<T> fin;

    public ColaEnlazada(){
        this.inicio = null;
        this.fin = null;
    }

    public boolean add(T valor){

        Nodo<T> nuevo = new Nodo<>(valor);

        if (isEmpty()){
            inicio = fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
        return true;
    }

    public T poll(){
        if (isEmpty()){
          throw new RuntimeException("Cola vacía");  
        } 
        T val = inicio.getValor();
        inicio = inicio.getSiguiente();
        if (inicio == null){

         fin = null;
        }
        return val;
    }

    public T peek() {
        if (isEmpty()){
             throw new RuntimeException("Cola vacía");
        }
        return inicio.getValor();
    }

    public boolean isEmpty() {
        return inicio == null;
    }
}


class Alerta {
    private String nombre;
    private double probFallo;
    private static Random random;

    public Alerta(String nombre, double probFallo, Random r) {
        this.nombre = nombre;
        this.probFallo = probFallo;
        random = r;
    }

    public boolean procesarLlamada(PilaEnlazada<Alerta> pila, int limite) {
        
        if (pila.size() >= limite) {
            return true;
        }

        double rnd = random.nextDouble();
        if (rnd < probFallo) {
            return false;
        }

        String idNueva = "Alerta-Secundaria-Nivel-" + pila.size();
        Alerta secundaria = new Alerta(idNueva, this.probFallo, random);
        pila.push(secundaria);
        return secundaria.procesarLlamada(pila, limite);
    }

    @Override
    public String toString() {
        return nombre;
    }
}


public class Main {
    static long semilla = 42L;
    static double probFallo = 0.15;
    static int numAlertas = 10;
    static int limiteRecursion = 15;

    static ColaEnlazada<Alerta> colaDeAlertas = new ColaEnlazada<>();
    static PilaEnlazada<Alerta> pilaDeLlamadas = new PilaEnlazada<>();
    static Random random = new Random(semilla);

    public static void generarAlertas(int n) {
        for (int i = 0; i < n; i++) {
            Alerta a = new Alerta("Alerta-Inicial-" + i, probFallo, random);
            colaDeAlertas.add(a);
        }
    }

    public static void iniciarSimulacion() {
        while (!colaDeAlertas.isEmpty()) {
            Alerta actual = colaDeAlertas.poll();
            System.out.println(">>> Iniciando cascada para " + actual);

            pilaDeLlamadas.push(actual);
            boolean exito = actual.procesarLlamada(pilaDeLlamadas, limiteRecursion);

            if (exito) {
                System.out.println("ÉXITO: La cascada se completó.");
            } else {
                System.out.println("FALLO: La cascada se interrumpió.");
                System.out.println("Stack Trace: " + pilaDeLlamadas.toString());
            }

            pilaDeLlamadas.vaciar();
            System.out.println("----------------------------------------");
        }
    }

    public static void main(String[] args) {
        generarAlertas(numAlertas);
        iniciarSimulacion();
    }
}
