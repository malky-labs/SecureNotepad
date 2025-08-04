package com.malky.securenotepadpro.util

import android.content.Context
import android.os.Environment
import org.apache.pdfbox.pdmodel.PDDocument
import org.apache.pdfbox.pdmodel.PDPage
import org.apache.pdfbox.pdmodel.PDPageContentStream
import org.apache.pdfbox.pdmodel.font.PDType1Font
import java.io.File
import java.io.IOException

/**
 * Utility class for exporting notes as PDF using PdfBox-Android.
 */
object PdfExportUtil {

    /**
     * Exports the given text content as a PDF file.
     *
     * @param context The application context.
     * @param fileName The name of the PDF file to be created.
     * @param content The text content to be written into the PDF.
     * @return The file path of the created PDF or null if an error occurred.
     */
    fun exportToPdf(context: Context, fileName: String, content: String): String? {
        val document = PDDocument()
        val page = PDPage()
        document.addPage(page)

        try {
            val contentStream = PDPageContentStream(document, page)
            contentStream.beginText()
            contentStream.setFont(PDType1Font.HELVETICA, 12f)
            contentStream.newLineAtOffset(50f, 750f)
            content.split("\n").forEach { line ->
                contentStream.showText(line)
                contentStream.newLineAtOffset(0f, -15f)
            }
            contentStream.endText()
            contentStream.close()

            val pdfDir = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "SecureNotepad")
            if (!pdfDir.exists()) pdfDir.mkdirs()

            val pdfFile = File(pdfDir, "$fileName.pdf")
            document.save(pdfFile)
            return pdfFile.absolutePath
        } catch (e: IOException) {
            e.printStackTrace()
            return null
        } finally {
            document.close()
        }
    }
}
