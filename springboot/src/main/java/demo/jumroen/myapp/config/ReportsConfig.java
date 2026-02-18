package demo.jumroen.myapp.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;
import java.io.File;

/**
 * Configuration properties for Jasper Reports
 * ✅ Auto-creates temp directory on startup
 */
@Configuration
@ConfigurationProperties(prefix = "app.reports")
public class ReportsConfig {

    /**
     * Folder path for report files (classpath or file system)
     * Default: "reports" (classpath)
     */
    private String folder = "reports";

    /**
     * Whether to enable report caching
     */
    private boolean cacheEnabled = true;

    /**
     * Cache size (number of compiled reports to cache)
     */
    private int cacheSize = 10;

    /**
     * Temporary directory for report generation
     */
    private String tempDir = System.getProperty("java.io.tmpdir") + "/jasper-temp";

    /**
     * ✅ Auto-create temp directory on application startup
     */
    @PostConstruct
    public void init() {
        File tempDirFile = new File(tempDir);
        if (!tempDirFile.exists()) {
            boolean created = tempDirFile.mkdirs();
            if (created) {
                System.out.println("✅ Created temp directory: " + tempDir);
            } else {
                System.err.println("⚠️ Failed to create temp directory: " + tempDir);
            }
        } else {
            System.out.println("✅ Temp directory already exists: " + tempDir);
        }
    }

    // Getters and Setters
    public String getFolder() {
        return folder;
    }

    public void setFolder(String folder) {
        this.folder = folder;
    }

    public boolean isCacheEnabled() {
        return cacheEnabled;
    }

    public void setCacheEnabled(boolean cacheEnabled) {
        this.cacheEnabled = cacheEnabled;
    }

    public int getCacheSize() {
        return cacheSize;
    }

    public void setCacheSize(int cacheSize) {
        this.cacheSize = cacheSize;
    }

    public String getTempDir() {
        return tempDir;
    }

    public void setTempDir(String tempDir) {
        this.tempDir = tempDir;
    }
}