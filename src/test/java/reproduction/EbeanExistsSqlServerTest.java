package reproduction;

import io.ebean.Database;
import io.ebean.annotation.Platform;
import io.ebean.test.containers.SqlServerContainer;
import java.util.Locale;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertFalse;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class EbeanExistsSqlServerTest {
  private SqlServerContainer container;
  private Database database;

  @BeforeAll void setUp() {
    container = SqlServerContainer.builder("2025-latest")
        .dbName("ebean_exists_reproduction").build().start();
    database = container.ebean().builder()
        .databasePlatformName(Platform.SQLSERVER17.name().toLowerCase(Locale.ROOT))
        .addClass(ExistsEntity.class).build();
  }

  @AfterAll void tearDown() {
    try { if (database != null) database.shutdown(); }
    finally { if (container != null) container.stopRemove(); }
  }

  @Test void existsReturnsFalseForAnEmptyTable() {
    assertFalse(database.find(ExistsEntity.class).exists());
  }
}