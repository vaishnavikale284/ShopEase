package com.core2web.Controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class ClientSignInController {
    public boolean signInWithEmailAndPassword(String email,String password){
        
        //String link=("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=AIzaSyAXAH01TgVs35U4frLVMP4s-EWGVKMy5As");
        String link=("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=AIzaSyD5rNpgGClIOgRGOAcBv0cPbWKSJzpBZIQ");
             try{           
            URL url=new URL(link);
            
            HttpURLConnection conn=(HttpURLConnection)url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-type","application/json");
            conn.setDoOutput(true);

            String payload=String.format("{\"email\":\"%s\",\"password\" :\"%s\",\"returnSecureToken\" : true}",email,password);

            OutputStream os=null;
            os=conn.getOutputStream();
            os.write(payload.getBytes());
            
            int responseCode =conn.getResponseCode();
            if(responseCode==200){
                return true;
            }else{
                
             try(BufferedReader br=new BufferedReader(new InputStreamReader(conn.getErrorStream()))){

            String line;
            while((line=br.readLine())!=null){
                System.out.println(line);
             }
             }
            return false;
            
        }
    } catch(Exception e){
        e.printStackTrace();
        return false;

        }
        
        
    }
}
