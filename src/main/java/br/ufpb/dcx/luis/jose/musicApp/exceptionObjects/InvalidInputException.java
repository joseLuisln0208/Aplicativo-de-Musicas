package br.ufpb.dcx.luis.jose.musicApp.exceptionObjects;

public class InvalidInputException extends Exception
{
    public InvalidInputException()
    {
        super("Entrada inválida! Digite uma opção válida.");
    }

    public InvalidInputException(String strMessage)
    {
        super(strMessage);
    }
}