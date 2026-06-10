package com.loose.coupling;

public class MongoDBDataProvider implements DataProvider{
    @Override
    public String getUserInfo(){
        return "data fetched trough MongoDB";
    }
}
