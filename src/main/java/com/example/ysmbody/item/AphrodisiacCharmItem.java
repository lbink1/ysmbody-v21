package com.example.ysmbody.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class AphrodisiacCharmItem extends Item {
    private final int climaxLevel; // 1 or 2

    public AphrodisiacCharmItem(int climaxLevel, Properties properties) {
        super(properties);
        this.climaxLevel = climaxLevel;
    }

    public int getClimaxLevel() {
        return climaxLevel;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.ysmbody.aphrodisiac_charm_hint", climaxLevel).withStyle(ChatFormatting.LIGHT_PURPLE));
    }
}
