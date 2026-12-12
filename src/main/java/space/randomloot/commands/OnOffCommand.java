package space.randomloot.commands;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.Permissions;
import space.randomloot.LootRedommaitier;

public class OnOffCommand {
    public static LiteralArgumentBuilder<CommandSourceStack> getCommand() {
        return Commands.literal("randomizer")
                .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                .then(onSubCommand())
                .then(offSubCommand());
    }

    private static ArgumentBuilder<CommandSourceStack, ?> onSubCommand() {
        return Commands.literal("on").executes( context -> {
            LootRedommaitier.setModToggle(true);
            return 0;
        });
    }

    private static ArgumentBuilder<CommandSourceStack, ?> offSubCommand() {
        return Commands.literal("off").executes( context -> {
            LootRedommaitier.setModToggle(false);
            return 0;
        });
    }
}
