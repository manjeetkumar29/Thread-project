package com.example.thread.User.service;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.example.thread.Roles.model.Role;
import com.example.thread.Roles.repo.RoleRepo;
import com.example.thread.User.model.User;
import com.example.thread.User.repo.UserRepo;

@Service
public class UserServiceImpl implements UserService {

        @Autowired
        private UserRepo userRepo;

        @Autowired
        private RoleRepo roleRepo;

        @Autowired
        private PasswordEncoder passwordEncoder;

        @Autowired
        private Cloudinary cloudinary;

        public void initRoleAndUser() {
                if (userRepo.findAll().size() == 0) {
                        Role adminRole = new Role();
                        adminRole.setRoleName("Admin");
                        adminRole.setRoleDescription("Admin role");
                        roleRepo.save(adminRole);

                        Role userRole = new Role();
                        userRole.setRoleName("User");
                        userRole.setRoleDescription("Default role for newly created record");
                        roleRepo.save(userRole);

                        // Default admin user
                        User adminUser = new User("admin", "Admin", null, "admin@example.com", "Lucknow", "Male",
                                        "01/01/2000",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037742/logo.jpg",
                                        adminRole);
                        adminUser.setUserPassword(getEncodedPassword("Admin@1234"));

                        // Sample admin users (team members)
                        User adminUser1 = new User("Mohit_dev", "Mohit Raghav", null, "mohit@example.com",
                                        "Lucknow",
                                        "Male", "04/03/2004",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037743/mohit.jpg",
                                        adminRole);
                        adminUser1.setUserPassword(getEncodedPassword("Mohit@1234"));
                        User adminUser2 = new User("Yash_dev", "Yash Aggarwal", null, "yash@example.com",
                                        "Lucknow",
                                        "Male", "01/01/2004",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037745/yash.jpg",
                                        adminRole);
                        adminUser2.setUserPassword(getEncodedPassword("Yash@1234"));
                        User adminUser3 = new User("Umesh_dev", "Umesh Singh Verma", null, "umesh@example.com",
                                        "Lucknow",
                                        "Male", "01/01/2004",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037747/umesh.jpg",
                                        adminRole);
                        adminUser3.setUserPassword(getEncodedPassword("Umesh@1234"));
                        User adminUser4 = new User("Harshit_dev", "Harshit Chordiya", null, "harshit@example.com",
                                        "Lucknow",
                                        "Male", "01/01/2004",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037746/harshit.jpg",
                                        adminRole);
                        adminUser4.setUserPassword(getEncodedPassword("Harshit@1234"));
                        User adminUser5 = new User("Manjeet_dev", "Manjeet Kumar", null, "manjeet@example.com",
                                        "Lucknow",
                                        "Male", "01/01/2004",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037753/manjeet.jpg",
                                        adminRole);
                        adminUser5.setUserPassword(getEncodedPassword("Manjeet@1234"));
                        User adminUser6 = new User("Sunil_dev", "Sunil Tirwal", null, "sunil@example.com",
                                        "Lucknow",
                                        "Male", "01/01/2004",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037759/sunil.jpg",
                                        adminRole);
                        adminUser6.setUserPassword(getEncodedPassword("Sunil@1234"));

                        userRepo.save(adminUser);
                        userRepo.save(adminUser1);
                        userRepo.save(adminUser2);
                        userRepo.save(adminUser3);
                        userRepo.save(adminUser4);
                        userRepo.save(adminUser5);
                        userRepo.save(adminUser6);
                        
                        // Sample regular users for testing
                        User user0 = new User("Manish_Rawat", "Manish Rawat", " ", "manish.rawat@example.com", "Dehradun",
                                        "Male",
                                        "05/02/2003",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037762/user0.jpg",
                                        userRole);
                        user0.setUserPassword(getEncodedPassword("Manish@1234"));
                        User user1 = new User("karthik_bannu", "Karthik Akshaj", " ", "karthik@example.com",
                                        "Dehradun",
                                        "Male",
                                        "10/12/2004",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037764/user1.jpg",
                                        userRole);
                        user1.setUserPassword(getEncodedPassword("Karthik@1234"));
                        User user2 = new User("Slumber_420", "Praveen Kumar", " ", "praveen@example.com", "Lucknow",
                                        "Male",
                                        "10/08/2003",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037765/user2.jpg",
                                        userRole);
                        user2.setUserPassword(getEncodedPassword("Praveen@1234"));
                        User user3 = new User("money_heist", "Professor", " ", "professor@example.com", "Berlin", "Male",
                                        "01/01/1979",
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037766/user3.jpg",
                                        userRole);
                        user3.setUserPassword(getEncodedPassword("Professor@1234"));
                        User user4 = new User("asur_official", "Mukti Giver", " ", "asur@example.com", "Paataallok",
                                        "Male",
                                        null,
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037767/user4.jpg",
                                        userRole);
                        user4.setUserPassword(getEncodedPassword("Asur@1234"));
                        User user5 = new User("marvel_official", "Marvels", " ", "marvels@example.com", null, "Multiple",
                                        null,
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037768/user5.jpg",
                                        userRole);
                        user5.setUserPassword(getEncodedPassword("Marvels@1234"));
                        User user6 = new User("iiitl_official", "IIIT LUCKNOW", " ", "contact@example.com", null, null,
                                        null,
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037770/iiitl.png",
                                        userRole);
                        user6.setUserPassword(getEncodedPassword("Iiitl@1234"));
                        User user7 = new User("axios_iiitl", "Axios Technical Society", " ", "axios@example.com", null,
                                        null,
                                        null,
                                        "https://res.cloudinary.com/dv1fwnib8/image/upload/v1766037771/axios.jpg",
                                        userRole);
                        user7.setUserPassword(getEncodedPassword("Axios@1234"));
                        userRepo.save(user0);
                        userRepo.save(user1);
                        userRepo.save(user2);
                        userRepo.save(user3);
                        userRepo.save(user4);
                        userRepo.save(user5);
                        userRepo.save(user6);
                        userRepo.save(user7);
                }
        }

        @Override
        public List<User> getAllUsers(Authentication authentication) {
                User LoggedInUser = userRepo.findByUserName(authentication.getName());
                List<User> users = userRepo.findAll();
                Iterator<User> itr = users.iterator();
                while (itr.hasNext()) {
                        String name = itr.next().getUserName();

                        if (name.equals(LoggedInUser.getUserName())) {
                                itr.remove();
                        }
                }
                return users;
        }

        @Override
        public User createUser(User user) throws Exception {

                if (user_exists(user))
                        throw new Exception("User already exists!");

                String UserEmail = user.getEmail();
                String Username = user.getUserName();
                String UserFullname = user.getUserFullName();

                String UserPassword = user.getUserPassword();

                Role role = roleRepo.findByRoleName("User");

                user.setRole(role);
                user.setUserName(Username);
                user.setUserFullName(UserFullname);
                user.setEmail(UserEmail);
                user.setUserPassword(getEncodedPassword(UserPassword));
                return userRepo.save(user);

        }

        @Override
        public User updateUser(User user, MultipartFile file) throws Exception {
                String UserEmail = user.getEmail();
                User User1 = userRepo.findByEmail(UserEmail);
                // ! UserEmail & Username can't be changed.
                String UserFullName = user.getUserFullName();
                User1.setUserFullName(UserFullName);
                String UserPassword;
                UserPassword = user.getUserPassword();
                if (!UserPassword.equals("null")) {
                        User1.setUserPassword(getEncodedPassword(UserPassword));
                }

                String DOB = user.getDOB();
                String city = user.getCity();
                String gender = user.getGender();
                String image;
                if (file != null) {
                        image = file.getOriginalFilename();
                } else {
                        image = null;
                }
                if (image != null) {
                        String profileImage = cloudinary.uploader()
                                        .upload(file.getBytes(),
                                                        Map.of("public_id", UUID.randomUUID().toString()))
                                        .get("url")
                                        .toString();
                        User1.setProfileImage(profileImage);

                }

                if (DOB == null)
                        User1.setDOB(null);
                else {
                        User1.setDOB(DOB);
                }
                if (city == null)
                        User1.setCity(null);
                else {
                        User1.setCity(city);
                }
                if (gender == null)
                        User1.setGender(null);
                else {
                        User1.setGender(gender);
                }
                return userRepo.save(User1);
        }

        private Boolean user_exists(User user) {
                if (userRepo.findByUserName(user.getUserName()) != null)
                        return true;
                if (userRepo.findByEmail(user.getEmail()) != null)
                        return true;
                return false;
        }

        public String getEncodedPassword(String password) {
                return passwordEncoder.encode(password);
        }
}
