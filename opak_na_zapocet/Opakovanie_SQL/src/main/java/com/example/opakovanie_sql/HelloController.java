package com.example.opakovanie_sql;
/*DATABAZY V JAVAFX
* 1. vytvorit databazu v phpmyadmin,
*    zapneme XAMPP, v nom MySQL a APACHE,
*    ideme do admin v XAMPP,
*    ideme do nejakeho sql a vytvorime databaze CREATE DATABASE nazovdatabazy
*    ideme do databazy a vytvorime ju cez predpripraveny kod alebo vytvorime sami a
*    nechame si zapnute MySQL
*
* 2. potom si treba vlozit do modulo dependecny ktoru najdeme v maven repository stranke,
*    vyhladat MySQL kde je /j
*    skopirovat do pom.xml v dependencies
*    updatovat pom.xml
*    pridat do modulo java.sql
*
* 3. pripojit sa k databaze cez:
*    cesta cez ktoru sa dostaneme k databaze napr String URL = "jdbc:mysql://localhost/nazovDatabazy"
*    nazov nie databazy ale ake ma databaza ako user napr String USERNAME = "root"
*    heslo ktore ma user napr String PASSWORD = ""
*    napokon sa pripojime k nej cez Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD)
*
* 4. teraz sme pripojeny k databaze a mozeme s nou pracovat
* */
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.sql.*;

public class HelloController {
    private String URL = "jdbc:mysql:://localhost/javafx";
    private String USERNAME = "root";
    private String PASSWORD = "";
    private Connection conn;

    private void initialize(){
        try{
            conn = DriverManager.getConnection(URL,USERNAME,PASSWORD);
            Statement stmt = conn.createStatement();
            String SQL = "SELECT id, name FROM users";
            ResultSet rs = stmt.executeQuery(SQL);

            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                //tuto kde to chceme vlozit
            }
        }
        catch (SQLException e){
            System.out.println("Chyba: "+ e.getMessage());
        }
        /* PRACOVANIE S DATABAZOU
        ked sme pripojeny k databaze tak mozme s nou zacat pracovat, ale ako z nej vytiahneme udaje ?
            1. vytvorime si statement napr Statement stmt = conn.createStatement();
            2. vyvorime si svoj SQL dotaz napr String SQL = "SELECT * FROM ";
            3. dalej potrebujeme dostat vysledok cez ResultSet co je ResultSet rs = stmt.executeQuery(SQL);
            4. teraz treba prejst ale celu databazu lebo sa mi zda ze takto dostaneme len ako keby jeden riadok co znamena:
                while(rs.next()){}
            5. a teraz co z nej chceme dostat napr:
                int id = rs.getInt("nazov stlpca sa mi zda");
                String name = rs.getString("name");
                atd.
           6. potom este pridat tam kde chceme co je napr data.add(new Trieda(int id, String name,...))
           7. na koniec uzavrieme stmt a resultset takto stmt.close(), rs.close()
        */
    }

}
