package com.renancatini.SaldoCerto.service.Autenticacao;


import com.renancatini.SaldoCerto.service.CookieService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        String uri = request.getRequestURI();

        // 1. Definimos o que é PÚBLICO (Home, Login e Registro)
        // Liberamos a Home ("/"), a tela de Login e as rotas de processamento de login/registro
        if (uri.equals("/") || uri.startsWith("/login") || uri.startsWith("/registrar")) {
            return true;
        }

        // 2. Se não for uma rota pública, verificamos o Cookie
        if (CookieService.getCookie(request, "usuarioId") != null) {
            // Se o cookie existe, o usuário está logado. Pode passar.
            return true;
        }

        // 3. Se chegou aqui, ele tentou acessar algo privado (ex: /dashboard) sem estar logado
        response.sendRedirect("/");
        return false;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        if (modelAndView != null) {
            String nome = CookieService.getCookie(request, "nomeUsuario");
            String username = CookieService.getCookie(request, "usernameUsuario");
            String id = CookieService.getCookie(request, "usuarioId");

            modelAndView.addObject("nomeUsuario", nome);
            modelAndView.addObject("usernameUsuario", username);
            modelAndView.addObject("usuarioId", id);
        }
    }

}
