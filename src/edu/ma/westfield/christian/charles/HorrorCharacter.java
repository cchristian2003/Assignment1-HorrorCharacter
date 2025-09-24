package edu.ma.westfield.christian.charles;

public abstract class HorrorCharacter
{
    private String name;
    private int health;
    private Vulnerability[] vulnerabilities;

    public HorrorCharacter(String name, int health, Vulnerability[] vulnerabilities)
    {
        this.name = name;
        this.health = health;
        this.vulnerabilities = vulnerabilities;
    }


    void attack(){}

    void flee(){}

    public Vulnerability[] getVulnerabilities()
    {
        return vulnerabilities;
    }

    public String getName() {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public int getHealth()
    {
        return health;
    }

    public void setHealth(int health)
    {
        if(health > 0)
            this.health = health;
    }

    public void setVulnerabilities(Vulnerability[] vulnerabilities)
    {
        this.vulnerabilities = vulnerabilities;
    }
}
