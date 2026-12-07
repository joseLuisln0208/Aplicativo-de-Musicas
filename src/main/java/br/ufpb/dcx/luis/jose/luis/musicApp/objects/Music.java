package br.ufpb.dcx.luis.jose.luis.musicApp.objects;

public class Music
{
    private String strNameOfTheMusic;

    public Music(String strNameOfTheMusic)
    {
        this.strNameOfTheMusic = strNameOfTheMusic;
    }
    public Music(){ this(null);}

    public String getStrNameOfTheMusic()
    {
        return strNameOfTheMusic;
    }

    public void setStrNameOfTheMusic(String strNameOfTheMusic)
    {
        this.strNameOfTheMusic = strNameOfTheMusic;
    }

    public String toString()
    {
        return "Music{" +
                "strNameOfTheMusic='" + strNameOfTheMusic + '\'' +
                '}';
    }
}