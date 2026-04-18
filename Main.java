/**
 * This class displays the intro and handles initial choice/request
 */

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        Scanner scanner = new Scanner(System.in);
        Game game = new Game();

        System.out.println("""
                  _      _      _      _      _      _      _      _      _      _  \s
                        _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_\s
                       (_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)
                        (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)\s
                          _                                                              _  \s
                        _( )_ ,--.   ,--.,--.         ,--.                  ,--.       _( )_\s
                       (_ o _) \\  `.'  / `--',--.--.,-'  '-.,--.,--. ,--,--.|  |      (_ o _)
                        (_,_)   \\     /  ,--.|  .--''-.  .-'|  ||  |' ,-.  ||  |       (_,_)\s
                          _      \\   /   |  ||  |     |  |  '  ''  '\\ '-'  ||  |         _  \s
                        _( )_     `-'    `--'`--'     `--'   `----'  `--`--'`--'       _( )_\s
                       (_ o _),------.          ,--.      ,---.  ,--.                 (_ o _)
                        (_,_) |  .--. ' ,---. ,-'  '-.   '   .-' `--',--,--,--. ,---.  (_,_)\s
                          _   |  '--' || .-. :'-.  .-'   `.  `-. ,--.|        |(  .-'    _  \s
                        _( )_ |  | --' \\   --.  |  |     .-'    ||  ||  |  |  |.-'  `) _( )_\s
                       (_ o _)`--'      `----'  `--'     `-----' `--'`--`--`--'`----' (_ o _)
                        (_,_)                                                          (_,_)\s
                          _      _      _      _      _      _      _      _      _      _  \s
                        _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_  _( )_\s
                       (_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)(_ o _)
                        (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)  (_,_)\s
                
                

                1. New Game
                2. Load Game
                Choose an option:
                """);

        int choice = getValidInput(scanner);

        if (choice == 1) {
            game.startNewGame();
        } else if (choice == 2) {
            game.loadGame();
        } else {
            System.out.println("Invalid input. Exiting game...");
        }

        scanner.close();
    }

    private static int getValidInput(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number:");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
