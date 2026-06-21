import java.util.*;
class Customer {
    int id;
    double totalPurchase;
    int purchaseCount;
    int cluster;

    Customer(int id, double totalPurchase, int purchaseCount) {
        this.id = id;
        this.totalPurchase = totalPurchase;
        this.purchaseCount = purchaseCount;
    }
}

class Centroid {
    double totalPurchase;
    double purchaseCount;
    Centroid(double totalPurchase, double purchaseCount) {
        this.totalPurchase = totalPurchase;
        this.purchaseCount = purchaseCount;
    }
}
public class KMeansRetailStore {
    static int K = 3;
    static int MAX_ITERATIONS = 100;
    public static void main(String[] args) {
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer(1, 5000, 5));
        customers.add(new Customer(2, 7000, 7));
        customers.add(new Customer(3, 15000, 12));
        customers.add(new Customer(4, 18000, 15));
        customers.add(new Customer(5, 25000, 20));
        customers.add(new Customer(6, 27000, 22));
        customers.add(new Customer(7, 4000, 4));
        customers.add(new Customer(8, 22000, 18));
        customers.add(new Customer(9, 10000, 9));
        customers.add(new Customer(10, 30000, 25));
        kMeans(customers);
        System.out.println("\nCustomer Clusters:");
        for (Customer c : customers) {
            System.out.println("Customer " + c.id +  " -> Purchase Amount = " + c.totalPurchase +  ", Purchases = " + c.purchaseCount + ", Cluster = " + c.cluster   );
        }
    }
    static void kMeans(List<Customer> customers) {
        Random random = new Random();
        List<Centroid> centroids = new ArrayList<>();
        // Select random centroids
        for (int i = 0; i < K; i++) {
            Customer c = customers.get(random.nextInt(customers.size()));
            centroids.add(
                new Centroid(c.totalPurchase, c.purchaseCount)
            );
        }
        for (int iteration = 0; iteration < MAX_ITERATIONS; iteration++) {
            // Assign customers to nearest cluster
            for (Customer customer : customers) {

                double minDistance = Double.MAX_VALUE;
                int nearestCluster = 0;

                for (int i = 0; i < K; i++) {

                    double distance = calculateDistance(
                            customer.totalPurchase,
                            customer.purchaseCount,
                            centroids.get(i)
                    );

                    if (distance < minDistance) {

                        minDistance = distance;
                        nearestCluster = i;
                    }
                }

                customer.cluster = nearestCluster;
            }

            // Update centroids
            for (int i = 0; i < K; i++) {

                double purchaseSum = 0;
                double countSum = 0;
                int totalCustomers = 0;

                for (Customer customer : customers) {

                    if (customer.cluster == i) {
                       purchaseSum += customer.totalPurchase;
                        countSum += customer.purchaseCount;
	      totalCustomers++;
                    }
                }
                if (totalCustomers > 0) {
                    centroids.get(i).totalPurchase =  purchaseSum / totalCustomers;
                    centroids.get(i).purchaseCount = countSum / totalCustomers;
                }
            }
        }
    }
    static double calculateDistance(double purchase, double count, Centroid centroid) {
        return Math.sqrt( Math.pow(purchase - centroid.totalPurchase, 2)    +     Math.pow(count - centroid.purchaseCount, 2)  );
    }
}