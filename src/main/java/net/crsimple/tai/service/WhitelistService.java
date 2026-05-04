package net.crsimple.tai.service;

import net.crsimple.tai.config.Whitelist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.User;

@Service
public class WhitelistService {
    private Whitelist whitelist;

    @Autowired
    public WhitelistService(Whitelist whitelist) {
        this.whitelist = whitelist;
    }

    public boolean isAtWhitelist(User user) {
        return whitelist.getWhitelist().contains(user.getUserName());
    }
    public boolean isAtWhitelist(String username) {
        return whitelist.getWhitelist().contains(username);
    }
}
