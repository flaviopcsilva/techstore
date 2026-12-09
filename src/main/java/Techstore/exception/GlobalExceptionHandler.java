
package Techstore.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Tratamento global de exceções da API Techstore.
 *
 * Esta classe centraliza o tratamento de erros,
 * evitando que cada Controller precise tratar
 * individualmente todas as exceções.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Trata erros de validação dos dados recebidos pela API.
     *
     * Exemplo:
     * Nome vazio, preço negativo ou quantidade negativa.
     *
     * Retorna HTTP 400 (Bad Request).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResposta> tratarErroValidacao(
            MethodArgumentNotValidException exception) {

        // Extrai todas as mensagens de validação
        List<String> mensagens = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(erro -> erro.getDefaultMessage())
                .distinct()
                .toList();

        // Monta uma resposta organizada
        ErroResposta resposta = new ErroResposta(
                HttpStatus.BAD_REQUEST.value(),
                "Erro de validação",
                mensagens
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    /**
     * Trata erros inesperados que não possuem
     * um tratamento específico.
     *
     * Retorna HTTP 500 (Internal Server Error).
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResposta> tratarErroInterno(
            Exception exception) {

        ErroResposta resposta = new ErroResposta(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Erro interno do servidor",
                List.of("Ocorreu um erro inesperado. Tente novamente mais tarde.")
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(resposta);
    }

    /**
     * Classe interna que define o formato
     * das respostas de erro da API.
     */
    public record ErroResposta(
            int status,
            String erro,
            List<String> mensagens
    ) {
    }
}
