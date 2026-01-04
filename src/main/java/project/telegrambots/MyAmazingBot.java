package project.telegrambots;


import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import javax.sound.midi.MidiMessage;
import javax.sound.midi.Receiver;

@Component
public class MyAmazingBot extends TelegramLongPollingBot implements Receiver {



    public MyAmazingBot(){}

    @Override
    public void onUpdateReceived(Update update) {
        // We check if the update has a message and the message has text
        if (update.hasMessage() && update.getMessage().hasText()) {
            SendMessage message = new SendMessage(); // Create a SendMessage object with mandatory fields
            message.setChatId(update.getMessage().getChatId().toString());
            message.setText(update.getMessage().getText());

            try {
                execute(message); // Call method to send the message
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public String getBotUsername() {
        // Replace with your bot username from @BotFather
        return "YOUR_BOT_USERNAME";
    }

    @Override
    public String getBotToken() {
        // Replace with your bot token from @BotFather
        // For security, use environment variables or application.properties instead
        return "YOUR_BOT_TOKEN";
    }

    @Override
    public void send(MidiMessage message, long timeStamp) {

    }

    @Override
    public void close() {

    }
}
