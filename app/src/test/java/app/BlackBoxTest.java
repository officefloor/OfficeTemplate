package app;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import net.officefloor.build.run.LocalRunExtension;

/**
 * Runs the black box tests, in the tests folder, against the application
 * running locally on AWS Emulator, as it runs to be tried, with the tests' own
 * data in place of the seed data. The same tests run against the application
 * on AWS.
 */
public class BlackBoxTest {

	/**
	 * The application's folder, holding the front end and the tests.
	 */
	private static final Path ROOT = Path.of(System.getProperty("app.root", "..")).toAbsolutePath().normalize();

	@RegisterExtension
	static final LocalRunExtension application = new LocalRunExtension().seed(ROOT.resolve("tests/data"));

	@Test
	public void blackBox() throws Exception {
		pnpm(ROOT.resolve("tests"), Map.of("APP_BASE_URL", application.getUrl().toString(), "APP_LOCAL", "true"),
				"test");
	}

	/**
	 * Runs pnpm in a folder, installing its packages first when missing. pnpm
	 * rather than npm, as it runs no package's install scripts unless allowed,
	 * and installs exactly what its lock file names.
	 */
	private static void pnpm(Path folder, Map<String, String> environment, String... arguments) throws Exception {
		if (!Files.isDirectory(folder.resolve("node_modules"))) {
			run(folder, Map.of(), "pnpm", "install", "--frozen-lockfile");
		}
		String[] command = new String[arguments.length + 1];
		command[0] = "pnpm";
		System.arraycopy(arguments, 0, command, 1, arguments.length);
		run(folder, environment, command);
	}

	private static void run(Path folder, Map<String, String> environment, String... command) throws Exception {
		// Output to a file, as a test runner may own this JVM's standard streams
		Path log = Files.createTempFile("application-", ".log");
		try {
			ProcessBuilder builder = new ProcessBuilder(command).directory(folder.toFile()).redirectErrorStream(true)
					.redirectOutput(log.toFile());
			builder.environment().putAll(environment);
			int exit = builder.start().waitFor();
			System.out.println(Files.readString(log));
			if (exit != 0) {
				throw new IllegalStateException(String.join(" ", command) + " in " + folder.getFileName() + " failed");
			}
		} finally {
			Files.deleteIfExists(log);
		}
	}

}
