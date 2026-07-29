package JournalApp.Service;

import JournalApp.Repository.JournalAppRepository;
import JournalApp.entity.JournalEntry;
import JournalApp.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
//import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class JournalEntryService {

    @Autowired
    public JournalAppRepository journalAppRepository;

    @Autowired
    private UserService userSerivce;



    //@Transactional
    public void saveEntry (JournalEntry journalEntry,String username){
        User user = userSerivce.findByUserName(username);
        journalEntry.setDate(LocalDateTime.now());
        JournalEntry saved = journalAppRepository.save(journalEntry);
        user.getJournalEntries().add(saved);
        userSerivce.saveUser(user);
    }

    public void saveEntry (JournalEntry journalEntry){
        journalAppRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll (){
        return journalAppRepository.findAll();
    }

    public Optional<JournalEntry> getById(ObjectId id){
        return journalAppRepository.findById(id);
    }

    public boolean deleteById (ObjectId id, String username){
        boolean removed = false;
        try {
            User user = userSerivce.findByUserName(username);
            removed = user.getJournalEntries().removeIf(x -> x.getId().equals(id));
            if(removed) {
                userSerivce.saveUser(user);
                journalAppRepository.deleteById(id);
            }
        }
        catch (Exception e){
            log.error("Error ",e);
            throw new RuntimeException("An error occured while deleting the entry ",e);
        }
        return removed;
    }
}
