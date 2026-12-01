package package1;

import java.util.List;

public interface IProductDAO {
	public boolean add(Product product);

	public boolean remove(String idsp);

	public boolean edit(Product product);

	public List<Product> view(String productName);

}
