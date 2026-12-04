package app;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Runs the application locally, to try it, until Enter or Ctrl+C.
 *
 * <pre>
 * -Dapp.port=8443   port of the application
 * </pre>
 */
public class RunLocal {

	public static void main(String... args) throws Exception {
		int port = Integer.parseInt(System.getProperty("app.port", "8443"));
		LocalApplication application = new LocalApplication(port);

		// Stop once, on Enter or Ctrl+C
		AtomicBoolean isStopped = new AtomicBoolean(false);
		Runnable stop = () -> {
			if (isStopped.compareAndSet(false, true)) {
				try {
					application.close();
				} catch (Exception ex) {
					System.out.println("Failed to stop: " + ex.getMessage());
				}
			}
		};
		Runtime.getRuntime().addShutdownHook(new Thread(stop));

		System.out.println("Running at " + application.getUrl() + ". Press Enter to stop.");
		new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8)).readLine();
		stop.run();
		System.exit(0);
	}

}
