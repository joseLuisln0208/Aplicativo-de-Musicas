package br.ufpb.dcx.luis.jose.luis.musicApp.mainSystem;
import br.ufpb.dcx.luis.jose.luis.musicApp.objects.*;

import javax.swing.*;
import javax.swing.plaf.basic.BasicLookAndFeel;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MusicApp
{
    static String strMainMenu = "=== APP DE MÚSICAS ===\n\n"
            + "1 - Cadastrar\n"
            + "2 - Pesquisar\n"
            + "3 - Remover\n"
            + "4 - Salvar\n"
            + "5 - Sair\n\n"
            + "Escolha uma opção:";

    static String strSearchMenu = "=== APP DE MÚSICAS ===\n\n"
            + "1 - Banda\n"
            + "2 - Album\n"
            + "3 - Música\n"
            + "4 - Sair\n\n"
            + "Escolha uma opção:";
    static String strSearchMenuBanda ="=== APP DE MÚSICAS ===\n\n"
            + "Digite aqui o nome da Banda\n\n"
            + "Escolha uma opção:";
    static String strSearchMenuAlbum ="=== APP DE MÚSICAS ===\n\n"
            + "Digite aqui o nome do ÁLbum\n\n"
            + "Escolha uma opção:";
    static String strSearchMenuMusic ="=== APP DE MÚSICAS ===\n\n"
            + "Digite aqui o nome da Música"
            + "Escolha uma opção:";

    static String strNotSavedMenu = "=== APP DE MÚSICAS ===\n\n"
            + "1 - Salvar Antes de Sair\n"
            + "2 - Não Salvar Antes de Sair\n\n"
            + "Escolha uma opção:";
   //commit
    static List<Band> listOfTheBands;
    static String strFilePath = "src/main/java/br/ufpb/dcx/luis/jose/luis/musicApp/mainSystem/DATA.txt";
    static boolean boolIsSaved = false;
    public static void main(String[] args)
    {
        listOfTheBands = loadDataFromFile(strFilePath);

        boolean running = true;
        while (running) {

            int numOptionChosed = Integer.parseInt(JOptionPane.showInputDialog(null, strMainMenu, "Menu Principal", JOptionPane.QUESTION_MESSAGE));

            switch (numOptionChosed)
            {
                case 1:

                    break;

                case 2:
                    searchOption();
                    break;

                case 3:
                    break;

                case 4:
                    saveDataToFile(strFilePath, listOfTheBands);
                    boolIsSaved = true;
                    break;

                case 5:
                    if(boolIsSaved)
                    {
                        JOptionPane.showMessageDialog(null,"ATÉ A PRÓXIMA!!!");
                        running = false;
                    }
                    else
                    {
                        int numOptionChosedCase5 = Integer.parseInt(JOptionPane.showInputDialog(null, strNotSavedMenu, "Menu Salvar e Sair", JOptionPane.QUESTION_MESSAGE));
                        if(numOptionChosedCase5 == 1)
                        {
                            saveDataToFile(strFilePath, listOfTheBands);
                        }
                        JOptionPane.showMessageDialog(null,"ATÉ A PRÓXIMA!!!");
                        running = false;
                    }
                    break;
            }

        }
    }

    public static void searchOption()
    {
        int numOptionChosed = Integer.parseInt(JOptionPane.showInputDialog(null, strSearchMenu, "Menu De Pesquisa", JOptionPane.QUESTION_MESSAGE));

        switch (numOptionChosed)
        {
            case 1:
                String[] arrayCodedListBand = codingTheList(listOfTheBands);
                int[] arrayOfFoundsInSearchBand = searchIdsWithString(JOptionPane.showInputDialog(null, strSearchMenuBanda, "Menu De Pesquisa", JOptionPane.QUESTION_MESSAGE), arrayCodedListBand);

                if(arrayOfFoundsInSearchBand.length > 0)
                {
                    String strToShowInScreen = "BANDAS ENCONTRADAS:\n\n";
                    for(int Id : arrayOfFoundsInSearchBand)
                    {
                        strToShowInScreen += (listOfTheBands.get(Id).getStrNameOfTheBand()) + "\n";
                    }
                    strToShowInScreen += "\n\n";

                    JOptionPane.showMessageDialog(null, strToShowInScreen);
                }
                else
                {
                    String strToShowInScreen = "NENHUMA BANDA ENCONTRADA!!!\n";

                    JOptionPane.showMessageDialog(null, strToShowInScreen);
                }
                break;

            case 2:
                String[] arrayCodedListBandForAlbum = codingTheList(listOfTheBands);
                int[] arrayOfFoundsInSearchBandForAlbum = searchIdsWithString(JOptionPane.showInputDialog(null, strSearchMenuBanda, "Menu De Pesquisa", JOptionPane.QUESTION_MESSAGE), arrayCodedListBandForAlbum);
                int IdOfBandForAlbum = -1;
                if(arrayOfFoundsInSearchBandForAlbum.length == 1)
                {
                    IdOfBandForAlbum = arrayOfFoundsInSearchBandForAlbum[0];

                    String[] arrayCodedListAlbum = codingTheList(listOfTheBands.get(IdOfBandForAlbum).getListAlbunsOfTheBand());
                    int[] arrayOfFoundsInSearchAlbum = searchIdsWithString(JOptionPane.showInputDialog(null, strSearchMenuAlbum, "Menu De Pesquisa", JOptionPane.QUESTION_MESSAGE), arrayCodedListAlbum);

                    if(arrayOfFoundsInSearchAlbum.length > 0)
                    {
                        String strToShowInScreen = "ÁLBUNS ENCONTRADAS:\n\n";
                        for(int Id : arrayOfFoundsInSearchAlbum)
                        {
                            strToShowInScreen += (listOfTheBands.get(IdOfBandForAlbum).getListAlbunsOfTheBand().get(Id).getStrNameOfTheAlbum()) + "\n";
                        }
                        strToShowInScreen += "\n";

                        JOptionPane.showMessageDialog(null, strToShowInScreen);
                    }
                    else
                    {
                        String strToShowInScreen = "NENHUMA BANDA ENCONTRADA!!!\n";

                        JOptionPane.showMessageDialog(null, strToShowInScreen);
                    }
                }
                else if(arrayCodedListBandForAlbum.length > 0)
                {
                    String strToShowInScreenForBanda = "Qual dessas bandas é a que você quer?\n\n";
                    for(int Id = 0; Id < arrayOfFoundsInSearchBandForAlbum.length; Id++)
                    {
                        strToShowInScreenForBanda += Integer.toString(Id + 1) + " - " + listOfTheBands.get(arrayOfFoundsInSearchBandForAlbum[Id]).getStrNameOfTheBand() + "\n";
                    }
                    strToShowInScreenForBanda += "\n";
                    int OptionChosedInBands = Integer.parseInt(JOptionPane.showInputDialog(null, strToShowInScreenForBanda, "Menu De Pesquisa", JOptionPane.QUESTION_MESSAGE)) - 1;
                    IdOfBandForAlbum = arrayOfFoundsInSearchBandForAlbum[OptionChosedInBands];

                    String[] arrayCodedListAlbum = codingTheList(listOfTheBands.get(IdOfBandForAlbum).getListAlbunsOfTheBand());
                    int[] arrayOfFoundsInSearchAlbum = searchIdsWithString(JOptionPane.showInputDialog(null, strSearchMenuAlbum, "Menu De Pesquisa", JOptionPane.QUESTION_MESSAGE), arrayCodedListAlbum);

                    if(arrayOfFoundsInSearchAlbum.length > 0)
                    {
                        String strToShowInScreen = "ÁLBUNS ENCONTRADAS:\n\n";
                        for(int Id : arrayOfFoundsInSearchAlbum)
                        {
                            strToShowInScreen += (listOfTheBands.get(IdOfBandForAlbum).getListAlbunsOfTheBand().get(Id).getStrNameOfTheAlbum()) + "\n";
                        }
                        strToShowInScreen += "\n";

                        JOptionPane.showMessageDialog(null, strToShowInScreen);
                    }
                    else
                    {
                        String strToShowInScreen = "NENHUMA BANDA ENCONTRADA!!!\n";

                        JOptionPane.showMessageDialog(null, strToShowInScreen);
                    }
                }



                break;

            case 3:
                break;

        }
    }

    public static String[] codingTheList(List<?> listToCode)
    {
        String[] listToCodeReturn = new String[listToCode.size()];
        for(int i = 0; i < listToCode.size(); i++)
        {
            Object item = listToCode.get(i);
            String strName = "";

            if (item instanceof Band band)
            {
                strName = band.getStrNameOfTheBand();
            }
            else if (item instanceof Album album)
            {
                strName = album.getStrNameOfTheAlbum();
            }
            else if (item instanceof Music music)
            {
                strName = music.getStrNameOfTheMusic();
            }
            listToCodeReturn[i] = Integer.toString(i) + ";" + strName;
        }

        return listToCodeReturn;
    }

    public static List<Band> loadDataFromFile(String strFilePath)
    {
        List<Band> listReadBands = new ArrayList<>();
        Band currentBand = null;
        Album currentAlbum = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(strFilePath)))
        {
            String strLine;
            while ((strLine = reader.readLine()) != null)
            {
                strLine = strLine.trim();
                if (strLine.isEmpty())
                {
                    continue;
                }

                if (strLine.startsWith("BAND:"))
                {
                    String strBandName = strLine.substring("BAND:".length()).trim();
                    currentBand = new Band(strBandName, new ArrayList<>());
                    listReadBands.add(currentBand);
                    currentAlbum = null;

                }
                else if (strLine.startsWith("ALBUM:"))
                {
                    if (currentBand != null)
                    {
                        String strAlbumName = strLine.substring("ALBUM:".length()).trim();
                        currentAlbum = new Album(strAlbumName, new ArrayList<>());
                        currentBand.addAlbum(currentAlbum);
                    }

                }
                else if (strLine.startsWith("MUSIC:"))
                {
                    if (currentAlbum != null)
                    {
                        String strMusicName = strLine.substring("MUSIC:".length()).trim();
                        Music music = new Music(strMusicName);
                        currentAlbum.addMusic(music);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }

        return listReadBands;
    }

    public static void saveDataToFile(String strFilePath, List<Band> listBandsToSave)
    {
        if (listBandsToSave == null)
        {
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(strFilePath)))
        {
            for (Band band : listBandsToSave)
            {
                if (band == null)
                {
                    continue;
                }
                writer.write("BAND:" + band.getStrNameOfTheBand());
                writer.newLine();

                if (band.getListAlbunsOfTheBand() != null)
                {
                    for (Album album : band.getListAlbunsOfTheBand())
                    {
                        if (album == null)
                        {
                            continue;
                        }
                        writer.write("ALBUM:" + album.getStrNameOfTheAlbum());
                        writer.newLine();

                        if (album.getListMusicsOfTheAlbum() != null)
                        {
                            for (Music music : album.getListMusicsOfTheAlbum())
                            {
                                if (music == null)
                                {
                                    continue;
                                }
                                writer.write("MUSIC:" + music.getStrNameOfTheMusic());
                                writer.newLine();
                            }
                        }
                    }
                }
            }
        } catch (IOException e)
        {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }

    public static int[] searchIdsWithString(String strNameToSearch, String[] listToSearchFrom)
    {
        List<Integer> listNumIdsFound = new ArrayList<>();
        String[] arrayStrSeparetedStringsToSearch = strNameToSearch.trim().split("\\s+");

        for(String strIdAndName : listToSearchFrom)
        {
            String[] arrayStrIdWithName = strIdAndName.split(";", 2);
            int numId = Integer.parseInt(arrayStrIdWithName[0]);
            String[] arrayStrName = arrayStrIdWithName[1].trim().split("\\s+");

            if(arrayStrName[0].toUpperCase().equals(arrayStrSeparetedStringsToSearch[0].toUpperCase()))
            {
                int numLastIndexFoundInList = 1;
                int numFound = 1;
                for(int i = 1; i < arrayStrName.length; i++)
                {
                    for(int j = numLastIndexFoundInList;j < arrayStrSeparetedStringsToSearch.length; j++)
                    {
                        if(arrayStrName[i].toUpperCase().equals(arrayStrSeparetedStringsToSearch[j].toUpperCase()))
                        {
                            numLastIndexFoundInList = j++;
                            numFound++;
                            break;
                        }
                    }
                }
                if(numFound == arrayStrSeparetedStringsToSearch.length)
                {
                    listNumIdsFound.add(numId);
                }
            }
        }
        int[] arrayNumToReturn = new int[listNumIdsFound.size()];
        for(int i = 0; i < listNumIdsFound.size(); i++)
        {
            arrayNumToReturn[i] = listNumIdsFound.get(i);
        }

        return arrayNumToReturn;
    }
}