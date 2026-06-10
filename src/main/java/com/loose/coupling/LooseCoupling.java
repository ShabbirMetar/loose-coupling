package com.loose.coupling;

public class LooseCoupling {
    public static void main(String[] args) {
        DataProvider dp1 = new MySqlDataProvider();
        DataProvider dp2 = new PostgreSqlDataProvider();
        DataProvider dp3 = new MongoDBDataProvider();

        UserManager um1 =  new UserManager(dp1);
        UserManager um2 = new UserManager(dp2);
        UserManager um3 = new UserManager(dp3);

        System.out.println(um1.userInfo());;

        System.out.println(um2.userInfo());

        System.out.println(um3.userInfo());

    }
}
