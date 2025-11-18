//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public final class Person {

    private final String fornavn;
    private final String etternavn;
    private final int fodselsAar;

    public Person(String fornavn, String etternavn, int fodselsAar) {
        this.fornavn = fornavn;
        this.etternavn = etternavn;
        this.fodselsAar = fodselsAar;
    }

    public String getFornavn() {
        return this.fornavn;
    }

    public String getEtternavn() {
        return this.etternavn;
    }

    public int getFodselsAar() {
        return this.fodselsAar;
    }

}
