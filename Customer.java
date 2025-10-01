
public class Customer
{
    private String name;
    private int geld;
    
    public Customer (String name, int geld)
    {
        setName(name);
        setGeld(geld);
    }
    public Customer ()
    {
        setName ("Max Mustermann");
        setGeld (1000);
    }
    
    public String getName ()
    {
        return name;
    }
    public int getGelg ()
    {
        return geld;
    }
    
    public void setName (String name)
    {
        this.name=name;
    }
    public void setGeld (int geld)
    {
        this.geld=geld;
    }
    /* 
    public void printCustomer()
    {
        System.out.println (name+": "+geld+"EUR - hat genug Geld");
    }
    */
    public void printCustomer()
    {
       if  (geld>0)
            {
                System.out.println (name+": "+geld+"EUR - hat genug Geld");
            }
        else
            {
                System.out.println (name+": "+geld+"EUR - hat kein Geld");
            }
    }
    
    public String getVorname ()
    {
        int pos;
        String vorname;
        
        pos = name.indexOf(" ");
        vorname = name.substring (0,pos);
        
        return vorname;
    }
    public String getNachname()
    {
        int pos;
        String nachname;
        
        pos =name.indexOf(" ");
        nachname=name.substring(pos+1);
        
        return nachname;
    }
    public String getNachVorname()
    {
        int pos;
        String nachVorname;
        
        pos=name.indexOf(" ");
        nachVorname=name. substring(pos+1)+" "+name.substring(0,pos);
        
        return nachVorname;
    }
    
}