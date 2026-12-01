package package1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO implements IProductDAO {

	@Override
	public boolean add(Product product) {
		Connection conn = UcanAccessConnector.getConnection();
		String sql = "INSERT INTO SANPHAM(idsp,name,count,price) VALUES(?,?,?,?)";
		try {
			PreparedStatement preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, product.getIdsp());
			preparedStatement.setString(2, product.getTen_san_pham());
			preparedStatement.setInt(3, product.getSo_luong());
			preparedStatement.setDouble(4, product.getGia_ban());
			int affectedRow = preparedStatement.executeUpdate();
			if (affectedRow > 0) {
				return true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean remove(String idsp) {
		Connection conn = UcanAccessConnector.getConnection();
		String sql = "DELETE FROM SANPHAM WHERE idsp = ?";
		try {
			PreparedStatement preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, idsp);
			int affectedRow = preparedStatement.executeUpdate();
			if (affectedRow > 0) {
				return true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean edit(Product product) {
		Connection conn = UcanAccessConnector.getConnection();
		String sql = "UPDATE SANPHAM SET name = ?, count = ?, price = ? WHERE idsp = ?";
		try {
			PreparedStatement preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, product.getTen_san_pham());
			preparedStatement.setInt(2, product.getSo_luong());
			preparedStatement.setDouble(3, product.getGia_ban());
			preparedStatement.setString(4, product.getIdsp());
			int affectedRow = preparedStatement.executeUpdate();
			if (affectedRow > 0) {
				return true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Product> view(String productName) {
		List<Product> product = new ArrayList<Product>();
		Connection conn = UcanAccessConnector.getConnection();

		String sql = "SELECT * FROM SANPHAM WHERE name like ?";
		try {
			PreparedStatement preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, "%" + productName + "%");
			ResultSet resultSet = preparedStatement.executeQuery();
			while (resultSet.next()) {
				product.add(new Product(resultSet.getString("idsp"), resultSet.getString("name"),
						resultSet.getInt("count"), resultSet.getDouble("price")));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return product;
	}

	public static void main(String[] args) {
		IProductDAO productDAO = new ProductDAO();
		Product product = new Product("sp4", "Iphone 8 Plush", 70, 5000000);
		System.out.println(productDAO.add(product));
		System.out.println(productDAO.view("Iphone"));
	}
}
