package com.example.usermanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UserManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserManagerApplication.class, args);
    }
}

/*

For own reference: 

Because UserManagerApplication is at the parent package:

package com.example.usermanager;

Spring scans below it:

com.example.usermanager.*

So it finds:

@RestController
public class UserController
@Service
public class UserService
@Repository
public class UserRepository

*/