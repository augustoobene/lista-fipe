import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.fipeapi.model.FipeModel;
import com.example.fipeapi.service.FipeService;

@RestController
@RequestMapping("/fipe")
public class FipeController {

    @Autowired
    private FipeService fipeService;

    @PostMapping("/value")
    public ResponseEntity<?> getFipeValue(@RequestBody FipeModel fipeModel) {
        return ResponseEntity.ok(fipeService.fetchFipeValue(fipeModel));
    }
}