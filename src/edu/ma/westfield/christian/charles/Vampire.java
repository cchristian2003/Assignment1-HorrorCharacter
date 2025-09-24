package edu.ma.westfield.christian.charles;

public class Vampire extends HorrorCharacter implements Transformable
{
    private boolean transformed = false;

    public Vampire(String name, int health)
    {
        super(name, health, new Vulnerability[]{
            Vulnerability.GARLIC,
            Vulnerability.SUNLIGHT
    });
    }

    @Override
    public void transform()
    {
        System.out.println(super.getName() + " transforms into a King Vampire and doubles it's health!");
        super.setHealth(super.getHealth() * 2);
        transformed = true;
    }

    @Override
    public void attack()
    {
        if(transformed)
            System.out.println(super.getName() + " lunges at you, sucking every vessel in your body dry of blood!");
        else
            System.out.println(super.getName() + " bites your neck, draining your blood!!");
    }

    @Override
    public void flee()
    {
        System.out.println(super.getName() + " turned into a bat and flew away!");
    }
}