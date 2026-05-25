package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.UploadPage;

import java.io.File;
import java.io.FileWriter;

public class UploadTest extends BaseTest {

    public String createSampleFile(String fileName) {
        try {
            File file = new File(fileName);
            FileWriter writer = new FileWriter(file);
            writer.write("This is sample upload file");
            writer.close();
            return file.getAbsolutePath();

        } catch (Exception e) {
            throw new RuntimeException("Sample file creation failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyUploadPageTitleAndFormVisible() {
        try {
            UploadPage upload = new UploadPage(driver);

            upload.openUploadPage();

            Assert.assertTrue(upload.isUploadPageVisible(),
                    "Upload page or form is not visible");

        } catch (Exception e) {
            Assert.fail("Upload page visibility test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyFileUpload() {
        try {
            UploadPage upload = new UploadPage(driver);

            String path = createSampleFile("sample.txt");

            upload.openUploadPage();
            upload.uploadFile(path);

            Assert.assertTrue(upload.getUploadedFileName().contains("sample.txt"),
                    "Uploaded file name is not displayed");

        } catch (Exception e) {
            Assert.fail("File upload test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyUnsupportedFileUploadGracefully() {
        try {
            UploadPage upload = new UploadPage(driver);

            String path = createSampleFile("sample.exe");

            upload.openUploadPage();
            upload.uploadFile(path);

            Assert.assertTrue(upload.getUploadedFileName().contains("sample.exe"),
                    "Unsupported file was not handled/displayed");

        } catch (Exception e) {
            Assert.fail("Unsupported file upload test failed: " + e.getMessage());
        }
    }
}