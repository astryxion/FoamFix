package pl.asie.foamfix.coremod.util;

import net.minecraft.launchwrapper.Launch;

import org.apache.logging.log4j.Logger;
import pl.asie.foamfix.bugfixmod.BugfixModSettings;

/**
 * Detects mods whose rendering pipeline conflicts with FoamFix coremod patches.
 */
public final class ModCompatibility {
   private static Boolean angelicaPresent;

   private ModCompatibility() {
   }

   /**
    * Disables features that conflict with Angelica or add unnecessary overhead alongside it.
    */
   public static void applyAngelicaCompat(BugfixModSettings settings, Logger logger) {
      if (!isAngelicaPresent()) {
         return;
      }

      if (settings.mc18SkinSupport) {
         settings.mc18SkinSupport = false;
         logger.info("Angelica detected; disabling MC 1.8+ skin support (Ears)");
      }
   }

   public static boolean isAngelicaPresent() {
      if (angelicaPresent != null) {
         return angelicaPresent;
      }

      ClassLoader loader = ModCompatibility.class.getClassLoader();
      boolean found = loader.getResource("com/gtnewhorizons/angelica/loading/AngelicaTweaker.class") != null;

      if (!found && Launch.blackboard != null) {
         found = Boolean.TRUE.equals(Launch.blackboard.get("angelica.rfbPluginLoaded"));
      }

      angelicaPresent = found;
      return found;
   }
}
