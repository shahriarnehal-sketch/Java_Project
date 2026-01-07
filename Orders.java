import java.util.ArrayList;

public class Orders {
    private ArrayList<Entity> orderList;

    public Orders() {
        orderList = new ArrayList<>();
    }

    public void addOrder(Entity e) {
        orderList.add(e);
    }

    public ArrayList<Entity> getOrders() {
        return orderList;
    }

    public double getGrandTotal() {
        double sum = 0;
        for (Entity e : orderList) {
            sum += e.getTotal();
        }
        return sum;
    }
}
