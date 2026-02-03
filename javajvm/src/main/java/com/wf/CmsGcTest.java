package com.wf;



public class CmsGcTest {

    private static int size = 1024*256;

    private static int sizeBig = 1024*4096;

    /**
     *
     * -Xms20m -Xmx20m -Xmn10m -XX:SurvivorRatio=8 -verbose:gc -XX:+PrintGCDetails -XX:+PrintGCTimeStamps -XX:+UseConcMarkSweepGC
     *
     * -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/usr/local/app/oom
     * -XX:+HeapDumpOnOutOfMemoryError  -XX:HeapDumpPath=D\
     *
     */
    public static void main(String[] args) {

        for (int i = 0; i < 300; i++) {
            byte[] allo= new byte[size];
        }


        System.out.println("step 1.....");
        byte[] allo1= new byte[sizeBig];
        System.out.println("step 2.....");
        byte[] allo2= new byte[sizeBig];
        System.out.println("step 3.....");
        byte[] allo4= new byte[sizeBig];
        System.out.println("step 4.....");
        byte[] allo3= new byte[sizeBig];
        System.out.println("step 5.....");



        /*byte[] allo1= new byte[sizeBig];
        byte[] allo2= new byte[sizeBig];
        byte[] allo3= new byte[sizeBig];
        byte[] allo4= new byte[sizeBig];*/

    }
}
