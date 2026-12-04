package app;

import java.util.Map;

import org.junit.jupiter.api.Test;

/**
 * Runs the black box tests, in the tests folder, against the application
 * running locally. The same tests run against the application on AWS.
 */
public class BlackBoxTest {

	/**
	 * Port the application runs on while tested, apart from the one used to try it.
	 */
	private static final int PORT = 8444;

	@Test
	public void blackBox() throws Exception {
		try (LocalApplication application = new LocalApplication(PORT)) {
			LocalApplication.pnpm(LocalApplication.root().resolve("tests"),
					Map.of("APP_BASE_URL", application.getUrl().toString(), "APP_LOCAL", "true"), "test");
		}
	}

}
