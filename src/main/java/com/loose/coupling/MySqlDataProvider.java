package com.loose.coupling;

public class MySqlDataProvider implements DataProvider{
    @Override
    public String getUserInfo(){
        return "data fetched through MySql";
    }
}
