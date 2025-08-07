package katalon.utilities

import java.util.regex.Matcher
import java.util.regex.Pattern
import java.util.stream.Collectors
import java.util.stream.IntStream

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.SerializationFeature



public class CommonUtility {

	static public String substringUseRegExp(String input, String regexp) {
		Pattern pattern = Pattern.compile(regexp)
		Matcher matcher = pattern.matcher(input)
		if(!matcher.find()) {
			println 'Regexp not work'
		} else {
			return matcher.group(0)
		}
	}

	static public List<String> generateRandomUUIDs(int size) {
		return IntStream.rangeClosed(1, size).boxed().map{ item -> UUID.randomUUID().toString(); }.collect(Collectors.toList())
	}

	static public List<String> convertString2ListString(String st, String separator){
		return st.split(separator).collect { it.trim() }.findAll()
	}

	static public def convertJSONStringToClassObject(String json, Class clazz){
		return new ObjectMapper().readValue(json, clazz)
	}

	static public def convertClassObjectToString(def object){
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.enable(SerializationFeature.INDENT_OUTPUT)
		return objectMapper.writeValueAsString(object)
	}

	static public randomChar = {
		def chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ"
		return chars[new Random().nextInt(chars.length())]
	}

	//Format XXX-XXX-XX-XXX
	static public String generateFormattedString() {
		def result = "${randomChar()}${randomChar()}${randomChar()}-${randomChar()}${randomChar()}${randomChar()}-${randomChar()}${randomChar()}-${randomChar()}${randomChar()}${randomChar()}"
		return result
	}
}
