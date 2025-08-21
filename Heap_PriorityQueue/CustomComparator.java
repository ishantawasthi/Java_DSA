package Heap_PriorityQueue;

import java.util.Arrays;

class Student implements  Comparable<Student>{
     int rno;
     double perc;
     String name;
     Student(int rno,double perc,String name){
         this.rno=rno;
         this.perc=perc;
         this.name=name;
     }

     @Override
     public int compareTo(Student s) {
         return this.rno-s.rno;
       //  return  (int) (this.perc-s.perc);
        // return this.name.charAt(0)-s.name.charAt(0);
     }
 }

public class CustomComparator {
    public static void Print(Student[]  arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i].name+" ");
            System.out.print(arr[i].perc+" ");
            System.out.print(arr[i].rno+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
      Student []s =new Student[4];
        s[0]=new Student(76,89.3,"Ishant");
        s[1]=new Student(77,80.2,"Ram");
        s[2]=new Student(54,81.0,"Vansh");
        s[3]=new Student(61,85.9,"Mohan");
        Print(s);
        Arrays.sort(s);
        Print(s);
    }
}
