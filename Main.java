package org.example;

import org.json.JSONObject;
import org.apache.commons.math3.analysis.polynomials.PolynomialFunctionLagrangeForm;

import java.io.InputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        InputStream inputStream =
                Main.class.getClassLoader().getResourceAsStream("input.json");

        if (inputStream == null) {
            throw new RuntimeException("input.json not found");
        }

        String content = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        JSONObject jsonObject = new JSONObject(content);

        int k = jsonObject.getJSONObject("keys").getInt("k");

        List<Double> xList = new ArrayList<>();
        List<Double> yList = new ArrayList<>();

        for (String key : jsonObject.keySet()) {

            if (!key.equals("keys")) {

                int x = Integer.parseInt(key);

                JSONObject share = jsonObject.getJSONObject(key);
                int base = Integer.parseInt(share.getString("base"));
                String value = share.getString("value");

                BigInteger yBig = new BigInteger(value, base);

                xList.add((double) x);
                yList.add(yBig.doubleValue());
            }
        }

        double[] x = new double[k];
        double[] y = new double[k];

        for (int i = 0; i < k; i++) {
            x[i] = xList.get(i);
            y[i] = yList.get(i);
        }

        PolynomialFunctionLagrangeForm polynomial =
                new PolynomialFunctionLagrangeForm(x, y);

        double constant = polynomial.value(0);

        System.out.println("Constant C = " + (long) constant);
    }
}