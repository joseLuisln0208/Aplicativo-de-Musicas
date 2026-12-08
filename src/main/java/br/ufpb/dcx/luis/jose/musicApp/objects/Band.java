package br.ufpb.dcx.luis.jose.musicApp.objects;

import java.util.ArrayList;
import java.util.List;

public class Band
{
    private String strNameOfTHeBand;
    private List<Album> listAlbunsOfTheBand;

    public Band(String strNameOfTHeBand, List<Album> listAlbunsOfTheBand)
    {
        this.strNameOfTHeBand = strNameOfTHeBand;
        this.listAlbunsOfTheBand = listAlbunsOfTheBand;
    }
    public Band(){ this(null, new ArrayList<Album>());}

    public String getStrNameOfTheBand()
    {
        return this.strNameOfTHeBand;
    }

    public void setStrNameOfTHeBand(String strNameOfTHeBand)
    {
        this.strNameOfTHeBand = strNameOfTHeBand;
    }

    public List<Album> getListAlbunsOfTheBand()
    {
        return listAlbunsOfTheBand;
    }

    public void setListAlbunsOfTheBand(List<Album> listAlbunsOfTheBand)
    {
        this.listAlbunsOfTheBand = listAlbunsOfTheBand;
    }

    public void addAlbum(Album album)
    {
        this.listAlbunsOfTheBand.add(album);

    }

    public void removeAlbum(int index)
    {
        this.listAlbunsOfTheBand.remove(index);
    }

    public String toString()
    {
        return "Band{" +
                "strNameOfTHeBand='" + strNameOfTHeBand + '\'' +
                ", listAlbunsOfTheBand=" + listAlbunsOfTheBand +
                '}';
    }
}