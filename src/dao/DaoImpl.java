package dao;

public class DaoImpl implements IDao {
    @Override
    public double getValue() {
        System.out.println("-> Version DaoImpl standard : Lecture de la valeur 100.0");
        return 100.0;
    }
}