package io.sol.cakelightmanagementsystem;

import dev.pressworks.templates.OxbowCsrfFields;
import dev.pressworks.templates.OxbowPreviewController;
import dev.pressworks.templates.VeriportCsrfFields;
import dev.pressworks.templates.VeriportPreviewController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

/**
 * The Cakelight bakery management system configured on 15th Dec 2026  to
 * bring a dream to life after many years of trying it out.
 */
@SpringBootApplication
@Import({
        OxbowPreviewController.class,
        OxbowCsrfFields.class,
        VeriportPreviewController.class,
        VeriportCsrfFields.class
})
public class CakelightmanagementsystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(CakelightmanagementsystemApplication.class, args);
    }

}
