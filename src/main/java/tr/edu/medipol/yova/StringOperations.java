package tr.edu.medipol.yova;

import org.apache.commons.lang3.StringUtils;

public class StringOperations {
	public static void main(String[] args) {
		String rawText = "Ne mutlu Türküm diyene";
		String formattedTextResult = StringOperations.formatText(rawText);
		System.out.println(rawText + " --> " + formattedTextResult);	
	}
	
	public static String formatText(String inputStr) {
		if(inputStr == null) return "";
		String noWhitespace = StringUtils.deleteWhitespace(inputStr);
		String abbreviated = StringUtils.abbreviate(noWhitespace, "", 11);
		String lowerCase = StringUtils.lowerCase(abbreviated);
		String result = lowerCase;
		return result;
	}
}
