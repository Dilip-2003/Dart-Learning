package com.college.portal;

import java.util.*;
import java.sql.*;
import java.util.Date;
import static java.lang.Math.sqrt;

public class ImportCollisionDemo {
    public static void main(String[] args) {
        Date utilDate = new Date(0L);
        java.sql.Date sqlDate = new java.sql.Date(0L);
        double root = sqrt(25);
        System.out.println("utilDate class: " + utilDate.getClass().getName());
        System.out.println("sqlDate class: " + sqlDate.getClass().getName());
        System.out.println("sqrt(25): " + root);
    }
}
