public static void experimentoPila() {
        System.out.println("===== Experimento 1: Pila =====");
        for (int n = 10; n <= 100; n += 10) {
            long inicio = System.nanoTime();
            PilaEnlazada<Integer> pila = new PilaEnlazada<>();
            for (int i = 0; i < n; i++) pila.push(i);
            for (int i = 0; i < n / 2; i++) pila.pop();
            long fin = System.nanoTime();
            System.out.println("PilaEnlazada - n=" + n + " tiempo=" + (fin - inicio) / 1e6 + " ms");

            inicio = System.nanoTime();
            Stack<Integer> stack = new Stack<>();
            for (int i = 0; i < n; i++) stack.push(i);
            for (int i = 0; i < n / 2; i++) stack.pop();
            fin = System.nanoTime();
            System.out.println("Stack Java     - n=" + n + " tiempo=" + (fin - inicio) / 1e6 + " ms");
        }
    }

    
    public static void experimentoCola() {
        System.out.println("===== Experimento 2: Cola =====");
        for (int n = 10; n <= 100; n += 10) {
            long inicio = System.nanoTime();
            ColaEnlazada<Integer> cola = new ColaEnlazada<>();
            for (int i = 0; i < n; i++) cola.add(i);
            for (int i = 0; i < n / 2; i++) cola.poll();
            long fin = System.nanoTime();
            System.out.println("ColaEnlazada - n=" + n + " tiempo=" + (fin - inicio) / 1e6 + " ms");

            inicio = System.nanoTime();
            Queue<Integer> queue = new LinkedList<>();
            for (int i = 0; i < n; i++) queue.add(i);
            for (int i = 0; i < n / 2; i++) queue.poll();
            fin = System.nanoTime();
            System.out.println("Queue Java   - n=" + n + " tiempo=" + (fin - inicio) / 1e6 + " ms");
        }
    }

    
    public static void experimentoSimulacion() {
        System.out.println("===== Experimento 3: Simulación =====");

        
        int[] limites = {5, 10, 15, 50};
        for (int limite : limites) {
            limiteRecursion = limite;
            probFallo = 0.10;
            random = new Random(semilla);

            generarAlertas(numAlertas);
            long inicio = System.nanoTime();
            int exitos = 0;
            int total = numAlertas;

            while (!colaDeAlertas.isEmpty()) {
                Alerta actual = colaDeAlertas.poll();
                pilaDeLlamadas.push(actual);
                boolean exito = actual.procesarLlamada(pilaDeLlamadas, limiteRecursion);
                if (exito) exitos++;
                pilaDeLlamadas.vaciar();
            }
            long fin = System.nanoTime();
            System.out.println("Límite=" + limite + " Tasa éxito=" + (100.0 * exitos / total) +
                               "% Tiempo=" + (fin - inicio) / 1e6 + " ms");
        }

        
        double[] probs = {0.01, 0.05, 0.10, 0.30};
        limiteRecursion = 20;
        for (double p : probs) {
            probFallo = p;
            random = new Random(semilla);

            generarAlertas(numAlertas);
            long inicio = System.nanoTime();
            int exitos = 0, fallos = 0;
            int profundidadTotalFallos = 0;

            while (!colaDeAlertas.isEmpty()) {
                Alerta actual = colaDeAlertas.poll();
                pilaDeLlamadas.push(actual);
                boolean exito = actual.procesarLlamada(pilaDeLlamadas, limiteRecursion);
                if (exito) {
                    exitos++;
                } else {
                    fallos++;
                    profundidadTotalFallos += pilaDeLlamadas.size();
                }
                pilaDeLlamadas.vaciar();
            }
            long fin = System.nanoTime();
            double profundidadPromedio = fallos > 0 ? (1.0 * profundidadTotalFallos / fallos) : 0;
            System.out.println("ProbFallo=" + p + " Éxitos=" + exitos + "/" + numAlertas +
                               " Fallos=" + fallos +
                               " ProfundidadProm=" + profundidadPromedio +
                               " Tiempo=" + (fin - inicio) / 1e6 + " ms");
        }
    }

    
    public static void main(String[] args) {
        experimentoPila();
        System.out.println();
        experimentoCola();
        System.out.println();
        experimentoSimulacion();
    }
