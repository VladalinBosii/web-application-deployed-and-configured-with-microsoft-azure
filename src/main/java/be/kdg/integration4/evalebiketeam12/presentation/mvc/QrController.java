package be.kdg.integration4.evalebiketeam12.presentation.mvc;
import be.kdg.integration4.evalebiketeam12.service.QrCodeServiceImpl;
import com.google.zxing.WriterException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@Controller
public class QrController {

    private final QrCodeServiceImpl qrService;

    @Autowired
    public QrController(QrCodeServiceImpl qrService) {
        this.qrService = qrService;
    }

    @GetMapping("/qrcode-image")
    public void qrImage(@RequestParam("url") String url,
                        HttpServletResponse response)
            throws WriterException, IOException {
        // decode URL param
        String decodedUrl = URLDecoder.decode(url, StandardCharsets.UTF_8.name());

        // generate QR as PNG bytes
        byte[] png = qrService.generateQRCodeImage(decodedUrl, 300, 300);

        // write to response
        response.setContentType(MediaType.IMAGE_PNG_VALUE);
        response.getOutputStream().write(png);
    }

    @GetMapping("/print-qrcode")
    public String printQr(@RequestParam("url") String url, Model model) {
        // pass through raw (still URL-encoded) so Thymeleaf can build the image src
        model.addAttribute("url", url);
        return "print-qr";
    }
}
