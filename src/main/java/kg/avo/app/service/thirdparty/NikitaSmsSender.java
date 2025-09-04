package kg.avo.app.service.thirdparty;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import java.util.HashMap;
import java.util.Map;

@Service
@Primary
public class NikitaSmsSender implements SmsSender {

    @Value("${app.app.sms.nikita.login}")
    private String login;

    @Value("${app.app.sms.nikita.password}")
    private String password;

    @Value("${app.app.sms.nikita.sender}")
    private String sender;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void send(String phone, String text) {
            String url = "https://smspro.nikita.kg/api/message";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> request = new HashMap<>();
            request.put("login", login);
            request.put("pwd", password);
            request.put("sender", sender);
            request.put("text", text);
            request.put("phones", new String[]{phone});

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);

            System.out.println("Nikita response: " + response.getBody());

        }
    }