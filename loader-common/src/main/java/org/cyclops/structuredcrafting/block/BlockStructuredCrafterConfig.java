package org.cyclops.structuredcrafting.block;

import net.minecraft.world.level.block.sounds.BlockSoundSets;
import org.cyclops.cyclopscore.config.ConfigurablePropertyCommon;
import org.cyclops.cyclopscore.config.ModConfigLocation;
import org.cyclops.cyclopscore.config.extendedconfig.BlockConfigCommon;
import org.cyclops.cyclopscore.init.IModBase;

/**
 * Config for {@link BlockStructuredCrafter}.
 * @author rubensworks
 */
public class BlockStructuredCrafterConfig<M extends IModBase> extends BlockConfigCommon<M> {

    /**
     * If crafting inputs can be taken from the world.
     */
    @ConfigurablePropertyCommon(category = "general", comment = "If crafting inputs can be taken from the world.", configLocation = ModConfigLocation.SYNCED)
    public static boolean canTakeInputsFromWorld = true;

    /**
     * If crafting inputs can be taken from inventories.
     */
    @ConfigurablePropertyCommon(category = "general", comment = "If crafting inputs can be taken from inventories.", configLocation = ModConfigLocation.SYNCED)
    public static boolean canTakeInputsFromInventory = true;

    /**
     * If crafting outputs can placed into the world.
     */
    @ConfigurablePropertyCommon(category = "general", comment = "If crafting outputs can placed into the world.", configLocation = ModConfigLocation.SYNCED)
    public static boolean canPlaceOutputsIntoWorld = true;

    /**
     * If crafting outputs can placed into inventories.
     */
    @ConfigurablePropertyCommon(category = "general", comment = "If crafting outputs can placed into inventories.", configLocation = ModConfigLocation.SYNCED)
    public static boolean canPlaceOutputsIntoInventory = true;

    /**
     * Make a new instance.
     */
    public BlockStructuredCrafterConfig(M mod) {
        super(
                mod,
                "structured_crafter",
                (eConfig, properties) -> new BlockStructuredCrafter(properties
                        .sound(BlockSoundSets.WOOD)
                        .strength(2.0f)),
                BlockConfigCommon.getDefaultItemConstructor(mod)
        );
    }

}
