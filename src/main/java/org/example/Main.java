package org.example;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int bSTHeights = 0;
        for(int i=0; i<10; i++){
            BST bst = new BST();
            for(int j=0; j<100; j++){
                int number = random.nextInt(10000);
                bst.insert(number);
            }
            bSTHeights += bst.getHeight();
        }
        int bSTHeightavg = bSTHeights/10;
        System.out.println("BST average height w/100 entries: " + bSTHeightavg);
        bSTHeights = 0;
        for(int i=0; i<10; i++){
            BST bst = new BST();
            for(int j=0; j<1000; j++){
                int number = random.nextInt(10000);
                bst.insert(number);
            }
            bSTHeights += bst.getHeight();
        }
        bSTHeightavg = bSTHeights/10;
        System.out.println("BST average height w/1000 entries: " + bSTHeightavg);
        bSTHeights = 0;
        for(int i=0; i<10; i++){
            BST bst = new BST();
            for(int j=0; j<10000; j++){
                int number = random.nextInt(10000);
                bst.insert(number);
            }
            bSTHeights += bst.getHeight();
        }
        bSTHeightavg = bSTHeights/10;
        System.out.println("BST average height w/10000 entries: " + bSTHeightavg);
    }
}