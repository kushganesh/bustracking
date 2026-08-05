//package com.college.bustracking.telegram;
//
//import com.college.bustracking.telegram.DriverLocationBot;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.telegram.telegrambots.meta.TelegramBotsApi;
//import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
//import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
//
//@Configuration
//public class TelegramBotConfig {
//
//    @Bean
//    public TelegramBotsApi telegramBotsApi(DriverLocationBot driverLocationBot) {
//        try {
//            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
//            botsApi.registerBot(driverLocationBot);
//            System.err.println("✅ Telegram Bot Registered Successfully!");
//            return botsApi;
//        } catch (TelegramApiException e) {
//            System.err.println("❌ Failed to register bot: " + e.getMessage());
//            throw new RuntimeException("Bot registration failed", e);
//        }
//    }
//}