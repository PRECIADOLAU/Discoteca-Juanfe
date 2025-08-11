package org.example;

import javax.management.MBeanServerDelegate;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner LeerTeclado = new Scanner(System.in);
        String verde = "\u001B[32m";
        System.out.println(verde + "*** Discotek Perro Negro***");
        System.out.println("BIENVENIDO👽");
        System.out.println("Gracias por visitarnos!! Iniciaremos con la reserva, estas listo?🤪");

        System.out.println("Digita tu documento de indentidad: ");
        String documento = LeerTeclado.nextLine();

        Integer año;
        Integer mes;
        Integer dia;


        System.out.println("Digita el año de nacimiento");

         año=LeerTeclado.nextInt();

        System.out.println("Digita tu mes de nacimiento");
        mes=LeerTeclado.nextInt();

        System.out.println("Digit tu mes de nacimiento");
        año = LeerTeclado.nextInt();




        //Programando fechas;
        LocalDate fechaNacimiento = LocalDate.of(2004, 4, 13);
        LocalDate fechaHoy = LocalDate.now();

        System.out.println("Naciste en: " + fechaNacimiento);
        System.out.println("Hoy es: " + fechaHoy);

        Long dias = ChronoUnit.DAYS.between(fechaNacimiento, fechaHoy);
        Long meses = ChronoUnit.MONTHS.between(fechaNacimiento, fechaHoy);
        Long años = ChronoUnit.YEARS.between(fechaNacimiento, fechaHoy);

        System.out.println("En meses usted tiene: " + meses);
        System.out.println("En días usted tiene: " + dias);
        System.out.println("En años usted tiene: " + años);


    }







    }

