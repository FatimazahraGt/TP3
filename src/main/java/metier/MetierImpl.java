// metier/MetierImpl.java
package metier;

import dao.IDao;
import jakarta.annotation.PostConstruct; // ✅ important pour @PostConstruct
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("metier")
public class MetierImpl implements IMetier {

    @Autowired
    private IDao dao; // Injection automatique du DAO (pas besoin de @Qualifier si un seul bean IDao existe)

    @Override
    public double calcul() {
        return dao.getValue() * 2;
    }

    @PostConstruct
    private void init() {
        System.out.println("[TRACE] DAO injecté = " + dao.getClass().getSimpleName());
    }
}
