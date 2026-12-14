package sn.isi.biblio.DAO;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.exception.DaoException;
import sn.isi.biblio.model.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CategoryDaoImpl implements CategoryDao {

    private Category mapRow(ResultSet rs) throws SQLException {
        Category c = new Category(rs.getInt("id"), rs.getString("label"));
        try {
            c.setBookCount(rs.getInt("book_count"));
        } catch (SQLException e) {
            // La colonne book_count n'existe pas dans cette requête, on ignore
        }
        return c;
    }

    @Override
    public Category save(Category c) {
        String sql = "INSERT INTO category(label) VALUES (?)";
        try (Connection cnx = DatabaseConnection.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getLabel());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) c.setId(keys.getInt(1));
            }
            return c;
        } catch (SQLException e) {
            throw new DaoException("Erreur technique : impossible de créer la catégorie.", e);
        }
    }

    @Override
    public Optional<Category> findById(Integer id) {
        String sql = "SELECT id, label FROM category WHERE id = ?";
        try (Connection cnx = DatabaseConnection.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DaoException("Erreur technique : impossible de chercher la catégorie.", e);
        }
    }

    @Override
    public List<Category> findAll() {
        String sql = "SELECT id, label FROM category ORDER BY label";
        List<Category> list = new ArrayList<>();
        try (Connection cnx = DatabaseConnection.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
            return list;
        } catch (SQLException e) {
            throw new DaoException("Erreur technique : impossible de lister les catégories.", e);
        }
    }

    @Override
    public boolean update(Category c) {
        String sql = "UPDATE category SET label = ? WHERE id = ?";
        try (Connection cnx = DatabaseConnection.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, c.getLabel());
            ps.setInt(2, c.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DaoException("Erreur technique : impossible de modifier la catégorie.", e);
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM category WHERE id = ?";
        try (Connection cnx = DatabaseConnection.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DaoException("Erreur technique : impossible de supprimer la catégorie.", e);
        }
    }

    @Override
    public List<Category> findAllWithBookCount() {
        String sql = """
            SELECT c.id, c.label, COUNT(b.id) AS book_count
            FROM category c
            LEFT JOIN book b ON b.category_id = c.id
            GROUP BY c.id, c.label
            ORDER BY c.label
            """;
        List<Category> list = new ArrayList<>();
        try (Connection cnx = DatabaseConnection.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
            return list;
        } catch (SQLException e) {
            throw new DaoException("Erreur technique : impossible de lister les catégories avec le nombre de livres.", e);
        }
    }

    @Override
    public boolean hasBooks(int categoryId) {
        String sql = "SELECT 1 FROM book WHERE category_id = ? LIMIT 1";
        try (Connection cnx = DatabaseConnection.getConnection();
             PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new DaoException("Erreur technique : impossible de vérifier les livres de la catégorie.", e);
        }
    }
}