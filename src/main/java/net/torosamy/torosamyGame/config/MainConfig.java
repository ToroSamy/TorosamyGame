package net.torosamy.torosamyGame.config;

import net.torosamy.torosamyCore.config.IConfigManage;
import net.torosamy.torosamyCore.script.ScriptOption;
import org.bukkit.Location;


import java.util.List;

public class MainConfig implements IConfigManage {
    public Multi snow = new Multi();
    public Multi fish = new Multi();
    public Multi rps = new Multi();
    public class Multi implements IConfigManage {
        public Integer requestAutoCancelSecond;
        public Integer gameFinishSecond;
        public List<String> tieCommands;
        public List<String> winCommands;
        public List<String> loseCommands;
    }

    public Single parkour = new Single();
    public Single dropper = new Single();
    public class Single implements IConfigManage {
        public Location startLocation;
        public ScriptOption startCommands;
        public ScriptOption endCommands;
        public ScriptOption retryCommands;
        public ScriptOption cancelCommands;
    }
}
