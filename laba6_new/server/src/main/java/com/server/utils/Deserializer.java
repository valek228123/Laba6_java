package com.server.serializer;

public final class Deserializer {
    private Deserializer() {}

    public static String getString(String json, String key) {
        String search = "\"" + key + "\":\"";
        int start = json.indexOf(search);
        if (start == -1) return null;
        start += search.length();
        int end = json.indexOf("\"", start);
        return end == -1 ? null : json.substring(start, end);
    }

    public static Long getLong(String json, String key) {
        String search = "\"" + key + "\":";
        int start = json.indexOf(search);
        if (start == -1) return null;
        start += search.length();
        if (json.charAt(start) == '"') {
            start++;
            int end = json.indexOf("\"", start);
            return end == -1 ? null : Long.parseLong(json.substring(start, end).trim());
        }
        int end = start;
        while (end < json.length() && (Character.isDigit(json.charAt(end)) || json.charAt(end) == '-')) end++;
        return Long.parseLong(json.substring(start, end).trim());
    }

    public static Integer getInt(String json, String key) {
        Long val = getLong(json, key);
        return val == null ? null : val.intValue();
    }
}
