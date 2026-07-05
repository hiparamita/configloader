import com.example.config.ConfigLoader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ConfigLoaderTest {

  @Test
  public void testLoadConfig() {
      ConfigLoader configLoader = new ConfigLoader();
      var config = configLoader.load("config.json");
      Assertions.assertEquals("OrderManagementService", config.appName());
      Assertions.assertEquals("orders_db", config.database().name());
      Assertions.assertEquals("app_user", config.database().username());
      Assertions.assertEquals(true, config.featureFlags().get("enableNewCheckout"));
      Assertions.assertEquals(false, config.featureFlags().get("enableLegacyCheckout"));

  }

}
