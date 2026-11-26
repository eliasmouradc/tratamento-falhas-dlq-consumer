package com.example.comsumer;

import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.stereotype.Component;


@Component 
public class DlqConsumer {
    
    @SqsListener("${aws.sqs.dlq}")

        public void comsumirMensagem(String mensagem){
            System.out.println("mensagem recebida da DTO");
            System.out.println(mensagem);
        }


}
