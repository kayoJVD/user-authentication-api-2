package autenticacao.usuario.exceptionGlobal;

public class AuthenticationException extends RuntimeException{
    public AuthenticationException(String message){
        super(message);
    }
}
