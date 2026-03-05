package com.java.lambda.StreamAPI;

import java.util.ArrayList;
import java.util.List;

public class StreamMapMethod {

    public static void main(String[] args) {

        List<User> users = new ArrayList<>();

        users.add(new User(1, "pranay123", "pass@123", "pranay@gmail.com"));
        users.add(new User(2, "rahul45", "rahul@456", "rahul@gmail.com"));
        users.add(new User(3, "neha_k", "neha@789", "neha@gmail.com"));
        users.add(new User(4, "amit_dev", "amit@321", "amit@gmail.com"));
        users.add(new User(5, "sneha99", "sneha!987", "sneha@gmail.com"));

        // Here, In this program we want to store User to UserDTO
        // Using Typical Method

        List<UserDTO>userDTOS= new ArrayList<UserDTO>();

        for(User user : users){
            userDTOS.add(new UserDTO(user.getId(),user.getUsername(),user.getEmail()));
        };
        userDTOS.forEach(System.out::println);


        // Using Map method and streamAPI : map is used to transform data from one to another :
        // here also we are transforming user to userDTO.

        System.out.println("Using Map and StreamAPI");

        users.stream().map(user -> new UserDTO(user.getId(),user.getUsername(),user.getEmail()))
                .forEach(System.out::println);


    }
}
