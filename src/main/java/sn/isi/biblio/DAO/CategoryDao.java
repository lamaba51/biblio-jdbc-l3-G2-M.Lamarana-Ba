package sn.isi.biblio.DAO;

import sn.isi.biblio.model.Category;
import java.util.List;

public interface CategoryDao extends GenericDao<Category, Integer> {
    List<Category> findAllWithBookCount(); // Pour le module 1.2
    boolean hasBooks(int categoryId);      // Pour le module 1.3
}