package edu.ma.westfield.christian.charles;

public class Zombie extends HorrorCharacter
{
    public Zombie(String name, int health)
    {
        super(name, health, new Vulnerability[]{
            Vulnerability.FIRE,
            Vulnerability.HOLY_LIGHT
    });
    }

    @Override
    public void attack()
    {
        System.out.println(super.getName() + " chomps the flesh off of your arm!");
    }

    @Override
    public void flee()
    {
        System.out.println(super.getName() + " got scared and limped away!");
    }
}
