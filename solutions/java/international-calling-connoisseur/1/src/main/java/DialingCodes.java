import java.util.Map;
import java.util.HashMap;

public class DialingCodes {
    private Map<Integer, String> codes = new HashMap<>();
    
    public Map<Integer, String> getCodes() {
        return codes;
    }

    public void setDialingCode(Integer code, String country) {
        codes.put(code, country);
    }

    public String getCountry(Integer code) {
        return codes.get(code);
    }

    public void addNewDialingCode(Integer code, String country) {
        if (codes.containsKey(code))
            return;

        for (var c : codes.values())
            if (c == country)
                return;

        codes.put(code, country);
    }

    public Integer findDialingCode(String country) {
        for (var entry : codes.entrySet()) {
            Integer codeValue = entry.getKey();
            String countryValue = entry.getValue();

            if (countryValue == country)
                return codeValue;
        }

        return null;
    }

    public void updateCountryDialingCode(Integer code, String country) {
        Integer codeToBeDeleted = null;
        
        for (var entry : codes.entrySet()) {
            Integer codeValue = entry.getKey();
            String countryValue = entry.getValue();

            if (countryValue == country) {
                codeToBeDeleted = codeValue;
                break;
            }
        }

        if (codeToBeDeleted != null) {
            codes.remove(codeToBeDeleted);
            codes.put(code, country);
        }
    }
}
