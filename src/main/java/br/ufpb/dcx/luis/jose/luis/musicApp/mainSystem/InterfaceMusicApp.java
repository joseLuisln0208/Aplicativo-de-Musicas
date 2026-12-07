package br.ufpb.dcx.luis.jose.luis.musicApp.mainSystem;

import br.ufpb.dcx.luis.jose.luis.musicApp.objects.*;

import java.util.List;

public interface InterfaceMusicApp
{
    //GENERAL
    public int[] searchIdsWithString(String strNameToSearch, String[] listToSearchFrom);
    public void removeWtihIds(int[] ArrayOfIdsToRemove, List<?> listToRemoveWithIds);
}
