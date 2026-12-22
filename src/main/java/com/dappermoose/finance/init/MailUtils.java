package com.dappermoose.finance.init;

import java.util.Locale;

import org.springframework.context.ApplicationContext;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("checkstyle:HideUtilityClassConstructor")
public class MailUtils
{
    static ApplicationContext mainContext = null;

    static void sendStartupEmail(final ApplicationContext ctx)
    {
        mainContext = ctx;
        sendFinanceMessage(ctx, ctx.getMessage("mail.upmsg",
            new Object[] {}, Locale.getDefault()));
    }

    static void sendShutdownEmail(final ApplicationContext ctx)
    {
        if (ctx.equals(mainContext))
        {
            sendFinanceMessage(ctx, ctx.getMessage("mail.downmsg",
                new Object[] {}, Locale.getDefault()));
        }
    }

    private static void sendFinanceMessage(final ApplicationContext ctx, final String message)
    {
        MailSender mailer = ctx.getBean(MailSender.class);
        SimpleMailMessage msg = new SimpleMailMessage();

        String envProp = System.getenv("MAIL_TO");
        String recipient;
        recipient = envProp != null ? envProp :
                ctx.getMessage("mail.to", new Object[] {},
                 Locale.getDefault());

        msg.setFrom(ctx.getMessage("mail.sender",
            new Object[] {}, Locale.getDefault()));
        msg.setTo(recipient);
        msg.setSubject(ctx.getMessage("mail.subject",
            new Object[] {}, Locale.getDefault()));
        msg.setText(message);
        mailer.send(msg);

    }
}
