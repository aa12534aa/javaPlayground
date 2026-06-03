package fluentAPI;

import fluentAPI.interfaces.Title;
import fluentAPI.model.Person;
import fluentAPI.model.PersonBuilder;

import java.util.ArrayList;
import java.util.List;

public class MainFluentApi {

    public static void main(String[] args) {

        //Package-private constructor is not accessible here, we must use the builder:
        //Person p = new Person("a", Title.PROF);

        // Todo
        PersonBuilder personBuilder = new PersonBuilder();

        Person person1 = personBuilder.withName("john").withTitle(Title.DR).build();
        Person person2 = personBuilder.withName("Garry").withTitle(Title.STUDENT).build();
        Person person3 = personBuilder.withName("Jax").withTitle(Title.MGR).build();

        person1.addFriend(person2).addFriend(person3);
        person1.sayHelloToFriends();

        person1.processFriends(friends -> {
            friends.clear();
            return friends;
        });
        person1.sayHelloToFriends();

        person1.addFriend(person2).addFriend(person3);
        person1.sayHelloToFriends();

        person1.processFriendsInPlace(friends -> friends.clear());
        person1.sayHelloToFriends();


        person1.addFriend(person2).addFriend(person3);
        person1.sayHelloToFriends();

        person1.chooseBestFriend(friends -> friends.get(0));
    }
}