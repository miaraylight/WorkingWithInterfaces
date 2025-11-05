package com.pluralsight;

import java.util.*;

public class Program {
    public static void main(String[] args) {
        List<Person> myFamily = new ArrayList<Person>();
        myFamily.add( new Person("Dana", "Wyatt", 63) );
        myFamily.add( new Person("Zachary", "Westly", 31) );
        myFamily.add( new Person("Elisha", "Aslan", 14) );
        myFamily.add( new Person("Ian", "Auston", 16) );
        myFamily.add( new Person("Zephaniah", "Hughes", 9) );
        myFamily.add( new Person("Ezra", "Aiden", 17) );

        System.out.println("Unsorted list");
        System.out.println(myFamily);

        // this way I have to override compareTo in my Person class
        System.out.println("=====================================================");
        System.out.println("Sorted with custom override age method"); //
        Collections.sort(myFamily); // uses my custom method from Person class
        System.out.println(myFamily);


        System.out.println("=====================================================");
        System.out.println("Sorted using List.sort by first name");
        myFamily.sort(Comparator.comparing(Person::getFirstName));
        System.out.println(myFamily);

        System.out.println("=====================================================");
        System.out.println("Sorted using Collections by last name");
        Collections.sort(myFamily, Comparator.comparing(Person::getLastName));
        System.out.println(myFamily);
    }
}
