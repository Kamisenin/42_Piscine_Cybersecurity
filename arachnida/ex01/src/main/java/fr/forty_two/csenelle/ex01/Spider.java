package fr.forty_two.csenelle.ex01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class Spider {
    private final static String googleBinaryPath = "/var/lib/flatpak/app/com.google.Chrome/x86_64/stable/b5458ee02f149892cbcb0bd3d7309d49cc4641871e160589b7a71a01ecff998a/files/extra/chrome";

    private final WebDriver       driver;
    private final String    url;
    private final File      img_folder;
    private final boolean   recursive;
    private final int       depth_length;

    public Spider(String url, String folder_path, boolean recursive, int depth_length) {
        this.url = url;
        this.recursive = recursive;
        this.depth_length = depth_length;

        img_folder = new File(folder_path);
        if (!img_folder.exists()) {
            try {
                if (!img_folder.mkdir())
                    throw new RuntimeException("Couldn't create the image folder");
            } catch (SecurityException e) {
                throw new RuntimeException("There was a security error while creating image folder");
            }
        }
        else if (!img_folder.isDirectory())
            throw new RuntimeException("Image Folder exists but is not a directory, remove the file or set it as directory");

        ChromeOptions options = new ChromeOptions();

        options.setBinary(googleBinaryPath);
        driver = new ChromeDriver(options);
    }

    public void tearDown() {
        driver.quit();
    }

}
