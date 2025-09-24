package edu.ma.westfield.christian.charles;

public class Vampire extends HorrorCharacter
{
    public Vampire(String name, int health)
    {
        super(name, health, new Vulnerability[]{
            Vulnerability.GARLIC,
            Vulnerability.SUNLIGHT
    });
    }

    @Override
    public void attack()
    {
        System.out.println(super.getName() + " bites your neck, draining your blood!!");
    }

    @Override
    public void flee()
    {
        System.out.println(super.getName() + " turned into a bat and flew away!");
    }
}