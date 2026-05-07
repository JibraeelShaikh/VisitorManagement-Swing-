package com.visitorApp.session;

public class SessionManager {

    public static String username = null;
    public static String role = null;

    public static boolean isLoggedIn() {

        return username != null;

    }

    public static void logout() {

        username = null;
        role = null;

    }

}