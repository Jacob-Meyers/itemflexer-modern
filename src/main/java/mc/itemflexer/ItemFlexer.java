package mc.itemflexer;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.commands.Commands;

public class ItemFlexer implements ModInitializer {
    @Override
    public void onInitialize() {
        System.out.println("Flex your items!");

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("flex").executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                ItemStack stack = player.getMainHandItem();

                if (!stack.is(Items.AIR)) {
                    Component message = player.getDisplayName()
                            .copy()
                            .append(Component.literal(" is flexing their ").withStyle(ChatFormatting.WHITE))
                            .append(stack.getDisplayName());

                    for (ServerPlayer otherPlayer : context.getSource().getServer().getPlayerList().getPlayers()) {
                        otherPlayer.sendSystemMessage(message);
                    }
                }
                return 1;
            }));
        });
    }
}