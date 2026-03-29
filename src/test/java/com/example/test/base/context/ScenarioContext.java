package com.example.test.base.context;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class ScenarioContext {
    private final Map<String, Object> data= new HashMap<>();

    public void set(String key, Object value){
        data.put(key, value);
    }
    public  Optional<Object> get (String key){
        return Optional.ofNullable(data.get(key));
    }

    public  <T>Optional<T> get (String key, Class<T> clazz){
        return Optional.ofNullable(clazz.cast(data.get(key)));
    }

    public void clear(){
        data.clear();
    }
}
