package com.loose.coupling;

public class PostgreSqlDataProvider implements DataProvider{
    @Override
    public String getUserInfo(){
        return "data fetched through postgreSql";
    }
}
