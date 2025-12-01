enum Season
{
    Summer, Winter, Rainy, Spring, Autumn;
}
public class Seasons
{
    public static void main(String [] args)
    {
        for(Season s : Season.values())
        {
            System.out.println(s);
        }
    }
}