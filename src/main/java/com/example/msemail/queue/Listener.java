package com.example.msemail.queue;

import com.example.msemail.client.TelecomClient;
import com.example.msemail.client.dto.SmsRequestDto;
import com.example.msemail.dto.PosOrderRequestDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@RequiredArgsConstructor
@Slf4j
@Component
public class Listener {
    private final ObjectMapper objectMapper;
    private final TelecomClient telecomClient;
    private final String SMS_TEXT= "Sizin pos terminal sifarisiniz ugurla yekunlasdi!";
    @RabbitListener(queues = "sms.queue")
    public void acceptSmsMessages(String message) {
        log.info("ActionLog.acceptSmsMessages.strat");
        var dto = objectMapper.readValue(message, PosOrderRequestDto.class);
        telecomClient.sendSms(new SmsRequestDto( "Sizin pos terminal sifarisiniz ugurla yekunlasdi!", dto.getCustomerPhoneNumber()));
        log.info("ActionLog.acceptSmsMessages.end");

    }
}
