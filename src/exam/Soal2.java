package exam;

import java.util.List;
import java.util.Map;

public class Soal2 {
	public static boolean isValidJson(Object input) {
		// null dianggap valid
		if (input == null)
			return true;

		// primitive types: String, Number, Boolean
		if (input instanceof String || input instanceof Number || input instanceof Boolean) {
			return true;
		}

		// Map<String, Object>
		if (input instanceof Map<?, ?> map) {
			for (Map.Entry<?, ?> entry : map.entrySet()) {
				// key harus String
				if (!(entry.getKey() instanceof String)) {
					return false;
				}
				// value harus valid
				if (!isValidJson(entry.getValue())) {
					return false;
				}
			}
			return true;
		}

		// List (ArrayList, LinkedList, dll)
		if (input instanceof List<?> list) {
			for (Object elem : list) {
				if (!isValidJson(elem)) {
					return false;
				}
			}
			return true;
		}

		// Array (Object[])
		if (input.getClass().isArray()) {
			Object[] arr = (Object[]) input;
			for (Object elem : arr) {
				if (!isValidJson(elem)) {
					return false;
				}
			}
			return true;
		}

		// tipe lain dianggap dianggap aneh
		return false;
	}

	public static void main(String[] args) {
		
		Map<String, Object> nestedMap = Map.of("name","didi","age",19,"lahir",Map.of("tanggal","10-Nov-1999","tempat","jakarta"));
		Map<Integer, Object> keyBukanString = Map.of(222,"KEY BUKAN String");
		Map<String, Object> valuePrimitf = Map.of("key1","value");
		List<Object> inputBukanMap = List.of("key2", new Soal2()); // tipe data aneh
		
		System.out.println(isValidJson(nestedMap)); // return true
		System.out.println(isValidJson(keyBukanString)); // return true
		System.out.println(isValidJson(valuePrimitf)); // return true
		System.out.println(isValidJson(inputBukanMap)); // return false
		
		
	}
}
