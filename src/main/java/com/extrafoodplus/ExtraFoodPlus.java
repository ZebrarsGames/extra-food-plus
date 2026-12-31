package com.extrafoodplus;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExtraFoodPlus implements ModInitializer {
   public static final String MOD_ID = "extra-food-plus";
   public static final Logger LOGGER = LoggerFactory.getLogger("extra-food-plus");

   public void onInitialize() {
      ModItems.initialize();
   }
}
