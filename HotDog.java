
/**
 * Generates a menu containing every possible hot dog combination.
 *
 * @author Gloria Miller
 */
public class HotDog {

   /**
    * Prints every possible combination of hot dog toppings and its price.
    *
    * @return the total number of hot dog combinations
    */
   public long printMenu() {

      // Store the names of the available toppings.
      String[] toppings = {
         "Ketchup",
         "Mustard",
         "Chopped Onions",
         "Tomato Wedge",
         "Sweet Relish",
         "Sport Peppers",
         "Sauerkraut"
      };

      // Store the prices of the toppings in cents.
      int[] prices = {15, 17, 20, 25, 30, 35, 45};

      // Create an array to track which toppings are selected.
      boolean[] selected = new boolean[toppings.length];

      // Start counting the combinations at zero.
      long count = 0;

      // Generate combinations with zero through seven toppings.
      for (int i = 0; i <= toppings.length; i++) {

         // Print every combination with the current number of toppings.
         count = printCombinations(toppings, prices, selected,
               0, 0, i, count);
      }

      // Return the total number of combinations printed.
      return count;
   }

   /**
    * Recursively generates and prints combinations of toppings.
    *
    * @param toppings the names of the available toppings
    * @param prices the prices of the available toppings
    * @param selected tracks which toppings are selected
    * @param start the next topping position to check
    * @param selectedCount the number of toppings currently selected
    * @param targetCount the number of toppings wanted in the combination
    * @param count the current combination number
    * @return the updated number of combinations printed
    */
   private long printCombinations(String[] toppings, int[] prices,
         boolean[] selected, int start, int selectedCount,
         int targetCount, long count) {

      // Print the combination when the target number of toppings is reached.
      if (selectedCount == targetCount) {

         // Start with the base price and the plain hot dog description.
         int totalPrice = 99;
         String description = "Dog in Bun";

         // Add the names and prices of the selected toppings.
         for (int i = 0; i < toppings.length; i++) {

            // Check whether the current topping was selected.
            if (selected[i]) {

               // Add the topping name to the description.
               description += (description.equals("Dog in Bun")
                     ? " with " : ", ") + toppings[i];

               // Add the topping price to the total.
               totalPrice += prices[i];
            }
         }

         // Print the combination number, description, and price.
         System.out.printf("%3d %-75s $%d.%02d%n",
               count, description, totalPrice / 100, totalPrice % 100);

         // Return the next combination number.
         return count + 1;
      }

      // Try each remaining topping that can fit in the combination.
      for (int i = start;
            i <= toppings.length - (targetCount - selectedCount); i++) {

         // Mark the current topping as selected.
         selected[i] = true;

         // Generate combinations using the remaining toppings.
         count = printCombinations(toppings, prices, selected,
               i + 1, selectedCount + 1, targetCount, count);

         // Unselect the topping before trying another combination.
         selected[i] = false;
      }

      // Return the updated combination count.
      return count;
   }

   /**
    * Runs the hot dog menu program.
    *
    * @param args command-line arguments
    */
   public static void main(String[] args) {

      // Create a HotDog object.
      HotDog obj = new HotDog();

      // Generate the menu and store the number of combinations.
      long count = obj.printMenu();

      // Verify that all 128 combinations were generated.
      assert count == 128;
   }
}
