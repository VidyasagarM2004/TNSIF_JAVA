
package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class IoException {

    public static void main(String[] args) {

        try {
            BufferedReader br = new BufferedReader(
                new FileReader("C:\\Users\\vidya\\Downloads\\demo.txt")
            );

            String data;

            while ((data = br.readLine()) != null) {
                System.out.println(data);
            }

            br.close();

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
