
import java.io.File;
import java.util.List;

import org.apache.mahout.cf.taste.impl.model.file.FileDataModel;
import org.apache.mahout.cf.taste.impl.neighborhood.NearestNUserNeighborhood;
import org.apache.mahout.cf.taste.impl.recommender.GenericUserBasedRecommender;
import org.apache.mahout.cf.taste.impl.similarity.PearsonCorrelationSimilarity;
import org.apache.mahout.cf.taste.model.DataModel;
import org.apache.mahout.cf.taste.neighborhood.UserNeighborhood;
import org.apache.mahout.cf.taste.recommender.RecommendedItem;
import org.apache.mahout.cf.taste.recommender.UserBasedRecommender;
import org.apache.mahout.cf.taste.similarity.UserSimilarity;

public class RecommendationEngine {

    public static void main(String[] args) {

        try {

            // Step 1: Load data
            DataModel model = new FileDataModel(new File("data.csv"));

            // Step 2: Compute similarity between users
            UserSimilarity similarity =
                    new PearsonCorrelationSimilarity(model);

            // Step 3: Define neighborhood (nearest users)
            UserNeighborhood neighborhood =
                    new NearestNUserNeighborhood(2, similarity, model);

            // Step 4: Create recommender
            UserBasedRecommender recommender =
                    new GenericUserBasedRecommender(
                            model,
                            neighborhood,
                            similarity
                    );

            // Step 5: Recommend items for user
            long userID = 1;

            List<RecommendedItem> recommendations =
                    recommender.recommend(userID, 3);

            // Step 6: Display recommendations
            System.out.println("Recommendations for User " + userID + ":");

            for (RecommendedItem recommendation : recommendations) {

                System.out.println(
                        "Item ID: "
                        + recommendation.getItemID()
                        + " Strength: "
                        + recommendation.getValue()
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}