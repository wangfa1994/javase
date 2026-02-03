package com.wf;

public class SerialGcTest {


    private static int size = 1024 * 256;

    private static int sizeBig = 1024*4096;

    /**
     * -Xms20m -Xmx20m -Xmn10m -XX:SurvivorRatio=8 -XX:+PrintGCDetails -XX:+PrintGCTimeStamps -XX:+UseSerialGC
     */
    public static void main(String[] args) {

       /* for (int i = 0; i < 33; i++) {
            byte[] allo = new byte[size];
        }*/

        byte[] allo1= new byte[sizeBig];
        byte[] allo2= new byte[sizeBig];
        byte[] allo3= new byte[sizeBig];
        byte[] allo4= new byte[sizeBig];


    }
}
