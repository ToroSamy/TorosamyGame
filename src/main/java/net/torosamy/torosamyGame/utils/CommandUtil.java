package net.torosamy.torosamyGame.utils;


import net.torosamy.torosamyCore.commands.CommandManager;
import net.torosamy.torosamyGame.TorosamyGame;
import net.torosamy.torosamyGame.commands.*;

public class CommandUtil {
    private static final CommandManager commandManager = new CommandManager(TorosamyGame.getInstance());
    
    public static final AdminCommands ADMIN_COMMANDS = new AdminCommands();
    public static final RPSCommands RPS_COMMANDS = new RPSCommands();
    public static final FishCommands FISH_COMMANDS = new FishCommands();
    public static final SnowCommands SNOW_COMMANDS = new SnowCommands();
    public static final DropperCommands DROPPER_COMMANDS = new DropperCommands();
    public static final ParkourCommands PARKOUR_COMMANDS = new ParkourCommands();


    public static void registerCommand() {
        commandManager.annotationParser.parse(ADMIN_COMMANDS);
        commandManager.annotationParser.parse(RPS_COMMANDS);
        commandManager.annotationParser.parse(FISH_COMMANDS);
        commandManager.annotationParser.parse(SNOW_COMMANDS);
        commandManager.annotationParser.parse(DROPPER_COMMANDS);
        commandManager.annotationParser.parse(PARKOUR_COMMANDS);
    }
}
