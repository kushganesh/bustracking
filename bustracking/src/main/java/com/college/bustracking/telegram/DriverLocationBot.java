//package com.college.bustracking.telegram;
//
//import com.college.bustracking.dto.BusLocationDTO;
//import com.college.bustracking.kafka.BusLocationProducer;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//import org.telegram.telegrambots.bots.TelegramLongPollingBot;
//import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
//import org.telegram.telegrambots.meta.api.objects.Location;
//import org.telegram.telegrambots.meta.api.objects.Message;
//import org.telegram.telegrambots.meta.api.objects.Update;
//import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
//
//import java.time.LocalDateTime;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//@Component
//public class DriverLocationBot extends TelegramLongPollingBot {
//
//    private final String username;
//    private final String token;
//    private final BusLocationProducer busLocationProducer;
//
//    // Store active drivers for automatic tracking
//    private final Map<Long, DriverSession> activeDrivers = new ConcurrentHashMap<>();
//
//    private static class DriverSession {
//        private final Long busId;
//        private final Double speed;
//        private Double latitude;
//        private Double longitude;
//        private boolean isActive;
//        private final LocalDateTime startedAt;
//
//        public DriverSession(Long busId, Double speed) {
//            this.busId = busId;
//            this.speed = speed;
//            this.isActive = true;
//            this.startedAt = LocalDateTime.now();
//        }
//
//        public void updateLocation(Double latitude, Double longitude) {
//            this.latitude = latitude;
//            this.longitude = longitude;
//        }
//
//        // Getters
//        public Long getBusId() { return busId; }
//        public Double getSpeed() { return speed; }
//        public Double getLatitude() { return latitude; }
//        public Double getLongitude() { return longitude; }
//        public boolean isActive() { return isActive; }
//        public void setActive(boolean active) { isActive = active; }
//        public LocalDateTime getStartedAt() { return startedAt; }
//    }
//
//    public DriverLocationBot(@Value("${telegram.bot.username}") String username,
//                             @Value("${telegram.bot.token}") String token,
//                             BusLocationProducer busLocationProducer) {
//        super(token);
//        this.username = username;
//        this.token = token;
//        this.busLocationProducer = busLocationProducer;
//
//        System.err.println("🚀 DriverLocationBot Initialized!");
//        System.err.println("🤖 Bot Username: " + username);
//        System.err.println("🔑 Bot Token: " + token.substring(0, 10) + "...");
//    }
//
//    @Override
//    public String getBotUsername() {
//        return username;
//    }
//
//    @Override
//    public String getBotToken() {
//        return token;
//    }
//
//    @Override
//    public void onUpdateReceived(Update update) {
//        System.err.println("🔥 UPDATE RECEIVED - Bot is working!");
//
//        if (!update.hasMessage()) {
//            System.err.println("❌ No message in update");
//            return;
//        }
//
//        Message message = update.getMessage();
//        Long chatId = message.getChatId();
//
//        System.err.println("📩 [UPDATE RECEIVED] ChatId: " + chatId);
//        System.err.println("Has Text: " + message.hasText());
//        System.err.println("Has Location: " + message.hasLocation());
//
//        try {
//            if (message.hasText()) {
//                System.err.println("💬 Text message: " + message.getText());
//                handleTextMessage(chatId, message.getText().trim().toLowerCase());
//            } else if (message.hasLocation()) {
//                Location location = message.getLocation();
//                System.err.println("📍 Location received - Lat: " + location.getLatitude() + ", Lon: " + location.getLongitude());
//                handleLocationMessage(chatId, location);
//            } else {
//                System.err.println("⚠️ Unsupported message type");
//                sendMsg(chatId, "❌ Please send text or location only.");
//            }
//
//        } catch (Exception e) {
//            System.err.println("❌ ERROR: " + e.getMessage());
//            e.printStackTrace();
//            sendMsg(chatId, "❌ Error: " + e.getMessage());
//        }
//    }
//
//    private void handleTextMessage(Long chatId, String text) {
//        System.err.println("➡️ handleTextMessage() called for chatId: " + chatId + " | text: " + text);
//
//        if (text.equals("/start")) {
//            String welcomeMsg = """
//                👋 Welcome Driver!
//
//                🚀 **Automatic Live Location Tracking**
//
//                How to use:
//                1. Send: `bus:101 speed:45`
//                2. Share your live location once 📍
//                3. I'll automatically send your location to backend every 10 seconds!
//
//                Commands:
//                • `/stop` - Stop automatic tracking
//                • `/status` - Check current status
//                """;
//            sendMsg(chatId, welcomeMsg);
//            return;
//        }
//
//        if (text.equals("/stop")) {
//            DriverSession session = activeDrivers.remove(chatId);
//            if (session != null) {
//                sendMsg(chatId, "🛑 Automatic location tracking stopped for bus: " + session.getBusId());
//            } else {
//                sendMsg(chatId, "❌ No active tracking session found.");
//            }
//            return;
//        }
//
//        if (text.equals("/status")) {
//            DriverSession session = activeDrivers.get(chatId);
//            if (session != null && session.isActive()) {
//                sendMsg(chatId, "📊 **Tracking Status:**\n" +
//                        "Bus: " + session.getBusId() + "\n" +
//                        "Speed: " + session.getSpeed() + " km/h\n" +
//                        "Active: " + (session.isActive() ? "✅ Yes" : "❌ No") + "\n" +
//                        "📍 Sending to backend every 10 seconds");
//            } else {
//                sendMsg(chatId, "❌ No active tracking. Send `bus:101 speed:45` to start.");
//            }
//            return;
//        }
//
//        if (text.startsWith("bus:")) {
//            try {
//                Long busId = null;
//                Double speed = null;
//
//                String[] parts = text.split("\\s+");
//                for (String p : parts) {
//                    if (p.startsWith("bus:")) {
//                        busId = Long.parseLong(p.substring(4));
//                    } else if (p.startsWith("speed:")) {
//                        speed = Double.parseDouble(p.substring(6));
//                    }
//                }
//
//                if (busId == null)
//                    throw new IllegalArgumentException("Missing bus id");
//
//                // Create or update driver session
//                DriverSession session = new DriverSession(busId, speed);
//                activeDrivers.put(chatId, session);
//
//                System.err.println("✅ Bus info saved → chatId: " + chatId +
//                        " | busId: " + busId + " | speed: " + speed);
//
//                sendMsg(chatId, "✅ Automatic tracking started!\n" +
//                        "Bus: " + busId + "\n" +
//                        "Speed: " + speed + " km/h\n\n" +
//                        "📍 Now please share your **Live Location** once!\n" +
//                        "🔄 I'll automatically send location to backend every 10 seconds!");
//
//            } catch (Exception ex) {
//                System.err.println("⚠️ Invalid format: " + text);
//                sendMsg(chatId, "⚠️ Invalid format.\nExample: `bus:101 speed:45`");
//            }
//        } else {
//            sendMsg(chatId, "📍 Please send info in correct format:\n`bus:101 speed:45`");
//        }
//    }
//
//    private void handleLocationMessage(Long chatId, Location location) {
//        System.err.println("➡️ handleLocationMessage() called for chatId: " + chatId);
//
//        DriverSession session = activeDrivers.get(chatId);
//
//        if (session == null) {
//            System.err.println("⚠️ No active session for chatId: " + chatId);
//            sendMsg(chatId, "⚠️ Please first start tracking with: `bus:<id> speed:<value>`");
//            return;
//        }
//
//        // Update session with new location
//        session.updateLocation(location.getLatitude(), location.getLongitude());
//
//        System.err.println("📍 Location updated for chatId: " + chatId +
//                " | Bus: " + session.getBusId() +
//                " | Lat: " + location.getLatitude() +
//                " | Lon: " + location.getLongitude());
//
//        sendMsg(chatId, "📍 Live location received!\n" +
//                "Bus: " + session.getBusId() + "\n" +
//                "🔄 Now automatically sending to backend every 10 seconds...");
//    }
//
//    // ✅ SCHEDULED TASK - Har 10 second mein backend ko location send karega
//    @Scheduled(fixedRate = 10000) // 10 seconds
//    public void sendLiveLocationsToBackend() {
//        if (activeDrivers.isEmpty()) {
//            return;
//        }
//
//        System.err.println("🔄 Checking active drivers: " + activeDrivers.size());
//
//        for (Map.Entry<Long, DriverSession> entry : activeDrivers.entrySet()) {
//            Long chatId = entry.getKey();
//            DriverSession session = entry.getValue();
//
//            // Check if session is active and has location data
//            if (session.isActive() && session.getLatitude() != null && session.getLongitude() != null) {
//                try {
//                    // Send location to backend via Kafka
//                    sendLocationToBackend(session);
//
//                    System.err.println("✅ Auto-sent location to backend | ChatId: " + chatId +
//                            " | Bus: " + session.getBusId() +
//                            " | Lat: " + session.getLatitude() +
//                            " | Lon: " + session.getLongitude());
//
//                } catch (Exception e) {
//                    System.err.println("❌ Error sending location for chatId: " + chatId + " - " + e.getMessage());
//                }
//            }
//        }
//    }
//
//    private void sendLocationToBackend(DriverSession session) {
//        // Prepare DTO for backend
//        BusLocationDTO dto = new BusLocationDTO();
//        dto.setBusNumber(String.valueOf(session.getBusId()));
//        dto.setLatitude(session.getLatitude());
//        dto.setLongitude(session.getLongitude());
//        dto.setSpeed(session.getSpeed() != null ? session.getSpeed() : 0.0);
//        dto.setTimestamp(LocalDateTime.now());
//
//
//        System.err.println("📦 Sending to Backend → " + dto);
//
//        // Send via Kafka to backend
//        busLocationProducer.sendMessage(dto);
//    }
//
//    private void sendMsg(Long chatId, String text) {
//        SendMessage msg = new SendMessage();
//        msg.setChatId(chatId.toString());
//        msg.setText(text);
//        try {
//            execute(msg);
//            System.err.println("📤 Sent message to chatId: " + chatId + " | text: " + text);
//        } catch (TelegramApiException e) {
//            System.err.println("❌ Failed to send Telegram message: " + e.getMessage());
//        }
//    }
//}