package com.malky.securenotepadpro.util

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class PdfExportUtilTest {

    private val context: Context = ApplicationProvider.getApplicationContext()

    @Test
    fun testExportToPdf() {
        val fileName = "TestNote"
        val content = "This is a test note for PDF export."

        val pdfPath = PdfExportUtil.exportToPdf(context, fileName, content)

        // Verify the PDF file is created
        assertNotNull(pdfPath)
        val pdfFile = File(pdfPath!!)
        assertTrue(pdfFile.exists())
        assertTrue(pdfFile.name.endsWith(".pdf"))

        // Clean up
        pdfFile.delete()
    }
}
