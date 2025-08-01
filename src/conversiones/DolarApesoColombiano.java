package conversiones;

import com.google.gson.Gson;
import model.Campos;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DolarApesoColombiano {
    public void Inicio(String currencyCode) {
        int valor = 0;
        Scanner lectura = new Scanner(System.in);
        System.out.println();
        System.out.println("Ingrese el valor que deseas convertir");
        try {
            valor = lectura.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Por favor, ingrese un número válido.");
            return;
        }


        Campos datos = Convertir(valor, currencyCode);
        double tasaArs = datos.conversion_rates().get("COP");
        double resultado = valor * tasaArs;
        System.out.println(valor + " " + currencyCode + " equivale a " + resultado + " COP");
        System.out.println();
    }

    public Campos Convertir(int valorAconvertir, String currencyCode) {
        String YOUR_API_KEY = "302c3862bf7f9213349338e4";
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/" + YOUR_API_KEY + "/latest/" + currencyCode);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(direccion).build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Campos.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("No se encontro la moneda");
        }
    }
}
