/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.model;

/**
 *
 * @author pertu
 */
public class PersonalizedGreetingGenerator {
    private String name;
    private char gender;

    public PersonalizedGreetingGenerator(String name, char gender) {
        this.name = name;
        this.gender = gender;
    }
    
    public String generateGreeting(){
        String title;
        String greeting;
        title = determineTitle();
        greeting = "Hi " + title + " " +  name + ". Welcome to the world of web development.";
        return greeting;
    }
    private String determineTitle(){
        String title = "Mr";
        if (gender == 'f' || gender == 'F') {
            title = "Ms";
            
        }
        return title;
    }
}
