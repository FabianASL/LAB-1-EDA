import java.util.Random;

public class AnalizadorDeNotas {

    double[][] notas;
    String[] evaluaciones;
    int[] rut;
    int cantEstudiantes;
    int cantEvaluaciones;
    
    public AnalizadorDeNotas(int estudiantes,int evaluaciones){
        cantEstudiantes = estudiantes;
        cantEvaluaciones = evaluaciones;
        this.evaluaciones = new String[evaluaciones];
        notas = new double[estudiantes][evaluaciones];
        rut = new int [estudiantes];
        for( int i = 0; i < evaluaciones;i++){
            this.evaluaciones[i] = "Evaluacion : "+ (i+1);
        }

        Random random = new Random();
        for(int i = 0; i < estudiantes; i++){
            rut[i] = 10000000 + i;
            for(int e = 0; e < evaluaciones; e++){
                notas[i][e]= 1.0 + random.nextDouble()*6.0;
            }
        }
    }

    public AnalizadorDeNotas(int estudiantes,int evaluaciones,String[] nombresEvaluaciones){
        this(estudiantes, evaluaciones);
        this.evaluaciones = nombresEvaluaciones;
    }

    public double calcularPromedioEstudiante(int numEstudiante){
        double suma = 0;
        for( int e=0; e< cantEvaluaciones;e++ ){
            suma += notas[numEstudiante][e];
        }
        return suma / cantEvaluaciones;
    }

    public double calcularPromedioEvaluacion(int index) {
        double suma = 0;
        for( int i=0; i<cantEstudiantes ;i++ ){
            suma += notas[i][index];
        }
        return suma / cantEstudiantes;

    }

    public double calcularVarianzaEvaluacion(int index) {
        double promedio = calcularPromedioEvaluacion(index);
        double suma = 0;
        for(int i = 0; i < cantEstudiantes; i++) {
            double diferencia = notas[i][index] - promedio;
            suma += diferencia*diferencia;

        }
        return suma / cantEstudiantes;
    }
    public double[] calcularPromediosEstudiantes() {
        double[] promedios = new double[cantEstudiantes];
        for (int i = 0; i < cantEstudiantes; i++) {
            promedios[i] = calcularPromedioEstudiante(i);
        }
        return promedios;

    }

    public double[] calcularVarianzaEstudiantes() {
        double[] varianza = new double[cantEstudiantes];
        for (int i = 0; i < cantEstudiantes; i++) {
            double promedio = calcularPromedioEstudiante(i);
            double suma = 0;
            for (int j = 0; j < cantEvaluaciones; j++) {
                double diferencia = notas[i][j] - promedio;
                suma += diferencia*diferencia;
            }
            varianza[i] = suma / cantEvaluaciones;
        }
        return varianza;
    }

    public double[] calcularPromediosEvaluaciones(String[] evaluaciones) {
        double[] promedio = new double[cantEstudiantes];
        int[] indice = new int[evaluaciones.length];
        for (int i = 0; i < evaluaciones.length; i++) {
            for (int j = 0; j < evaluaciones.length; j++) {
                if (this.evaluaciones[j].equals(evaluaciones[i])) {
                    indice[i] = j;
                }
            }
        }
        for (int i = 0; i < cantEstudiantes; i++) {
            double suma = 0;
            for (int index : indice) {
                suma += notas[i][index];
            }
            promedio[i] = suma / indice.length;
        }
        return promedio;

    }

    public String encontrarMaximo(int index) {
        double max = -1;
        int Index = -1;
        for (int i = 0; i < cantEstudiantes; i++) {
            if (notas[i][index] > max) {
                max = notas[i][index];
                Index = i;
            }
        }
        double maxTRU = (int)(max * 100) / 100.0;
        return "RUT " + rut[Index] + " obtuvo " + maxTRU;
    }
    
    public static long medirTiempoEjecucion(Runnable tarea) {
        long startTime = System.nanoTime();
        tarea.run();
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    public static void main(String[] args) {
        
        AnalizadorDeNotas analizador = new AnalizadorDeNotas(200,20);
        
        long tiempoNotas = medirTiempoEjecucion(() -> {
        System.out.println("Notas de los estudiantes:");
        for (int i = 0; i < analizador.cantEstudiantes; i++) {
            System.out.print("RUT " + analizador.rut[i] + ": ");
            for (int j = 0; j < analizador.cantEvaluaciones; j++) {
                double notaTRU = ((int)(analizador.notas[i][j] * 100)) / 100.0;
                System.out.print(notaTRU + " ");
            }
            System.out.println();
        }
    });
    System.out.println("Tiempo impresion notas estudiantes: " + tiempoNotas / 1_000_000.0 + " ms\n");
        
        long tiempoPromediosEst = medirTiempoEjecucion(() -> {
        double[] promediosEstu = analizador.calcularPromediosEstudiantes();
        System.out.println("Promedio de cada estudiante");
        for (int i = 0; i < promediosEstu.length; i++) {
            double promedioTRU = (int)(promediosEstu[i]*100) / 100.0;
            System.out.println("RUT " + analizador.rut[i] + " - Promedio : " + promedioTRU);
        }
    });
        System.out.println("Tiempo calculo promedios estudiantes: " + tiempoPromediosEst / 1_000_000.0 + " ms\n");

        long tiempoPromediosEval = medirTiempoEjecucion(() -> {
        System.out.println("Promedio de cada evaluacion");
        for (int j = 0; j < analizador.cantEvaluaciones; j++) {
            double promedio = analizador.calcularPromedioEvaluacion(j);
            double promedioTRU = (int)(promedio * 100) / 100.0;
            System.out.println(analizador.evaluaciones[j] + " - " + promedioTRU);
        }
    });
        System.out.println("Tiempo calculo promedios evaluaciones: " + tiempoPromediosEval / 1_000_000.0 + " ms\n");

    
        long tiempoMaximos = medirTiempoEjecucion(() -> {
        System.out.println("Mejor estudiante por evaluacion");
        for (int j = 0; j < analizador.cantEvaluaciones; j++) {
        System.out.println(analizador.evaluaciones[j] +  " - " + analizador.encontrarMaximo(j));
        }
    });
        System.out.println("Tiempo busqueda maximos: " + tiempoMaximos / 1_000_000.0 + " ms\n");

    
        long tiempoSubset = medirTiempoEjecucion(() -> {
        System.out.println("Promedio Evaluacion 1 y 2");
        String[] subsetd = { "Evaluacion : 1", "Evaluacion : 2" };
        double[] promediosSubsetd = analizador.calcularPromediosEvaluaciones(subsetd);
        for (int i = 0; i < promediosSubsetd.length; i++) {
            double promedioTRU = (int)(promediosSubsetd[i] * 100) / 100.0;
            System.out.println("RUT " + analizador.rut[i] + " - Promedio entre evaluaciones 1 y 2 : " + promedioTRU);
        }
    });
        System.out.println("Tiempo calculo entre evaluaciones: " + tiempoSubset / 1_000_000.0 + " ms\n");

    
        long tiempoVarEval = medirTiempoEjecucion(() -> {
        System.out.println("Varianza de cada evaluacion");
        for (int j = 0; j < analizador.cantEvaluaciones; j++) {
            double varianza = analizador.calcularVarianzaEvaluacion(j);
            double varianzaTRU = (int)(varianza * 100) / 100.0; 
            System.out.println("Varianza " + analizador.evaluaciones[j] + " - " + varianzaTRU);
        }
    });
        System.out.println("Tiempo calculo varianzas evaluaciones: " + tiempoVarEval / 1_000_000.0 + " ms\n");

        long tiempoVarEst = medirTiempoEjecucion(() -> {
        System.out.println("Varianza de cada estudiante");
        double[] varianzaEstu = analizador.calcularVarianzaEstudiantes();
        for (int i = 0; i < varianzaEstu.length; i++) {
        double varianzaTRU = (int)(varianzaEstu[i] * 100) / 100.0; 
        System.out.println("RUT " + analizador.rut[i] + " - Varianza: " + varianzaTRU);
    }
    });
        System.out.println("Tiempo calculo varianzas estudiantes: " + tiempoVarEst / 1_000_000.0 + " ms\n");
    }
}