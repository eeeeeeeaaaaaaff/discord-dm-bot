package com.discord;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.requests.GatewayIntent;

import javax.security.auth.login.LoginException;

public class DMBot extends ListenerAdapter {

    private static JDA jda;
    private static final String PREFIX = "!";

    public static void main(String[] args) throws LoginException, InterruptedException {
        // Remplace par ton token Discord
        String token = System.getenv("DISCORD_TOKEN");
        if (token == null || token.isEmpty()) {
            System.err.println("❌ Erreur: Variable d'environnement DISCORD_TOKEN non trouvée!");
            System.exit(1);
        }

        jda = JDABuilder.createDefault(token)
                .enableIntents(GatewayIntent.DIRECT_MESSAGES, GatewayIntent.GUILD_MESSAGES, GatewayIntent.MESSAGE_CONTENT)
                .addEventListeners(new DMBot())
                .build();

        jda.awaitReady();
        System.out.println("✅ Bot connecté avec succès!");
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        // Ignore les messages du bot
        if (event.getAuthor().isBot()) return;

        String message = event.getMessage().getContentRaw();
        String[] args = message.split(" ");

        // Commande: !dmall <message>
        if (args[0].equalsIgnoreCase(PREFIX + "dmall")) {
            if (!event.getAuthor().getId().equals("YOUR_USER_ID")) {
                event.getChannel().sendMessage("❌ Tu n'as pas la permission d'utiliser cette commande!").queue();
                return;
            }

            if (args.length < 2) {
                event.getChannel().sendMessage("❌ Usage: !dmall <message>").queue();
                return;
            }

            String dmMessage = message.substring(PREFIX.length() + 6).trim();
            sendDMToAll(event, dmMessage);
        }

        // Commande: !dmguild <message>
        if (args[0].equalsIgnoreCase(PREFIX + "dmguild")) {
            if (!event.isFromGuild()) {
                event.getChannel().sendMessage("❌ Cette commande doit être utilisée sur un serveur!").queue();
                return;
            }

            if (!event.getAuthor().getId().equals("YOUR_USER_ID")) {
                event.getChannel().sendMessage("❌ Tu n'as pas la permission d'utiliser cette commande!").queue();
                return;
            }

            if (args.length < 2) {
                event.getChannel().sendMessage("❌ Usage: !dmguild <message>").queue();
                return;
            }

            String dmMessage = message.substring(PREFIX.length() + 8).trim();
            sendDMToGuildMembers(event, dmMessage);
        }

        // Commande: !help
        if (args[0].equalsIgnoreCase(PREFIX + "help")) {
            event.getChannel().sendMessage(
                "📋 **Commandes disponibles:**\n" +
                "• `!dmall <message>` - Envoie un DM à tous les utilisateurs du bot\n" +
                "• `!dmguild <message>` - Envoie un DM à tous les membres du serveur\n" +
                "• `!help` - Affiche cette aide"
            ).queue();
        }
    }

    private static void sendDMToAll(MessageReceivedEvent event, String message) {
        event.getChannel().sendMessage("📤 Envoi du DM à tous les utilisateurs...").queue();

        jda.getUsers().forEach(user -> {
            if (!user.isBot()) {
                user.openPrivateChannel().queue(privateChannel -> {
                    privateChannel.sendMessage("📧 **Message:** " + message).queue(
                        success -> System.out.println("✅ DM envoyé à: " + user.getName()),
                        error -> System.out.println("❌ Erreur lors de l'envoi à: " + user.getName())
                    );
                });
            }
        });

        event.getChannel().sendMessage("✅ DM envoyé à " + jda.getUsers().size() + " utilisateurs!").queue();
    }

    private static void sendDMToGuildMembers(MessageReceivedEvent event, String message) {
        if (!event.isFromGuild()) return;

        int memberCount = event.getGuild().getMembers().size();
        event.getChannel().sendMessage("📤 Envoi du DM à tous les membres du serveur...").queue();

        event.getGuild().getMembers().forEach(member -> {
            if (!member.getUser().isBot()) {
                member.getUser().openPrivateChannel().queue(privateChannel -> {
                    privateChannel.sendMessage(
                        "📧 **Message du serveur " + event.getGuild().getName() + ":**\n" + message
                    ).queue(
                        success -> System.out.println("✅ DM envoyé à: " + member.getUser().getName()),
                        error -> System.out.println("❌ Erreur lors de l'envoi à: " + member.getUser().getName())
                    );
                });
            }
        });

        event.getChannel().sendMessage("✅ DM envoyé à " + memberCount + " membres!").queue();
    }
}
