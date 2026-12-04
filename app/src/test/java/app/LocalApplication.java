package app;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import net.officefloor.cloud.awsemulator.lambda.FunctionInvoker;
import net.officefloor.cloud.awsemulator.lambda.LocalFunctionUrl;
import net.officefloor.cloud.lambda.OfficeCloudLambda;

/**
 * The application running locally as it does on AWS: its front end and its
 * function on one HTTPS address, as CloudFront serves them.
 */
public class LocalApplication implements AutoCloseable {

	/**
	 * Obtains the application's folder, holding the front end and the tests.
	 *
	 * @return Application's folder.
	 */
	public static Path root() {
		return Path.of(System.getProperty("app.root", "..")).toAbsolutePath().normalize();
	}

	/**
	 * Front door, serving the front end and sending /api to the function.
	 */
	private final LocalFunctionUrl frontDoor;

	/**
	 * Builds the front end, and starts the application.
	 *
	 * @param port Port of the application.
	 * @throws Exception If fails to start.
	 */
	public LocalApplication(int port) throws Exception {
		Path root = root();

		// Build the front end, with its definition
		pnpm(root.resolve("web"), Map.of(), "run", "build");
		if (!Files.isRegularFile(root.resolve("web/dist/.officecloud/component.json"))) {
			throw new IllegalStateException("Front end did not describe its infrastructure");
		}

		// Open the application, as on Lambda
		OfficeCloudLambda.open();
		try {
			FunctionInvoker function = (event) -> {
				ByteArrayOutputStream response = new ByteArrayOutputStream();
				new OfficeCloudLambda().handleRequest(
						new ByteArrayInputStream(event.getBytes(StandardCharsets.UTF_8)), response);
				return response.toString(StandardCharsets.UTF_8);
			};
			this.frontDoor = new LocalFunctionUrl(
					new LocalFunctionUrl.Configuration(function).frontEnd(root.resolve("web/dist"), "/api/").port(port));
		} catch (Exception ex) {
			OfficeCloudLambda.close();
			throw ex;
		}
	}

	/**
	 * Obtains the address of the application.
	 *
	 * @return Address, such as <code>https://localhost:8443</code>.
	 */
	public URI getUrl() {
		return this.frontDoor.getUrl();
	}

	@Override
	public void close() throws Exception {
		try {
			this.frontDoor.close();
		} finally {
			OfficeCloudLambda.close();
		}
	}

	/**
	 * Runs pnpm in a folder, installing its packages first when missing. pnpm
	 * rather than npm, as it runs no package's install scripts unless allowed,
	 * and installs exactly what its lock file names.
	 *
	 * @param folder      Folder.
	 * @param environment Extra environment variables.
	 * @param arguments   Arguments to pnpm.
	 * @throws Exception If pnpm fails.
	 */
	public static void pnpm(Path folder, Map<String, String> environment, String... arguments) throws Exception {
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
