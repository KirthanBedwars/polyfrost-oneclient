

package net.fabricmc.loom.test

import org.gradle.util.GradleVersion

class LoomTestConstants {
	private final static String NIGHTLY_VERSION = LoomTestVersions.GRADLE_NIGHTLY.version()
	private final static boolean NIGHTLY_EXISTS = nightlyExists(NIGHTLY_VERSION)

	// Test against the version of Gradle being used to build loom
	public final static String DEFAULT_GRADLE = GradleVersion.current().getVersion()
	// Tests that depend specifically on the nightly will run on the current version when the nightly is not available.
	public final static String PRE_RELEASE_GRADLE = NIGHTLY_EXISTS ? NIGHTLY_VERSION : DEFAULT_GRADLE
	// Randomly sorted to ensure that all versions can run with a clean gradle home.
	public final static List<String> STANDARD_TEST_VERSIONS = (NIGHTLY_EXISTS ? [
		DEFAULT_GRADLE,
		PRE_RELEASE_GRADLE
	] : [DEFAULT_GRADLE]).shuffled().toArray()

	public static final File TEST_DIR = new File("./.gradle/test-files")

	/**
	 * Nightly gradle versions get removed after a certain amount of time, lets check to see if its still online before running the tests.
	 */
	private static boolean nightlyExists(String version) {
		def url = "https://services.gradle.org/distributions-snapshots/gradle-${version}-bin.zip"
		def con = new URL(url).openConnection() as HttpURLConnection
		con.setRequestMethod("HEAD") // No need to request the whole file.

		return con.getResponseCode() == HttpURLConnection.HTTP_OK
	}
}
