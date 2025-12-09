package end.git.ser;

import end.git.entity.User;
import end.git.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserSer {
    private final UserRepo repo;

    public List<User> getAll(){
        return repo.findAll();
    }
    public User post(User user){
        return repo.save(user);
    }
}
