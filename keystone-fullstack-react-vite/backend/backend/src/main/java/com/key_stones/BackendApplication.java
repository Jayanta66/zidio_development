package com.key_stones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

	
	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}
	
	
/**
 * update react-vite all app dependencies :
 *  npx npm-check-updates -u
 *  npm install

 * 


 * 
 * 
 * *
 * For Register :
 * 
 * {
    "id":1,
    "first_name":"jay",
    "last_name":"halder",
    "password":"1234567890",
    "phone":"8910425824",
    "role":"ADMIN",
    "user_email":"jay@gmail.com"
}



{
    "first_name":"jay",
    "last_name":"halder",
    "password":"1234567890",
    "phone":"8910425824",
    "role":"ADMIN",
    "user_email":"jayhalder18@gmail.com"
}




{
    "first_name":"jay",
    "last_name":"halder",
    "password":"1234567890",
    "phone":"8910425824",
    "role":"ADMIN",
    "user_email":"jani@gmail.com"
}


For Login :

{
    "user_email":"jani@gmail.com",
    "password":"1234567890"

}





{
    "token": "eyJhbGciOiJIUzI1NiJ9.eyJyb2xlIjoiQURNSU4iLCJzdWIiOiJqYXloYWxkZXIxOEBnbWFpbC5jb20iLCJpYXQiOjE3OTA5MjY1MDIsImV4cCI6MTc5MDk2OTcwMn0.6D8524vfoxJD2PVbyjucZi4LAGpaCIfZL51AfbPbgXs",
    "message": "User register successfully"
}



{
    "rest_token": "3fefcda2-7928-42fc-aa25-65a426c4e59a",
    "password":"1472583690"
}



Change Password :

{

    "currentpassword":"1234567890",
    "user_email":"jay@gmail.com",
    "new_password":"jay12345678",
    "confirm_password":"jay12345678"
}







{

    "eventType":"jay",
    "message":"welcome",
    "recepientEmail":"jayhalder18@gmail.com",
    "subject":"firstmail"

}




{

    "event_type":"jay",
    "message":"welcome",
    "recepient_email":["jayhalder18@gmail.com"],
    "sentAt":"",
    "subject":"firstmail"

}



{
  "event_type": "jay",
  "message": "Jayanta halder",
  "recepient_email": "jayhalder18@gmail.com",
  "subject": "Welcome now",
  "sentAt": "{{$isoTimestamp}}"
}


create new Customer :

{
  "active": true,
  "address": "barrackpore",
  "contact_person": "jani",
  "phone": "1864567064",
  "user_email": "lpv@gmail.com"
}


update Customer :

{
  "active": true,
  "address": "bar",
  "contact_person": "ji",
  "phone": "1834567064",
  "user_email": "opv@gmail.com"
}


	
	
	Notification send :
		

<h1 style="color: blue; font-size: 36px; text-align: center; font-family: verdana;">
happy Durga puja
</h1>


  <img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRU1-3n3GvZFh88__Zz8IPf_CYQVHfLf8tF9ErvoFj1lg&s=10" style="  display: flex;
  justify-content: center;
  align-items: center;  
  height: 100vh;">
  
  
  Docker for Eclipse:
FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY target/app.jar /app/app.jar

EXPOSE 6969

ENTRYPOINT ["java", "-jar", "app.jar"]



######{@link #clone()}

FROM openjdk:21

WORKDIR /app

COPY dist/scm2.0-0.0.1-SNAPSHOT.jar /app/scm2.0-0.0.1-SNAPSHOT.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "scm2.0-0.0.1-SNAPSHOT.jar"]


#########

		
	kill porcess :
	taskkill /F /IM java.exe
	
	
	Kill port :
	netstat -ano | findstr :6969
taskkill /PID 12456 /F

	
	
	Technician :
	
	{
  "name": "jannn",
  "email": "jayhalder18@gmail.com",
  "phone": "8910425824",
  "specialization": "java",
  "empCode": "abc",
  "avialableStatus": "AVIALABLE",
  "active": true,
  "createdAt": "2026-10-28T07:32:36.635Z",
  "city": "Kolkata",
  "state": "West Bengal",
  "zipCode": "743122"
}
	
	
	 */
	


	
	//smrutipriya888@gmail.com

	//mvn clean install -Dskiptest;
	//mvn clean compile;
}
