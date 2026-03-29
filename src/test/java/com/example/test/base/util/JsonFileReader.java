package com.example.test.base.util;

import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

@Component
public class JsonFileReader {


    public String readJson(String filename) {
        try(InputStream is= getClass().getClassLoader().getResourceAsStream("json/"+filename)){
            if (is== null){
                throw new RuntimeException("File not found "+filename);
            }
            return new String (is.readAllBytes());
        }catch(IOException e){
            throw new RuntimeException("File not found "+filename, e);

        }
    }

    public String applyParams(String json, Map<String,Object> params){
        String payload=json;

        for (var entry : params.entrySet()){
            payload=payload.replace("{{"+entry.getKey()+"}}",entry.getValue().toString());
        }
        return payload;
    }
    public String jsonBuilder(String fileName, Map<String,Object> params){
        String template=readJson(fileName);
        return applyParams(template, params);

    }
}
