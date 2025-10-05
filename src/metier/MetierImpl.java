package metier;

import dao.IDao;

public class MetierImpl implements IMetier {
    
    private IDao dao;
    
    // Méthode d'injection (setDao) utilisée par la réflexion
    public void setDao(IDao dao) {
        this.dao = dao;
    }
    
    @Override
    public double calcul() {
        // Logique : doubler la valeur récupérée
        double data = dao.getValue();
        return data * 2;
    }
}