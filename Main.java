 import java.util.Scanner;
 public class Main 
 {  
    /** Method to prompt & process input for the next command
      * @param prompt to display to user, asks for specific input
      * @return user's input command as a lowercase String
    */
    public static String getCommand(String prompt) 
    {
       System.out.println("\n▶︎▶︎▶︎ " + prompt);
       Scanner scan = new Scanner(System.in);
       String command = scan.nextLine().toLowerCase();
       scan.close();
       return command;
    } // END OF METHOD

    public static void main(String []args) 
    {
       System.out.println("Starting a new adventure...\n");
       String command = ""; // stores the user's choices
       System.out.println("Hello and welcome to my little story. \nI am so glad to have you! \n One little basic rule: all the words in caps ARE the directions, so use those to navigate. \nSome stories are much longer than others as well. \nEnjoy!");
       command = getCommand("Welcome to ___ park and nature preserve! We have a few diffrent jurnies for you, so first you can go to the FIELD, FOREST, or CAVE. I promise all will provide a fun time.");


       if (command.equals("field")){
         command = getCommand("You come across a big open field full of flowers. Colors of all flowers. Sunflowers, roses, tulips, wild flowes, and a small ponf with lilles. It brings a tear to your eye. Would you like to STAY and smell the roses, or go twords the small POND and take a closer look at that?");
         if (command.equals("stay")){
            command = getCommand("Not only do the colors of the flowers become more vibrant when up clode, but you descover new colors that are things of dreams. Bright blues, rideculus reads, perposterous purples, and glorious golds. While leying down you get closer to the small world and see bugs zooming around. BEES and BUTTERFLIES wiz above the flowers. Which one will you take a look at?");
            if (command.equals("butterflies")){
               System.out.println("Their wings beet with the pace of the world around you. Now looking into it's intricite wing patterns, you disapear into both the designs and colors. Falling into a deep understanding and apriciation for the world all seams to not matter. \nThe End");
            } else if (command.equals("bees")){
               System.out.println("You hear it's little buzz. All other sounds in the world fade to scielence as you listin and watch the little bug hop from flower to flower. Joy is now somthing that feels perninetly in your graps knowing that something so little and precois exists. \nThe End");
            }
         }
         } else if (command.equals("pond")){
            command.getcommand("The pond is filled with lillies and is crystal clear. You even see some fish swimming around at the bottom. They draw little figure eights too! When you're ready type CONTINUE");
            if (command.equals("continue")){
               command.getcommand("You heer honking behind. A group of baby geese are fallowing their mother. Another singular geese flys over the tree line and rests in the pind. They kick their little feet and occasinally stick their head under maybe looking for some food. You hear a voice in your head suddenly saying, \"Throw a stone at the geese. It will be funny.\" Now you can stay and WATCH or listin to the voice and THROW a rock");
               if (command.equals("watch")){
                  System.out.println("You made the right dessison. Not only that but for it I give you a bag of birdseed. You toss some into the pond and all the little duckings circle around it and have a tasty little treat. They all look so cute and fluffy. \nThe End");
               } else if (command.equals("throw")){
                  command.getcommand("Are you SURE?");
                  if (command.equals("sure")){
                     command.getcommand("Are you SURE??");
                     if (command.equals("sure")){
                        command.getcommand("Are you SURE???");
                        if (command.equals("sure")){
                           command.getcommand("Are you SURE????");
                           if (command.equals("sure")){
                              command.getcommand("Last chance \n Are you SURE?????");
                              if (command.equals("continue")){
                                 System.out.println("You pick up a rock and chuck it in the direction of the geese but miss and it plunks in the water. The geese look into your soul. They run over and start biting. At first it tickles, but it begins to hurt. Soon you are missing finger and limbs are irepurably damaged. You wake up in a cold sweat. It was all a dream....\nYou are still an awful person. And you got only 1 of 2 bad endings.");
                              }
                           }
                        }
                     }
                  }
               }
            }
         }else if (command.equals("forest")){
            command.getcommand("The path into the forest is the one you choose. The foliage is thick and it covers the paths in shadow. Still it is beufiful and calm. You hear the birds singing, the leaves blowing in the win. Wimsey is at an all time high. After walking a little you hear the rush of a river you CONTINUE to it.");
            if (command.equals("continue")){
               command.getcommand("A little brige crosses over the running river. The bridge creaks as you walk over, but in a way that reasures you it was built to last. At the middle of the bridge you look over and see some fish swiming around. Still your journey must go on. The path splits ahead. You can go up the river to a small CABIN or down the river to the BEACH.");
               if (command.equals("cabin")){
               System.out.println("Don't worry this is not a Hansle and Grettle story. You walk in and a person is sitting on a large chair holding a map that obcures her face. A fire is burining in the chimmine. You sit down in the chair beside theirs and stare into the fireplace. Then look over and see perchance Ms. Dinko! \nThe End");
               } else if (command.equals("beach")){
               command.getcommand("You step onto the beach and feel the soft sand under your feet. The salty ocean breaze fills your hair and smells fresh. You walk down the beach and come across a large rock, and climb on top. In the distance is a small pier. You can take a sit on the ROCK or take a further walk down to the DOCK.");
                  if (command.equals("peir")){
                     System.out.println("You walk off the beach and onto the old wook pier. much like the bridge it creaks with every step but with a little less cirtenty. At the end of the dock sists a small little boat. A postit sits on the stearing wheel. It says, \"Hop in, I make this just for you.\" You sail off into the water. The boat has a slight rock and the sky turns a light pink as the sun sets below the horizon. Soon stars emerge and fill the sky like a million dimonds. You lay on you back and enjoy the view. \n The End");
                  } else if (command.equals("rock")){
                     System.out.println("You don't need to go any farther. The rock is welcoming. You sit down and watch the waves crash against the rocks and the sand. You see a small dark spot on the horizin and it moves closer. They leap from the water, indeed they are a pod of whales. A pair of benolulors washes up on sure and you watch them froclic and blow water until they swim off.");
                  }
               }
            }
         } else if (command.equals("cave")){
            command.getcommand("You condinuaslly decend further and further into the cave, and it slowly becomes colder. The air is a little damp, but not uncomfurable. Good on you for bringing a cool sweatshit. Every once in a while you take a rest on a rock and look at the intricate cave details like stilagtites. At a certain point the cave branches off. In one direction you see gliming CRYSTALS, and down the other you hear SNORING. Which way will you choose?");
            if (command.equals("crystals")){
               System.out.println("As you step down the path crystals illuminate every angle. Brights blues, radiant reds, and perculiar purples. There is a small holl in the sceling that lets in a drop of light and illimunated the entire room with glowing radience. You are innamered by the crystals and have never seen anything so beutiful in your entire life.");
            } else if (command.equals("snoring")) {
               command.getcommand("Decending down the path sits a large black bear. He is curled up on the floor and next to him are some fish bones. Now this bear is quite fluffy though. It is worth givng her a HUG or should you RUN?");
               if (command.equals("hug")){
                  System.out.println("People may conciter this dangerous you know, still you give this beufiful bear a warm embrace. One might call it a brear hug. :D The bear wakes up and hugs you back and licks your face until you are all slobbery. You fall asleep with your new best friend. \nThe End");
               } else if (command.equals("run")){
                  System.out.println("Danger, danger, danger. You spritn away back to the entrence, buy maybe made a wrong turn. The surroundings are stange and unformilliar. Now is that a man on the other side of the room? He is holding a clipboard and speeks to you. \nI am the cave inspector. \nWhere am I \nI don't know I am just an inspector \nYou die alone in the cave with no company. \nYou got one of two bad endings congrats!");
               }
            }
         }
    } // END OF MAIN METHOD


 } // END OF CLASS