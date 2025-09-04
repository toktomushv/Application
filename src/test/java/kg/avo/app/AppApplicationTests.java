package kg.avo.app;

import kg.avo.app.service.thirdparty.NikitaSmsSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AppApplicationTests {

	@Test
	void contextLoads() {
	}


    @Autowired
    private NikitaSmsSender smsSender;

    @Test
    void testSendSms() {
        smsSender.send("996702336665", "Тестовое сообщение");
    }

}
