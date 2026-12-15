package net.orbitbands.registry;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Rarity;
import net.orbitbands.OrbitBandsMod;
import net.orbitbands.item.OrbitBandsItem;

public final class ModItems {
    private ModItems() {}

    /** 분쇄로 얻는 불씨 광물 가루 */
    public static final Item EMBERITE_DUST = register("emberite_dust",
            new Item(new FabricItemSettings().fireproof()));
    /** 가루를 녹여 만든 합금 */
    public static final Item EMBERITE_INGOT = register("emberite_ingot",
            new Item(new FabricItemSettings().fireproof().rarity(Rarity.UNCOMMON)));
    /** 프레스로 눌러 만든 고리 띠 */
    public static final Item EMBERITE_BAND = register("emberite_band",
            new Item(new FabricItemSettings().fireproof().rarity(Rarity.UNCOMMON)));
    /** 궤도 고리 본체 (열 개 한 벌) */
    public static final OrbitBandsItem ORBIT_BANDS = register("orbit_bands",
            new OrbitBandsItem(new FabricItemSettings().maxCount(1).fireproof().rarity(Rarity.EPIC)));

    public static final RegistryKey<ItemGroup> GROUP = RegistryKey.of(RegistryKeys.ITEM_GROUP, OrbitBandsMod.id("main"));

    private static <T extends Item> T register(String name, T item) {
        return Registry.register(Registries.ITEM, OrbitBandsMod.id(name), item);
    }

    public static void init() {
        Registry.register(Registries.ITEM_GROUP, GROUP, FabricItemGroup.builder()
                .icon(() -> new ItemStack(ORBIT_BANDS))
                .displayName(Text.translatable("itemGroup.orbit_bands.main"))
                .entries((context, entries) -> {
                    entries.add(ORBIT_BANDS);
                    entries.add(EMBERITE_DUST);
                    entries.add(EMBERITE_INGOT);
                    entries.add(EMBERITE_BAND);
                })
                .build());
    }
}
