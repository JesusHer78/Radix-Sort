import java.io.*;
import java.util.*;

public class RadixSort {

    private static final String BASE_PATH = "C:\\archivos\\";

    public static void main(String[] args) {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try {
            System.out.println("Archivo de entrada:");
            String input = br.readLine();

            System.out.println("Archivo de salida:");
            String output = br.readLine();

            String inputPath = BASE_PATH + input;
            String outputPath = BASE_PATH + output;

            int[] datos = leer(inputPath);

            radix(datos);

            guardar(outputPath, datos);

            System.out.println("Archivo generado: " + outputPath);

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public static int[] leer(String ruta) throws IOException {
        List<Integer> list = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(ruta));

        String linea;
        while ((linea = br.readLine()) != null) {
            for (String p : linea.trim().split("\\s+")) {
                list.add(Integer.parseInt(p));
            }
        }
        br.close();
        return list.stream().mapToInt(i -> i).toArray();
    }

    public static void radix(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();

        for (int exp = 1; max / exp > 0; exp *= 10)
            counting(arr, exp);
    }

    public static void counting(int[] arr, int exp) {
        int[] out = new int[arr.length];
        int[] count = new int[10];

        for (int x : arr) count[(x / exp) % 10]++;

        for (int i = 1; i < 10; i++) count[i] += count[i - 1];

        for (int i = arr.length - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            out[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        System.arraycopy(out, 0, arr, 0, arr.length);
    }

    public static void guardar(String ruta, int[] arr) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(ruta));
        for (int n : arr) bw.write(n + "\n");
        bw.close();
    }
}
