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
            //story
            if (command.equals("continue")){
               //story
               if (command.equals("watch")){
                  //end
               } else if (command.equals("throw")){
                  //story
                  if (command.equals("sure")){
                     //story
                     if (command.equals("sure")){
                        //story
                        if (command.equals("sure")){
                           //last chance
                           if (command.equals("sure")){
                              //story
                              if (command.equals("continue")){
                                 //end
                              }
                           }
                        }
                     }
                  }
               }
            }
         }else if (command.equals("forest")){
            //insert story
            if (command.equals("continue")){
               //story
               if (command.equals("cabin")){
               //end
               } else if (command.equals("beach")){
               //story
                  if (command.equals("peir")){
                     //end
                  } else if (command.equals("rock")){
                     //end
                  }
               }
            }
         } else if (command.equals("cave")){
            //insert story
            if (command.equals("crystals")){
               //end
            } else if (command.equals("snoring")) {
               if (command.equals("hug")){
                  //end
               } else if (command.equals("run")){
                  //end
               }
            }
         }
    } // END OF MAIN METHOD


 } // END OF CLASS