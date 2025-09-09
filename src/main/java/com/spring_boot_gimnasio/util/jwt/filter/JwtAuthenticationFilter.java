package com.spring_boot_gimnasio.util.jwt.filter;

import com.spring_boot_gimnasio.persistence.entity.Usuario;
import com.spring_boot_gimnasio.persistence.repository.IUsuarioRepository;
import com.spring_boot_gimnasio.service.interfaces.IUsuarioService;
import com.spring_boot_gimnasio.util.jwt.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    @Autowired
    private JwtService jwtService;

    @Autowired
    private IUsuarioRepository usuarioRepository;

    @Override   
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // Este método se ejecuta una vez por solicitud y se utiliza para procesar la autenticación JWT

        System.out.println("Entro al filter");
        //1. Obtener encabezado http llamado Authorization
        String authorizationHeader=request.getHeader(HttpHeaders.AUTHORIZATION); // Bearer jwt
        // Valida que el header no esté vacío y que empiece con "Bearer "
        if (!StringUtils.hasText(authorizationHeader) || !authorizationHeader.startsWith("Bearer ")){
            filterChain.doFilter(request,response);
            return;
        }

        //2. Obtener token JWT desde el encabezado, quitando la palabra "Bearer "
        String jwt=authorizationHeader.split(" ")[1];
        //authorizationHeader.substring(7) -> otra forma de obtener el token

        //3. Obtener el subject/username desde el token
        // esta accion a su vez valida el formato del token, firma y fecha de expiración, si falla lanza excepcion
        String username=jwtService.extractUsername(jwt);

        //4. Setear objeto authentication dentro de security context holder
        // busca en la base de datos el usuario por su email (username)
        Usuario usuario=usuarioRepository.findByEmail(username).orElseThrow(()->new UsernameNotFoundException("error en el jwtauthentcationfilter"));

        // setear objeto  authentication dentro de security context holder
        UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(
                usuario, // podria poner usuario -> es el principal
                null, // credencial ->null porque ya no usas password en este punto
                usuario.getAuthorities() // roles/permisos del usuario
        );

        // setear detalles de autenticación
        // WebAuthenticationDetails contiene información adicional sobre la autenticación, como la dirección IP del cliente
        // y otros detalles relevantes de la solicitud.
        authenticationToken.setDetails(new WebAuthenticationDetails(request));

        // Guardas el authenticationToken en el SecurityContextHolder
        // SecurityContextHolder es un contenedor que almacena el contexto de seguridad actual, incluyendo la autenticación del usuario.
        // Esto permite que Spring Security reconozca al usuario autenticado en las siguientes solicitudes.
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        System.out.println("se acaba de setear el authentication");

        filterChain.doFilter(request,response);
    }
}
