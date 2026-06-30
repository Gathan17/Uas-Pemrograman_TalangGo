package database;

import database.ConnectionDB;

public class TestConnection {

    public static void main(String[] args) {

        ConnectionDB db = new ConnectionDB();
        db.connect();

    }
}