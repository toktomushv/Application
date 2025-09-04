package kg.avo.app.service.thirdparty;

public interface SmsSender {
    void send(String phone, String text);
}
