import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.fipeapi.service.ApiKeyService;

@RestController
public class ApiKeyController {

    @Autowired
    private ApiKeyService apiKeyService;

    @GetMapping("/api/external")
    public ResponseEntity<String> getExternalData(@RequestParam String apiKey) {
        String response = apiKeyService.fetchDataWithApiKey(apiKey);
        return ResponseEntity.ok(response);
    }
}