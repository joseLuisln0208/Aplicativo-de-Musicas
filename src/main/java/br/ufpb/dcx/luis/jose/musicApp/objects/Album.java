package br.ufpb.dcx.luis.jose.musicApp.objects;

import java.util.ArrayList;
import java.util.List;

public class Album
{
    private String strNameOfTheAlbum;
    private List<Music> listMusicsOfTheAlbum;

    public Album(String strNameOfTheAlbum, List<Music> listMusicsOfTheAlbum)
    {
        this.strNameOfTheAlbum = strNameOfTheAlbum;
        this.listMusicsOfTheAlbum = listMusicsOfTheAlbum;
    }
    public Album(){ this(null, new ArrayList<Music>());}

    public String getStrNameOfTheAlbum()
    {
        return strNameOfTheAlbum;
    }

    public void setStrNameOfTheAlbum(String strNameOfTheAlbum)
    {
        this.strNameOfTheAlbum = strNameOfTheAlbum;
    }

    public List<Music> getListMusicsOfTheAlbum()
    {
        return listMusicsOfTheAlbum;
    }

    public void setListMusicsOfTheAlbum(List<Music> listMusicsOfTheAlbum)
    {
        this.listMusicsOfTheAlbum = listMusicsOfTheAlbum;
    }

    public void addMusic(Music music)
    {
        this.listMusicsOfTheAlbum.add(music);
    }
    public void removeMusic(int index)
    {
        this.listMusicsOfTheAlbum.remove(index);
    }

    public String toString()
    {
        return "Album{" +
                "strNameOfTheAlbum='" + strNameOfTheAlbum + '\'' +
                ", listMusicsOfTheAlbum=" + listMusicsOfTheAlbum +
                '}';
    }
}