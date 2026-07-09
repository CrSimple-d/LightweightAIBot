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
        if (!isEnabled()) return true;
        return isAtWhitelist(user.getUserName());
    }
    public boolean isAtWhitelist(String username) {
        if (!isEnabled()) return true;
        return whitelist.getWhitelist().contains(username);
    }
    public boolean isEnabled() {
        return whitelist.isEnabled();
    }
}
