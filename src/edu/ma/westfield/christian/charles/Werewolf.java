package edu.ma.westfield.christian.charles;

public class Werewolf extends HorrorCharacter implements Transformable
{
    private boolean transformed = false;

    public Werewolf(String name, int health)
    {
        super(name, health, new Vulnerability[]{
            Vulnerability.SILVER,
            Vulnerability.WOLFSBANE
    });
    }

    @Override
    public void transform()
    {
        System.out.println(super.getName() + " transforms into an Alpha Werewolf and doubles it's health!");
        super.setHealth(super.getHealth() * 2);
        transformed = true;
    }

    @Override
    public void attack()
    {
        if(transformed)
            System.out.println(super.getName() + " impales you with it's ginormous claws!");
        else
            System.out.println(super.getName() + " swipes at you with it's claws!");
    }

    @Override
    public void flee()
    {
        System.out.println(super.getName() + " got on all fours and scurried away!");
    }
}