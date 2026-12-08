package br.ufpb.dcx.luis.jose.musicApp.mainSystem;

import br.ufpb.dcx.luis.jose.musicApp.objects.*;

import java.util.List;

public interface InterfaceMusicApp
{
    //GENERAL
    public int[] searchIdsWithString(String strNameToSearch, String[] listToSearchFrom);
    public void removeWtihIds(int[] ArrayOfIdsToRemove, List<?> listToRemoveWithIds);
}
