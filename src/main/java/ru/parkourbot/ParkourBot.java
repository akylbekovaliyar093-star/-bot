package ru.parkourbot;

import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(ParkourBot.MOD_ID)
public final class ParkourBot {
    public static final String MOD_ID = "parkourbot";
    public static final Logger LOGGER = LoggerFactory.getLogger("Parkour Bot");

    public ParkourBot() {
        LOGGER.info("Parkour Bot 0.1.0 loaded.");
    }
}
