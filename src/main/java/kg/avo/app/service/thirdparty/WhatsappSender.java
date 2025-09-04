package kg.avo.app.service.thirdparty;

import org.springframework.stereotype.Service;

@Service
public class WhatsappSender {
    public void send(String phone, String text) {
        System.out.println("Отправка в Whatsapp на номер " + phone + ": " + text);
    }
}
