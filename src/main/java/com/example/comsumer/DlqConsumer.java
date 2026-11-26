package com.example.comsumer;

import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.stereotype.Component;

@Component
public class DlqConsumer {

    @SqsListener("${aws.sqs.dlq}")
        public void comsumirMensagem(MensagemDTO mensagem){
            System.out.println("Mensagem recebida da DLQ");
            System.out.println("conteudo" + mensagem.getMensagem());
    }
}