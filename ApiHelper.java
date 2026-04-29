package com.bikeapp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiHelper {

    String base = "http://localhost/bike_api/";

    // GET request
    public String getData(String file) {
        String result = "";

        try {
            URL url = new URL(base + file);

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(url.openStream())
            );

            String line;

            while ((line = br.readLine()) != null) {
                result = result + line + "\n";
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error in GET: " + e);
        }

        return result;
    }

    // POST request
    public String postData(String file, String data) {
        String result = "";

        try {
            URL url = new URL(base + file);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            con.setRequestMethod("POST");
            con.setDoOutput(true);

            OutputStream os = con.getOutputStream();
            os.write(data.getBytes());
            os.flush();
            os.close();

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(con.getInputStream())
            );

            String line;

            while ((line = br.readLine()) != null) {
                result = result + line;
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error in POST: " + e);
        }

        return result;
    }
}