package br.ufpb.dcx.luis.jose.musicApp.mainSystem;

import br.ufpb.dcx.luis.jose.musicApp.objects.*;
import br.ufpb.dcx.luis.jose.musicApp.exceptionObjects.*;

import javax.swing.*;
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

    static String strRegisterMenu = "=== APP DE MÚSICAS ===\n\n"
            + "1 - Banda\n"
            + "2 - Álbum\n"
            + "3 - Música\n"
            + "4 - Sair\n\n"
            + "Escolha uma opção:";

    static String strSearchMenu = "=== APP DE MÚSICAS ===\n\n"
            + "1 - Banda\n"
            + "2 - Álbum\n"
            + "3 - Música\n"
            + "4 - Sair\n\n"
            + "Escolha uma opção:";

    static String strRemoveMenu = "=== APP DE MÚSICAS ===\n\n"
            + "1 - Banda\n"
            + "2 - Álbum\n"
            + "3 - Música\n"
            + "4 - Sair\n\n"
            + "Escolha uma opção:";

    static String strSearchMenuBanda = "=== APP DE MÚSICAS ===\n\n"
            + "Digite aqui o nome da Banda\n\n"
            + "Escolha uma opção:";

    static String strSearchMenuAlbum = "=== APP DE MÚSICAS ===\n\n"
            + "Digite aqui o nome do Álbum\n\n"
            + "Escolha uma opção:";

    static String strSearchMenuMusic = "=== APP DE MÚSICAS ===\n\n"
            + "Digite aqui o nome da Música\n\n"
            + "Escolha uma opção:";

    static String strNotSavedMenu = "=== APP DE MÚSICAS ===\n\n"
            + "1 - Salvar Antes de Sair\n"
            + "2 - Não Salvar Antes de Sair\n\n"
            + "Escolha uma opção:";

    static List<Band> listOfTheBands;
    static String strFilePath = "src/main/java/br/ufpb/dcx/luis/jose/musicApp/mainSystem/DATA.txt";
    static boolean boolIsSaved = true;

    public static void main(String[] args)
    {
        listOfTheBands = new ArrayList<>();
        try
        {
            listOfTheBands = loadDataFromFile(strFilePath);
        }
        catch (IOException e)
        {
            showErrorMessage("Erro ao ler o arquivo: " + e.getMessage());
        }

        boolean running = true;
        while (running)
        {
            try
            {
                int numOptionChosed = readIntOption(strMainMenu, "Menu Principal", 1, 5);

                switch (numOptionChosed)
                {
                    case 1:
                        registerOption();
                        break;

                    case 2:
                        searchOption();
                        break;

                    case 3:
                        removeOption();
                        break;

                    case 4:
                        saveDataToFile(strFilePath, listOfTheBands);
                        boolIsSaved = true;
                        break;

                    case 5:
                        if (!boolIsSaved)
                        {
                            int numOptionChosedCase5 = readIntOption(strNotSavedMenu, "Menu Salvar e Sair", 1, 2);
                            if (numOptionChosedCase5 == 1)
                            {
                                saveDataToFile(strFilePath, listOfTheBands);
                            }
                        }
                        showMessage("ATÉ A PRÓXIMA!!!");
                        running = false;
                        break;
                }
            }
            catch (InvalidInputException e)
            {
                showErrorMessage(e.getMessage());
            }
            catch (IOException e)
            {
                showErrorMessage("Erro ao salvar o arquivo: " + e.getMessage());
            }
        }
    }

    public static void registerOption() throws InvalidInputException
    {
        int numOptionChosed = readIntOption(strRegisterMenu, "Menu De Cadastro", 1, 4);

        switch (numOptionChosed)
        {
            case 1:
                String strNewBandName = readTextInput("Digite o nome da nova Banda:", "Cadastrar Banda");
                listOfTheBands.add(new Band(strNewBandName, new ArrayList<>()));
                boolIsSaved = false;
                showMessage("BANDA CADASTRADA COM SUCESSO!!!");
                break;

            case 2:
                int idBandForAlbum = searchAndSelectBand("Menu De Cadastro", "Qual dessas bandas é a que você quer?");
                if (idBandForAlbum == -1) break;

                String strNewAlbumName = readTextInput("Digite o nome do novo Álbum:", "Cadastrar Álbum");
                listOfTheBands.get(idBandForAlbum).addAlbum(new Album(strNewAlbumName, new ArrayList<>()));
                boolIsSaved = false;
                showMessage("ÁLBUM CADASTRADO COM SUCESSO!!!");
                break;

            case 3:
                int idBandForMusic = searchAndSelectBand("Menu De Cadastro", "Qual dessas bandas é a que você quer?");
                if (idBandForMusic == -1) break;

                int idAlbumForMusic = searchAndSelectAlbum(idBandForMusic, "Menu De Cadastro", "Qual desses álbuns é o que você quer?");
                if (idAlbumForMusic == -1) break;

                String strNewMusicName = readTextInput("Digite o nome da nova Música:", "Cadastrar Música");
                getAlbum(idBandForMusic, idAlbumForMusic).addMusic(new Music(strNewMusicName));
                boolIsSaved = false;
                showMessage("MÚSICA CADASTRADA COM SUCESSO!!!");
                break;

            case 4:
                break;
        }
    }

    public static void searchOption() throws InvalidInputException
    {
        int numOptionChosed = readIntOption(strSearchMenu, "Menu De Pesquisa", 1, 4);

        switch (numOptionChosed)
        {
            case 1:
                int[] arrayFoundBands = searchInList(listOfTheBands, strSearchMenuBanda, "Menu De Pesquisa");
                showItemsByIds(listOfTheBands, arrayFoundBands, "BANDAS ENCONTRADAS:", "NENHUMA BANDA ENCONTRADA!!!");
                break;

            case 2:
                int idBandForAlbum = searchAndSelectBand("Menu De Pesquisa", "Qual dessas bandas é a que você quer?");
                if (idBandForAlbum == -1) break;

                List<Album> listAlbums = listOfTheBands.get(idBandForAlbum).getListAlbunsOfTheBand();
                int[] arrayFoundAlbums = searchInList(listAlbums, strSearchMenuAlbum, "Menu De Pesquisa");
                showItemsByIds(listAlbums, arrayFoundAlbums, "ÁLBUNS ENCONTRADOS:", "NENHUM ÁLBUM ENCONTRADO!!!");
                break;

            case 3:
                int idBandForMusic = searchAndSelectBand("Menu De Pesquisa", "Qual dessas bandas é a que você quer?");
                if (idBandForMusic == -1) break;

                int idAlbumForMusic = searchAndSelectAlbum(idBandForMusic, "Menu De Pesquisa", "Qual desses álbuns é o que você quer?");
                if (idAlbumForMusic == -1) break;

                List<Music> listMusics = getAlbum(idBandForMusic, idAlbumForMusic).getListMusicsOfTheAlbum();
                showItemsByIds(listMusics, createSequentialIds(listMusics.size()), "MÚSICAS DO ÁLBUM:", "NENHUMA MÚSICA ENCONTRADA!!!");
                break;

            case 4:
                break;
        }
    }

    public static void removeOption() throws InvalidInputException
    {
        int numOptionChosed = readIntOption(strRemoveMenu, "Menu De Remoção", 1, 4);

        switch (numOptionChosed)
        {
            case 1:
                int idBand = searchAndSelectBand("Menu De Remoção", "Qual dessas bandas você deseja remover?");
                if (idBand == -1) break;

                if (confirmRemoval("a banda", listOfTheBands.get(idBand).getStrNameOfTheBand()))
                {
                    listOfTheBands.remove(idBand);
                    boolIsSaved = false;
                    showMessage("BANDA REMOVIDA COM SUCESSO!!!");
                }
                break;

            case 2:
                int idBandForAlbum = searchAndSelectBand("Menu De Remoção", "Qual dessas bandas é a que você quer?");
                if (idBandForAlbum == -1) break;

                int idAlbum = searchAndSelectAlbum(idBandForAlbum, "Menu De Remoção", "Qual desses álbuns você deseja remover?");
                if (idAlbum == -1) break;

                if (confirmRemoval("o álbum", getAlbum(idBandForAlbum, idAlbum).getStrNameOfTheAlbum()))
                {
                    listOfTheBands.get(idBandForAlbum).removeAlbum(idAlbum);
                    boolIsSaved = false;
                    showMessage("ÁLBUM REMOVIDO COM SUCESSO!!!");
                }
                break;

            case 3:
                int idBandForMusic = searchAndSelectBand("Menu De Remoção", "Qual dessas bandas é a que você quer?");
                if (idBandForMusic == -1) break;

                int idAlbumForMusic = searchAndSelectAlbum(idBandForMusic, "Menu De Remoção", "Qual desses álbuns é o que você quer?");
                if (idAlbumForMusic == -1) break;

                Album chosenAlbum = getAlbum(idBandForMusic, idAlbumForMusic);
                List<Music> listMusics = chosenAlbum.getListMusicsOfTheAlbum();

                if (listMusics.isEmpty())
                {
                    showMessage("NENHUMA MÚSICA ENCONTRADA!!!\n");
                    break;
                }

                int idMusic = chooseFromFoundIds(listMusics, createSequentialIds(listMusics.size()), "Menu De Remoção", "Qual dessas músicas você deseja remover?");
                if (confirmRemoval("a música", listMusics.get(idMusic).getStrNameOfTheMusic()))
                {
                    chosenAlbum.removeMusic(idMusic);
                    boolIsSaved = false;
                    showMessage("MÚSICA REMOVIDA COM SUCESSO!!!");
                }
                break;

            case 4:
                break;
        }
    }

    // ==================== MÉTODOS AUXILIARES ====================

    public static void showMessage(String strMessage)
    {
        JOptionPane.showMessageDialog(null, strMessage);
    }

    public static void showErrorMessage(String strMessage)
    {
        JOptionPane.showMessageDialog(null, strMessage, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static String readTextInput(String strMessage, String strTitle) throws InvalidInputException
    {
        String strInput = JOptionPane.showInputDialog(null, strMessage, strTitle, JOptionPane.QUESTION_MESSAGE);

        if (strInput == null)
        {
            throw new InvalidInputException("Operação cancelada pelo usuário.");
        }
        if (strInput.trim().isEmpty())
        {
            throw new InvalidInputException("Entrada inválida! O campo não pode ficar vazio.");
        }

        return strInput.trim();
    }

    public static int readIntOption(String strMessage, String strTitle, int minOption, int maxOption) throws InvalidInputException
    {
        String strInput = readTextInput(strMessage, strTitle);

        int numOption;
        try
        {
            numOption = Integer.parseInt(strInput);
        }
        catch (NumberFormatException e)
        {
            throw new InvalidInputException("Entrada inválida! Digite apenas números.");
        }

        if (numOption < minOption || numOption > maxOption)
        {
            throw new InvalidInputException("Opção inválida! Escolha um número entre " + minOption + " e " + maxOption + ".");
        }

        return numOption;
    }

    public static boolean confirmRemoval(String strItemType, String strItemName)
    {
        int numConfirm = JOptionPane.showConfirmDialog(
                null,
                "Tem certeza que deseja remover " + strItemType + " \"" + strItemName + "\"?",
                "Confirmar Remoção",
                JOptionPane.YES_NO_OPTION
        );
        return numConfirm == JOptionPane.YES_OPTION;
    }

    public static Album getAlbum(int idBand, int idAlbum)
    {
        return listOfTheBands.get(idBand).getListAlbunsOfTheBand().get(idAlbum);
    }

    public static String getItemName(Object item)
    {
        if (item instanceof Band band) return band.getStrNameOfTheBand();
        if (item instanceof Album album) return album.getStrNameOfTheAlbum();
        if (item instanceof Music music) return music.getStrNameOfTheMusic();
        return "";
    }

    public static int[] createSequentialIds(int numSize)
    {
        int[] arrayIds = new int[numSize];
        for (int i = 0; i < numSize; i++)
        {
            arrayIds[i] = i;
        }
        return arrayIds;
    }

    public static int[] searchInList(List<?> listItems, String strSearchPrompt, String strTitle) throws InvalidInputException
    {
        String[] arrayCodedList = codingTheList(listItems);
        String strSearchInput = readTextInput(strSearchPrompt, strTitle);
        return searchIdsWithString(strSearchInput, arrayCodedList);
    }

    public static int searchAndSelectBand(String strTitle, String strChooseQuestion) throws InvalidInputException
    {
        return searchAndSelectItem(listOfTheBands, strSearchMenuBanda, strTitle, strChooseQuestion, "NENHUMA BANDA ENCONTRADA!!!");
    }

    public static int searchAndSelectAlbum(int idBand, String strTitle, String strChooseQuestion) throws InvalidInputException
    {
        List<Album> listAlbums = listOfTheBands.get(idBand).getListAlbunsOfTheBand();
        return searchAndSelectItem(listAlbums, strSearchMenuAlbum, strTitle, strChooseQuestion, "NENHUM ÁLBUM ENCONTRADO!!!");
    }

    public static int searchAndSelectItem(List<?> listItems, String strSearchPrompt, String strTitle, String strChooseQuestion, String strNotFoundMessage) throws InvalidInputException
    {
        int[] arrayOfFounds = searchInList(listItems, strSearchPrompt, strTitle);

        if (arrayOfFounds.length == 1)
        {
            return arrayOfFounds[0];
        }
        if (arrayOfFounds.length > 1)
        {
            return chooseFromFoundIds(listItems, arrayOfFounds, strTitle, strChooseQuestion);
        }

        showMessage(strNotFoundMessage + "\n");
        return -1;
    }

    public static int chooseFromFoundIds(List<?> listItems, int[] arrayOfFounds, String strTitle, String strChooseQuestion) throws InvalidInputException
    {
        String strToShow = strChooseQuestion + "\n\n";
        for (int i = 0; i < arrayOfFounds.length; i++)
        {
            strToShow += (i + 1) + " - " + getItemName(listItems.get(arrayOfFounds[i])) + "\n";
        }
        strToShow += "\n";

        int numOptionChosed = readIntOption(strToShow, strTitle, 1, arrayOfFounds.length) - 1;
        return arrayOfFounds[numOptionChosed];
    }

    public static void showItemsByIds(List<?> listItems, int[] arrayOfFounds, String strHeader, String strNotFoundMessage)
    {
        if (arrayOfFounds.length == 0)
        {
            showMessage(strNotFoundMessage + "\n");
            return;
        }

        String strToShow = strHeader + "\n\n";
        for (int id : arrayOfFounds)
        {
            strToShow += getItemName(listItems.get(id)) + "\n";
        }
        strToShow += "\n";
        showMessage(strToShow);
    }

    // ==================== PESQUISA E ARQUIVOS ====================

    public static String[] codingTheList(List<?> listToCode)
    {
        String[] listToCodeReturn = new String[listToCode.size()];
        for (int i = 0; i < listToCode.size(); i++)
        {
            listToCodeReturn[i] = i + ";" + getItemName(listToCode.get(i));
        }
        return listToCodeReturn;
    }

    public static List<Band> loadDataFromFile(String strFilePath) throws IOException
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
                if (strLine.isEmpty()) continue;

                if (strLine.startsWith("BAND:"))
                {
                    currentBand = new Band(strLine.substring("BAND:".length()).trim(), new ArrayList<>());
                    listReadBands.add(currentBand);
                    currentAlbum = null;
                }
                else if (strLine.startsWith("ALBUM:") && currentBand != null)
                {
                    currentAlbum = new Album(strLine.substring("ALBUM:".length()).trim(), new ArrayList<>());
                    currentBand.addAlbum(currentAlbum);
                }
                else if (strLine.startsWith("MUSIC:") && currentAlbum != null)
                {
                    currentAlbum.addMusic(new Music(strLine.substring("MUSIC:".length()).trim()));
                }
            }
        }

        return listReadBands;
    }

    public static void saveDataToFile(String strFilePath, List<Band> listBandsToSave) throws IOException
    {
        if (listBandsToSave == null) return;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(strFilePath)))
        {
            for (Band band : listBandsToSave)
            {
                if (band == null) continue;
                writer.write("BAND:" + band.getStrNameOfTheBand());
                writer.newLine();

                if (band.getListAlbunsOfTheBand() == null) continue;
                for (Album album : band.getListAlbunsOfTheBand())
                {
                    if (album == null) continue;
                    writer.write("ALBUM:" + album.getStrNameOfTheAlbum());
                    writer.newLine();

                    if (album.getListMusicsOfTheAlbum() == null) continue;
                    for (Music music : album.getListMusicsOfTheAlbum())
                    {
                        if (music == null) continue;
                        writer.write("MUSIC:" + music.getStrNameOfTheMusic());
                        writer.newLine();
                    }
                }
            }
        }
    }

    public static int[] searchIdsWithString(String strNameToSearch, String[] listToSearchFrom)
    {
        List<Integer> listNumIdsFound = new ArrayList<>();
        String[] arrayStrSeparetedStringsToSearch = strNameToSearch.trim().split("\\s+");

        for (String strIdAndName : listToSearchFrom)
        {
            String[] arrayStrIdWithName = strIdAndName.split(";", 2);
            int numId = Integer.parseInt(arrayStrIdWithName[0]);
            String[] arrayStrName = arrayStrIdWithName[1].trim().split("\\s+");

            if (arrayStrName[0].toUpperCase().equals(arrayStrSeparetedStringsToSearch[0].toUpperCase()))
            {
                int numLastIndexFoundInList = 1;
                int numFound = 1;
                for (int i = 1; i < arrayStrName.length; i++)
                {
                    for (int j = numLastIndexFoundInList; j < arrayStrSeparetedStringsToSearch.length; j++)
                    {
                        if (arrayStrName[i].toUpperCase().equals(arrayStrSeparetedStringsToSearch[j].toUpperCase()))
                        {
                            numLastIndexFoundInList = j++;
                            numFound++;
                            break;
                        }
                    }
                }
                if (numFound == arrayStrSeparetedStringsToSearch.length)
                {
                    listNumIdsFound.add(numId);
                }
            }
        }

        int[] arrayNumToReturn = new int[listNumIdsFound.size()];
        for (int i = 0; i < listNumIdsFound.size(); i++)
        {
            arrayNumToReturn[i] = listNumIdsFound.get(i);
        }

        return arrayNumToReturn;
    }
}