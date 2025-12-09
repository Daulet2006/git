package end.git.api;

import end.git.entity.User;
import end.git.ser.UserSer;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserApi {
    private final UserSer ser;

    @GetMapping
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(ser.getAll(), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<?> post(@RequestBody User user){
        return new ResponseEntity<>(ser.post(user),HttpStatus.OK);
    }
}
