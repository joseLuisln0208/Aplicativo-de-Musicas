package br.ufpb.dcx.luis.jose.musicApp.mainSystem;

import br.ufpb.dcx.luis.jose.musicApp.exceptionObjects.InvalidInputException;

public interface InterfaceMusicApp
{
    void registerOption() throws InvalidInputException;
    void searchOption() throws InvalidInputException;
    void removeOption() throws InvalidInputException;
    int[] searchIdsWithString(String strNameToSearch, String[] listToSearchFrom);
}