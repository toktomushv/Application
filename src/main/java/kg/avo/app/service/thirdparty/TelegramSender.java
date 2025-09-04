package kg.avo.app.service.thirdparty;

import org.springframework.stereotype.Service;

@Service
public class TelegramSender {
    public void send(String phone,String text) {
        System.out.println("Отправка в Телеграмм на номер: " + phone + ": " + text);
    }
}
