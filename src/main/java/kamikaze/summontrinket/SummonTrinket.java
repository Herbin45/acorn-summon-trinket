package kamikaze.summontrinket;

import necesse.engine.modLoader.annotations.ModEntry;
import necesse.engine.modifiers.ModifierValue;
import necesse.engine.registries.BuffRegistry;
import necesse.engine.registries.ItemRegistry;
import necesse.engine.registries.RecipeTechRegistry;
import necesse.entity.mobs.buffs.BuffModifiers;
import necesse.entity.mobs.buffs.staticBuffs.armorBuffs.trinketBuffs.SimpleTrinketBuff;
import necesse.inventory.item.Item;
import necesse.inventory.item.trinketItem.SimpleTrinketItem;
import necesse.inventory.lootTable.presets.TrinketsLootTable;
import necesse.inventory.recipe.Ingredient;
import necesse.inventory.recipe.Recipe;
import necesse.inventory.recipe.Recipes;

@ModEntry
public class SummonTrinket {

    public void init() {
        BuffRegistry.registerBuff("acornsummonbuff", new SimpleTrinketBuff(new ModifierValue[]{new ModifierValue(BuffModifiers.MAX_SUMMONS, 5)}));
        ItemRegistry.registerItem("acornsummontrinketitem", new AcornSummonTrinket(), 300, true);
        Recipes.registerModRecipe(new Recipe("acornsummontrinketitem", RecipeTechRegistry.WORKSTATION, new Ingredient[]{
                new Ingredient("batwing", 3),
                new Ingredient("firemone", 1)
        }));
    }

    public void initResources() {

    }

    public void postInit() {

    }

}
