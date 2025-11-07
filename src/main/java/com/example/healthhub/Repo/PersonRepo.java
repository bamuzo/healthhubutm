package com.example.healthhub.Repo;
import java.util.ArrayList;
import java.util.List;

import com.example.healthhub.model.Person;

public class PersonRepo {
    public static final List<Person> personList = new ArrayList<>();

    public static void add (Person p){
        personList.add(p);
    }
    public static List<Person> getAll(){
        return personList;
    }
    public static Person findByIndex(int index){
        return (index >=0 && index < personList.size()) ? personList.get(index) : null;
    }

    public static boolean deleteByIndex(int index){
        if(index >=0 && index < personList.size()){
            personList.remove(index);
            return true;
        }
        return false;
    }
}
