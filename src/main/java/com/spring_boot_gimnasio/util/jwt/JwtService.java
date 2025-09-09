package com.spring_boot_gimnasio.util.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Header;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {
    //clase encargada de generar, firmar y validar tokens JWT.

    @Value("${security.jwt.expiration.in-minutes}")
    private Long EXPIRATION_IN_MINUTES; // Tiempo de expiración del token en minutos

    @Value("${security.jwt.secret-key}")
    private String SECRET_KEY; // Clave secreta para firmar y validar el token, debe ser una cadena Base64

    // Genera un token JWT para un usuario con claims adicionales
    public String generateToken(UserDetails userDetails, Map<String,Object> extraClaims){
        // extraClaims -> datos extra que quieras meter en el JWT (id, roles, permisos)
        // userDetails -> contiene la información del usuario autenticado (username, password, roles, etc.)

        Date issuedAt=new Date(System.currentTimeMillis()); // Fecha actual, para marcar el momento en que se emitió el token
        Date expiration=new Date((EXPIRATION_IN_MINUTES*60*1000)+issuedAt.getTime());//Calcula la expiración del token sumando los minutos configurados.
        String jwt= Jwts.builder()
                .setClaims(extraClaims) // añade claims extras como roles, id
                .setSubject(userDetails.getUsername())// define el usuario (usualmente email o username) como el sub del JWT.
                .setIssuedAt(issuedAt)// guarda la fecha de creación del token
                .setExpiration(expiration)
                .setHeaderParam(Header.TYPE,Header.JWT_TYPE) // indica que el tipo es JWT.
                .signWith(generateKey(), SignatureAlgorithm.HS256) //firma el token con la clave secreta usando algoritmo HS256.
                .compact(); //devuelve el token como String.
        return  jwt;
    }

    // Convierte la clave secreta (Base64) en una clave Key segura para firmar/verificar el JWT
    public Key generateKey(){
        // passwordDecoded: Genera una clave HMAC compatible con HS256.
        // SECRET_KEY: Decodifica la clave secreta desde Base64 a bytes
        byte[] passwordDecoded= Decoders.BASE64.decode(SECRET_KEY);
        //System.out.println(new String(passwordDecoded));//para mostrar el password
        return Keys.hmacShaKeyFor(passwordDecoded); // imprime la clave decodificada
    }

    // Extrae el username (sub) del token
    public String extractUsername(String jwt){
        return extractAllClaims(jwt).getSubject();
    }

    //Devuelve todos los claims del token
    public Claims extractAllClaims(String jwt){
        return Jwts.parserBuilder().setSigningKey(generateKey()).build()
                .parseClaimsJws(jwt).getBody();
    }

    //////////////////////////////
    //Extrae el id del usuario desde los claims del token
    public Long extractUserId(String jwt) {
        Claims claims=extractAllClaims(jwt);
        return claims.get("id", Long.class); // Obtiene el id del usuario desde los claims
    }

}
