import java.util.Arrays;

public class VerificadorEstabilidad {

    // TODO 4: Ordenar copia de "original" por nota ascendente usando Insertion Sort ESTABLE.
    // Usa condicion estricta (datos[j].getNota() > clave.getNota()) para conservar orden en empates.
    public RegistroNota[] ordenarPorNotaEstable(RegistroNota[] original) {
        RegistroNota[] copia = Arrays.copyOf(original, original.length);

        for (int i = 1; i < copia.length; i++) {
            RegistroNota clave = copia[i];
            int j = i - 1;

            while (j >= 0 && copia[j].getNota() > clave.getNota()) {
                copia[j + 1] = copia[j];
                j--;
            }
            copia[j + 1] = clave;
        }

        return copia;
    }
}
