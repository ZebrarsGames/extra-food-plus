package com.extrafoodplus;

import java.util.List;
import java.util.function.Function;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
   public static final String MOD_ID = "extra-food-plus";

   // Еда
   public static final Item LOAF = registerFood("loaf", 6, 0.7F);
   public static final Item APPLE_PIE = registerFood("apple_pie", 8, 0.3F);
   public static final Item CARROT_SOUP = registerFood("carrot_soup", 6, 0.7F);
   public static final Item SUSHI = registerFood("sushi", 6, 0.35F);
   public static final Item TOMATO_SAUCE = registerFood("tomato_sauce", 1, 0.1F);
   public static final Item FLAPJACK = registerFood("flapjack", 4, 0.4F);
   public static final Item CHEESE = registerFood("cheese", 2, 0.3F);
   public static final Item PIZZA = registerFood("pizza", 8, 0.75F);
   public static final Item TIRAMISU = registerFood("tiramisu", 4, 0.5F);
   public static final Item SANDWICH = registerFood("sandwich", 7, 0.73F);
   public static final Item TOAST = registerFood("toast", 6, 0.43F);
   public static final Item CROISSANT = registerFood("croissant", 6, 0.45F);
   public static final Item CREMEBRULEE = registerFood("cremebrulee", 6, 0.6F);
   public static final Item MACARON = registerFood("macaron", 4, 0.4F);

   // Ингредиенты
   public static final Item VANILLA = registerIngredient("vanilla");
   public static final Item FLOUR = registerIngredient("flour");
   public static final Item POWDERED_SUGAR = registerIngredient("powdered_sugar");

   private static final List<Item> FOOD_ITEMS = List.of(
      LOAF, APPLE_PIE, CARROT_SOUP, SUSHI, TOMATO_SAUCE, FLAPJACK, CHEESE,
      PIZZA, TIRAMISU, SANDWICH, TOAST, CROISSANT, CREMEBRULEE, MACARON
   );

   private static final List<Item> INGREDIENT_ITEMS = List.of(
      VANILLA, FLOUR, POWDERED_SUGAR
   );

   private ModItems() {
   }

   private static ResourceKey<Item> key(String name) {
      return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name));
   }

   private static Item registerFood(String name, int nutrition, float saturationModifier) {
      FoodProperties food = new FoodProperties.Builder()
         .nutrition(nutrition)
         .saturationModifier(saturationModifier)
         .build();

      return register(key(name), Item::new, new Item.Properties().food(food));
   }

   private static Item registerIngredient(String name) {
      return register(key(name), Item::new, new Item.Properties());
   }

   public static Item register(
      ResourceKey<Item> itemKey,
      Function<Item.Properties, Item> itemFactory,
      Item.Properties properties
   ) {
      Item item = itemFactory.apply(properties.setId(itemKey));
      return Registry.register(BuiltInRegistries.ITEM, itemKey, item);
   }

   public static void initialize() {
      CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
         .register(entries -> FOOD_ITEMS.forEach(entries::accept));

      CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
         .register(entries -> INGREDIENT_ITEMS.forEach(entries::accept));
   }
}