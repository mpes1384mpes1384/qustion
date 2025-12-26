package com.example.a2;

import androidx.room.TypeConverter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class Converters {

    @TypeConverter
    public static String fromArray(String[] options) {
        return new Gson().toJson(options);
    }

    @TypeConverter
    public static String[] toArray(String value) {
        Type type = new TypeToken<String[]>() {}.getType();
        return new Gson().fromJson(value, type);
    }
}
