package app;

import net.officefloor.compile.spi.office.OfficeArchitect;
import net.officefloor.compile.spi.office.OfficeSection;
import net.officefloor.frame.api.source.ServiceContext;
import net.officefloor.plugin.section.clazz.ClassSectionSource;
import net.officefloor.web.build.WebArchitect;
import net.officefloor.woof.WoofContext;
import net.officefloor.woof.WoofExtensionService;
import net.officefloor.woof.WoofExtensionServiceFactory;

/**
 * <p>
 * The application's back end, run on AWS Lambda behind CloudFront.
 * <p>
 * Each part the application uses, such as sign in or a database, comes from
 * OfficeCloud and is added here. Each describes its own infrastructure while
 * OfficeFloor compiles, so the same application runs locally against AWS
 * Emulator and for real in AWS.
 */
public class Application implements WoofExtensionServiceFactory, WoofExtensionService {

	@Override
	public WoofExtensionService createService(ServiceContext context) throws Throwable {
		return this;
	}

	@Override
	public void extend(WoofContext context) throws Exception {
		OfficeArchitect office = context.getOfficeArchitect();
		WebArchitect web = context.getWebArchitect();

		// The application's API, every path under /api
		OfficeSection api = office.addOfficeSection("API", ClassSectionSource.class.getName(),
				GreetingApi.class.getName());
		office.link(web.getHttpInput(false, "GET", "/api/greeting").getInput(),
				api.getOfficeSectionInput("greeting"));
	}

}
