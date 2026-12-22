package com.dappermoose.finance.security;

import java.util.Optional;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component("auditorProvider")
public class AuditorAwareImpl implements AuditorAware<String>
{
    @Override
    public Optional<String> getCurrentAuditor()
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        log.debug("auditor-provider - authentication + {}", authentication);

        // instanceof fails if "authentication" is null
        if (authentication instanceof UsernamePasswordAuthenticationToken &&
            authentication.isAuthenticated())
        {
            // Returns the logged-in username
            User tokenPrincipal = (User) authentication.getPrincipal();
            return Optional.of(tokenPrincipal.getUsername());
        }
        else
        {
            return Optional.of("SYSTEM");
        }
    }
}
