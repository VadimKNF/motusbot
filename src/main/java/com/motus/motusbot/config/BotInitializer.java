package com.motus.motusbot.config;

import com.motus.motusbot.service.MotusBot;
import com.motus.motusbot.service.MotusStationBot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.commands.BotCommand;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

import java.util.ArrayList;
import java.util.List;

@Component
public class BotInitializer {

    private static final Logger log = LoggerFactory.getLogger(BotInitializer.class);
    @Autowired
    private MotusBot motusBot;

    @Autowired
    private MotusStationBot motusStationBot;

    @EventListener({ContextRefreshedEvent.class})
    public void init() throws TelegramApiException {
        TelegramBotsApi telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);
        try {
            telegramBotsApi.registerBot(motusBot);
            telegramBotsApi.registerBot(motusStationBot);
            // Устанавливаем команды для station bot после регистрации
            List<BotCommand> commands = new ArrayList<>();
            commands.add(new BotCommand("/start", "Начать работу"));
            commands.add(new BotCommand("/myprofile", "Просмотр профиля"));
            commands.add(new BotCommand("/editprofile", "Редактировать профиль"));
            motusStationBot.setCommands(commands);
        } catch (TelegramApiException e) {
            log.error(e.getMessage());
        }
    }
 }
