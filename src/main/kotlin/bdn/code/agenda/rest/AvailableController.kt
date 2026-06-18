package bdn.code.agenda.rest

import jakarta.servlet.http.HttpServletResponse
import org.springframework.core.io.ClassPathResource
import org.springframework.util.MimeTypeUtils
import org.springframework.util.StreamUtils
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.nio.charset.StandardCharsets

@RestController
@RequestMapping("/available.html")
class AvailableController {

    @GetMapping
    fun page(response: HttpServletResponse) {
        val html = ClassPathResource("available.html")
        response.contentType = MimeTypeUtils.TEXT_HTML_VALUE
        response.characterEncoding = StandardCharsets.UTF_8.toString()

        val htmlContent = StreamUtils.copyToString(html.inputStream, StandardCharsets.UTF_8)

        StreamUtils.copy(htmlContent.toByteArray(), response.outputStream)
    }
}
