import java.util.Iterator;
import java.util.List;

public class CartService {
    public void removeOutOfStock(List<Product> cart) {
//        Iterator<Product> iterator = cart.iterator();
//
//        while (iterator.hasNext()) {
//            Product product = iterator.next();
//
//            if (product.getQuantity() == 0) {
//                iterator.remove();
//            }
//        }
        cart.removeIf(product -> product.getQuantity() == 0);
    }
}
