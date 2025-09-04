package kg.avo.app.service.thirdparty;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class DummySmsSender implements SmsSender{

    private static final Logger log = LoggerFactory.getLogger(DummySmsSender.class);

    @Override
    public void send(String phone, String text) {
        log.info("SMS to {}: {}", phone,text);
    }
}
