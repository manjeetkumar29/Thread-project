# Thread_backend

Backend using Springboot for Thread , a Social Media Platform (Web Application).

## Requirements

For building and running the application you need:

- [JDK 1.8](http://www.oracle.com/technetwork/java/javase/downloads/jdk8-downloads-2133151.html)
- [Maven 4](https://maven.apache.org)

### Steps to run

1. Build the project using `mvn clean install`
2. Run using `mvn spring-boot:run`
3. The web application is accessible via localhost:8080
4. Use username :'admin' and password :"Admin@1234" to login.

### UNAUTHORISED PATHS

- "localhost:8080/register"
- "localhost:8080/getRoles"
- "localhost:8080/authenticate"
- "localhost:8080/contactus/create”
- "localhost:8080/get/user/\*\*”
- "localhost:8080/changepassword”
- "localhost:8080/aboutus/getTeam”

### FOR FILE UPLOAD

Go to`{RelativePath}/Thread_backend/Thread_backend/src/main/java/com/example/thread/Post/service/PostServiceImpl.java` <br>
Add full path of MyImages Folder in public dir of React App to FOLDER_PATH(including Slash at end)<br>

1. "/" -> for Mac and Linux.
2. "\\\\" -> for Windows

# Controllers and APIs

## 1. User Controller

- Create User (All given Four Parameters required )

```
Restrictions:

Email = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$"
                 * ------------------------
                This expression matches email addresses, and checks that they are of the
                proper form.
                It checks to ensure the top level domain is between 2 and 4 characters long,
                but does not check the specific domain against a list (especially since
                there are so many of them now).


Password = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,20}"
                * ------------------------
                * At least 8 chars
                * Contains at least one digit
                * Contains at least one lower alpha char and one upper alpha char
                * Contains at least one char within a set of special chars (@#%$^ etc.)
                * Does not contain space, tab, etc.
```

- Authenticate User (JWT Controller)

```
Post : localhost:8080/authenticate
```

- Update User Info

```
RESTRICTIONS
// ! UserEmail & Username can't be changed.
UserName
UserPassword
UserEmail
UserFullName
(as previous)
dob = "^([0-2][0-9]||3[0-1])/(0[0-9]||1[0-2])/([0-9][0-9])?[0-9][0-9]$" = in dd/mm/yyyy (can be null)
city and gender = "^[a-zA-Z]+(([' ][a-zA-Z ])?[a-zA-Z]*)*$" = Alphabets with space only  (can be null)
profileImage = "([^\\s]+(\\.(?i)(jpe?g|png|gif|bmp))$)" Extensions given only (can be null)



Post : localhost:8080/user/update

Request FORM DATA

user:{ "userName": "demo","userFullName":"Demo SINGH","email": "Demo@gmail.com","userPassword":"Demo@1234","city":"Lucknow","gender":"Male","dob":"07/03/2004"}

file:java.jpg

```

- getUserByDetails for forgot password

```
Get : localhost:8080/get/user
```

- Change Password

```
RESTRICTIONS

UserPassword

Post : localhost:8080/changepassword
```

## 2. POST Controller

- Create Post

```
Post : localhost:8080/posts/

Request FORM DATA

post:{"description":"Demo post description"}
file: post_https://res.cloudinary.com/dv1fwnib8/image/upload/v1766038040/demo.jpg
```

- Get Post Feed

```
// ! Get All Posts except Logged in User
Get : localhost:8080/posts/feed
```

- Get Post By UserName

```
Get : localhost:8080/posts/user/Harshit_lcs21
// posts/user/{userName}
```

- **ONLY THE Owner USER** i.e Logged In User Can get and delete His postById.

```
Get : localhost:8080/posts/demo___QGS43
// posts/{postId}
```

- Delete Post by Id

```
Delete : localhost:8080/posts/demo___QGS43
// posts/{postId}
```

## 3. LIKE CONTROLLER

- Like the Post

```
post : localhost:8080/like/post0
// like/{postId}
```

- UnLike the Post

```
Delete : localhost:8080/unlike/post0
// unlike/{postId}
```

- Likes On A Post by PostId

```
Get : localhost:8080/likes/post/post2
// likes/post/{postId}
```

- User Liked Posts by Auth

```
Get : localhost:8080/likes/user
// likes/user
```

## 4. COMMENT Controller

- Create A Comment At Post

```
Post : localhost:8080/post/post0/comment
// /post/{postId}/comment

```

- Get Comments on Post

```
Get :localhost:8080/post/post2/comment
// /post/{postId}/comment
```

- Get Comment By ID only by owner

```
Get :localhost:8080/comment/56
// /comment/{comment_id}
```

- Delete Comment By ID only by owner

```
Delete :localhost:8080/comment/56
// /comment/{comment_id}
```

## 5. CONNECTIONS Controller

- Follow a User

```
Post : localhost:8080/follow/user/admin
// follow/user/{userName}
```

- Unfollow A User

```
Delete : localhost:8080/unfollow/user/admin
// unfollow/user/{userName}
```

- GET All Connections

```
Get : localhost:8080/connections
```

- GET All NON-Connections

```
Get : localhost:8080/nonconnections
```

## 6. CONTACTUSQUERY Controller

- Create Query

```
Post : localhost:8080/contactus/create
```

**OTHER CONTACT US APIS BY ONLY ADMIN**

- Set As Answered Query by QueryId

```
Post : localhost:8080/contactus/setasanswered/46
//! /setasanswered/{queryId}
```

- Get All Queries

```
Get : localhost:8080/contactus/all
```

- Get Answered Queries

```
Get : localhost:8080/contactus/answered
```

- Get UnAnswered Queries

```
Get : localhost:8080/contactus/unanswered
```
