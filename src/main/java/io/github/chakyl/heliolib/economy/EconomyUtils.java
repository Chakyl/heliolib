package io.github.chakyl.heliolib.economy;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EconomyUtils {
    public static String formatPrice(int number) {
        return formatPrice(String.valueOf(number), true);
    }

    public static String formatPrice(String number, boolean truncateMillionsBillions) {
        if (truncateMillionsBillions) {
            if (number.length() < 4) return number;
            if (number.length() > 9) return number.charAt(0) + "." + number.charAt(1) + "B";
            if (number.length() > 6) {
                StringBuilder out = new StringBuilder(3);
                for (int i = 0; i < number.length() - 6; i++) {
                    out.append(number.charAt(i));
                }
                if (number.length() == 7) {
                    out.append('.');
                    out.append(number.charAt(1));
                }
                out.append("M");
                return out.toString();
            }
        }
        int start = number.length() % 3;
        StringBuilder out = new StringBuilder(number.length() + (number.length() / 3));
        out.append(number, 0, start);
        for (int i = 0; i < number.length() / 3; i++) {
            if (i != 0 || start != 0) out.append(",");
            out.append(number, i * 3 + start, i * 3 + start + 3);
        }
        return out.toString();
    }

    public static List<ItemStack> getPaymentItems(int payment, Map<Item, Integer> validCoinMap) {
        List<ItemStack> output = new ArrayList<>();
        if (payment <= 0) return output;

        int remainingPrice = payment;
        for (Map.Entry<Item, Integer> entry : validCoinMap.entrySet()) {
            Item coinItem = entry.getKey();
            int coinValue = entry.getValue();
            if (coinValue <= remainingPrice) {
                int count = remainingPrice / coinValue;

                while (count > 0) {
                    int stackSize = Math.min(count, coinItem.getMaxStackSize(ItemStack.EMPTY));
                    output.add(new ItemStack(coinItem, stackSize));
                    count -= stackSize;
                }
                remainingPrice %= coinValue;
                if (remainingPrice == 0) {
                    break;
                }
            }
        }
        return output;
    }
}
