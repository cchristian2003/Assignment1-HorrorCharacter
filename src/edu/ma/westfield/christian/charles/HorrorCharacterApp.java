package edu.ma.westfield.christian.charles;

import java.util.ArrayList;

/**
 * Demonstrates the functionality of each HorrorCharacter subclass by showcasing
 * method overriding, polymorphism and implementation of interfacing
 */
public class HorrorCharacterApp
{
    public static void main(String[] args)
    {
        Zombie z1 = new Zombie("Rick Grimes", 20);
        Vampire v1 = new Vampire("Count Dracula", 30);
        Vampire v2 = new Vampire("Vlad", 20);
        Werewolf w1 = new Werewolf("Bobby", 40);
        Werewolf w2 = new Werewolf("Timmy", 30);

        ArrayList<Transformable> transformables = new ArrayList<>();
        transformables.add(v2);
        transformables.add(w2);

        ArrayList<HorrorCharacter> monsters = new ArrayList<>();
        monsters.add(z1);
        monsters.add(v1);
        monsters.add(v2);
        monsters.add(w1);
        monsters.add(w2);

        for(Transformable t : transformables)
        {
            t.transform();
        }

        for(HorrorCharacter m : monsters)
        {
            m.attack();
            m.flee();
        }
    }
}
