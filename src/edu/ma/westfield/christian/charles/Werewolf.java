package edu.ma.westfield.christian.charles;

public class Werewolf extends HorrorCharacter
{
    public Werewolf(String name, int health)
    {
        super(name, health, new Vulnerability[]{
            Vulnerability.SILVER,
            Vulnerability.WOLFSBANE
    });
    }

    @Override
    public void attack()
    {
        System.out.println(super.getName() + " swipes at you with it's claws!");
    }

    @Override
    public void flee()
    {
        System.out.println(super.getName() + " got on all fours and scurried away!");
    }
}