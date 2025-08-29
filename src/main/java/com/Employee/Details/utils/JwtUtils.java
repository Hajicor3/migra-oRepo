package com.Employee.Details.utils;

import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

public class JwtUtils {

    private static final String SECRET = "supersecretkeyformmyapp5523";

    public static SecretKey JwtKeyGenerate(){
        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }
}
