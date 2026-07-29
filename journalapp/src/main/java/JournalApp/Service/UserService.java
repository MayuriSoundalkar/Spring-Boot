package JournalApp.Service;

import JournalApp.Repository.UserRepository;
import JournalApp.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class UserService {

    @Autowired
    public UserRepository userrepo;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  //  private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    public boolean saveNewUser(User user){

        try{
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            userrepo.save(user);
            return true;
        } catch (Exception e) {
            log.info("information");
            log.error("Error");
            log.warn("Warning");
            log.debug("Debugging");
            log.trace("Tracing");
            return false;
        }
    }

    public void saveAdmin(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER","ADMIN"));
        userrepo.save(user);
    }
    public void saveUser (User user){
        userrepo.save(user);
    }
    public List<User> getAll(){
        return userrepo.findAll();
    }

    public Optional<User> getById(ObjectId id){
        return userrepo.findById(id);
    }

    public boolean deleteById(ObjectId id){
         userrepo.deleteById(id);
         return true;
    }

    public User findByUserName(String username){
        return userrepo.findByusername(username);
    }
}
