package tr.edu.medipol.yova;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StringOperationsTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		// Tum test methodlari calismadan once bir kere yapacagimiz ayarlar icin
	}

	@BeforeEach
	void setUp() throws Exception {
		// Her bir test metodu calismadan once yapilacaklar
	}

	@Test
	void formatTextForLongInputText() {
		// GIVEN - On kosullar
		String inputText = "Ne mutlu Turkum diyene";

		// WHEN - Test edilecek asil metodu cagir ve sonucu al
		String result = StringOperations.formatText(inputText);
		
		// THEN - Kontroller
		assertEquals("nemutluturk", result);
	}
	
	@Test
	void formatTextForShortInputText() {
		// GIVEN - On kosullar
		String inputText = "Ne mutlu";

		// WHEN - Test edilecek asil metodu cagir ve sonucu al
		String result = StringOperations.formatText(inputText);
		
		// THEN - Kontroller
		assertEquals("nemutlu", result);
	}
	
	@Test
	void formatTextForEmptyText() {
		// GIVEN - On kosullar
		String inputText = "";

		// WHEN - Test edilecek asil metodu cagir ve sonucu al
		String result = StringOperations.formatText(inputText);
		
		// THEN - Kontroller
		assertEquals("", result);
	}

	@Test
	void formatTextForNullText() {
		// GIVEN - On kosullar
		String inputText = null;

		// WHEN - Test edilecek asil metodu cagir ve sonucu al
		String result = StringOperations.formatText(inputText);
		
		// THEN - Kontroller
		assertEquals("", result);
	}
}
