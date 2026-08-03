package config;

import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public class MobileConfig {

    private static final Logger logger =
            LogManager.getLogger(MobileConfig.class);

    private static final Properties properties = new Properties();

    // =========================================================
    // Load mobile.properties
    // =========================================================
    static {
        try (InputStream input =
                     MobileConfig.class
                             .getClassLoader()
                             .getResourceAsStream("mobile.properties")) {

            if (input == null) {

                throw new RuntimeException(
                        "mobile.properties file not found in classpath"
                );
            }

            properties.load(input);

            logger.info(
                    "Mobile configuration loaded successfully"
            );

        } catch (Exception e) {

            logger.error(
                    "Failed to load mobile.properties",
                    e
            );

            throw new RuntimeException(
                    "Failed to load mobile.properties",
                    e
            );
        }
    }

    // Prevent object creation
    private MobileConfig() {
    }

    // =========================================================
    // Get Appium Options
    // =========================================================
    public static UiAutomator2Options getOptions() {

        UiAutomator2Options options =
                new UiAutomator2Options();

        // =====================================================
        // Fixed Configuration
        // =====================================================

        String platformName =
                getRequiredProperty("platformName");

        String automationName =
                getRequiredProperty("automationName");

        // =====================================================
        // Changeable Device Configuration
        // =====================================================

        String deviceName =
                getRequiredProperty("deviceName");

        String udid =
                getRequiredProperty("udid");

        String platformVersion =
                getRequiredProperty("platformVersion");

        // =====================================================
        // Set Capabilities
        // =====================================================

        options.setPlatformName(platformName);

        options.setAutomationName(automationName);

        options.setDeviceName(deviceName);

        options.setUdid(udid);

        options.setPlatformVersion(platformVersion);

        // =====================================================
        // General Options
        // =====================================================

        options.setNoReset(
                getBooleanProperty("noReset")
        );

        options.setAutoGrantPermissions(
                getBooleanProperty("autoGrantPermissions")
        );

        // =====================================================
        // Timeout Configuration
        // =====================================================

        options.setNewCommandTimeout(
                Duration.ofSeconds(
                        getLongProperty("newCommandTimeout")
                )
        );

        options.setAdbExecTimeout(
                Duration.ofSeconds(
                        getLongProperty("adbExecTimeout")
                )
        );

        // =====================================================
        // Android Options
        // =====================================================

        options.setDisableWindowAnimation(
                getBooleanProperty("disableWindowAnimation")
        );

        options.setIgnoreHiddenApiPolicyError(
                getBooleanProperty(
                        "ignoreHiddenApiPolicyError"
                )
        );

        // =====================================================
        // Configuration Logging
        // =====================================================

        logConfiguration(
                platformName,
                automationName,
                deviceName,
                udid,
                platformVersion
        );

        return options;
    }

    // =========================================================
    // Appium Server URL
    // =========================================================
    public static String getAppiumServer() {

        String server =
                getRequiredProperty("appiumServer");

        logger.info(
                "Appium Server : {}",
                server
        );

        return server;
    }

    // =========================================================
    // Log Mobile Configuration
    // =========================================================
    private static void logConfiguration(
            String platformName,
            String automationName,
            String deviceName,
            String udid,
            String platformVersion) {

        logger.info("==============================================");
        logger.info("          MOBILE CONFIGURATION");
        logger.info("==============================================");

        logger.info(
                "Platform          : {}",
                platformName
        );

        logger.info(
                "Automation        : {}",
                automationName
        );

        logger.info(
                "Device Name       : {}",
                deviceName
        );

        logger.info(
                "UDID              : {}",
                udid
        );

        logger.info(
                "Platform Version  : {}",
                platformVersion
        );

        logger.info(
                "No Reset          : {}",
                properties.getProperty("noReset")
        );

        logger.info(
                "Auto Grant        : {}",
                properties.getProperty("autoGrantPermissions")
        );

        logger.info(
                "New Command       : {} seconds",
                properties.getProperty("newCommandTimeout")
        );

        logger.info(
                "ADB Timeout       : {} seconds",
                properties.getProperty("adbExecTimeout")
        );

        logger.info(
                "Appium Server     : {}",
                properties.getProperty("appiumServer")
        );

        logger.info("==============================================");
    }

    // =========================================================
    // Get Required String Property
    // =========================================================
    private static String getRequiredProperty(String key) {

        String value =
                properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {

            throw new RuntimeException(
                    "Missing required property: " + key
            );
        }

        return value.trim();
    }

    // =========================================================
    // Get Boolean Property
    // =========================================================
    private static boolean getBooleanProperty(String key) {

        String value =
                getRequiredProperty(key);

        return Boolean.parseBoolean(value);
    }

    // =========================================================
    // Get Long Property
    // =========================================================
    private static long getLongProperty(String key) {

        String value =
                getRequiredProperty(key);

        try {

            return Long.parseLong(value);

        } catch (NumberFormatException e) {

            throw new RuntimeException(
                    "Invalid numeric value for property '"
                            + key
                            + "': "
                            + value,
                    e
            );
        }
    }
}

