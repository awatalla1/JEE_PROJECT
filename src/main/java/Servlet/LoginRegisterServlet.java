/*
 * This servlet manage the registration,login and logout task...
 */
package Servlet;


import HelperClasses.EntityHelper;
import HelperClasses.Helper;
import entities.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@MultipartConfig
public class LoginRegisterServlet extends HttpServlet{
    HttpSession httpSession;
    
    @Override
    public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException{
        res.setContentType("text/html;charset=UTF-8");
        String formType=req.getParameter("form_type");
        httpSession=req.getSession();
        System.out.println(" formtype : "+formType);
      //  String path=req.getRealPath("files"+File.separator+"images"+File.separator+"UserImg");
        String path="D:\\TODO\\web\\files\\images\\UserImg";
        PrintWriter out=res.getWriter();
        if(formType.equalsIgnoreCase("login")){
            //login managment is here
            String email=req.getParameter("l-email");
            String password=req.getParameter("l-password");
            String encPassword=HelperClasses.PasswordEncodeDecode.getEncodedString(password);
            try{
            List<User> u=EntityHelper.getByQuery("From User where email='"+email+"' and password='"+encPassword+"'");
            System.out.println(encPassword);
            if(u.size()==0 ){
                out.print("-1");
            }else{
                for(User user:u){
                
                    httpSession.setAttribute("loginUser",user);
                    out.print(user.getType());
                }
            }
            }catch(Exception e){
                out.print("1");
            }
        }else if(formType.equalsIgnoreCase("register")){
           //register management is here
           String name=req.getParameter("r-name");
           String email=req.getParameter("r-email");
           String phone=req.getParameter("r-phone");
           String mobile=req.getParameter("r-mobile");
           String pass1=req.getParameter("r-pass1");
           String district=req.getParameter("district");

           String addr=req.getParameter("r-addr");
           Part part=req.getPart("r-pic");
           String encPassword=HelperClasses.PasswordEncodeDecode.getEncodedString(pass1);
           User user;
           if(part.getSize()==0){
           user=new User( name.trim(),email,phone,mobile,encPassword,district.trim(),addr.trim(),"default.png","normal");

           }else{

            Random rand=new Random();
            int number=rand.nextInt();
            String picName="user-"+number+".jpg";
            
            user=new User(name.trim(),email,phone,mobile,encPassword,district.trim(),addr.trim(),picName,"normal");
            
            File file=new File(path);
            if(!file.exists()){
                file.mkdir();
            }
            Helper.saveTheImageToFolder(path+File.separator+picName, part);
           }
           try{
               List<User> uList=new ArrayList<User>();
               uList.add(user);
            EntityHelper.saveNewData(uList);
           }catch(Exception e){
               e.printStackTrace();
               out.print("-1");
           }
            
        } //if(register) End 
        else if(formType.equalsIgnoreCase("logout")){
            //logout code
            httpSession.removeAttribute("loginUser");
            httpSession.setAttribute("logoutAction","done");
            




            //httpSession.setMaxInactiveInterval(150);
        }
    }
 
}
