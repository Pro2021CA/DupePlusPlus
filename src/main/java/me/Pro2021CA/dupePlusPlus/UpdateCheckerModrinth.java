package me.Pro2021CA.dupePlusPlus;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;


public class UpdateCheckerModrinth {

    private static JsonObject json;

    private static String readAll(Reader rd) throws IOException {
        StringBuilder sb = new StringBuilder();
        int cp;
        while ((cp = rd.read()) != -1) {
            sb.append((char) cp);
        }
        return sb.toString();
    }
    public static void setupUpdateChecker() throws IOException{
        InputStream is = new URL("https://api.modrinth.com/v2/project/1hvFBTVN/version").openStream();
                BufferedReader rd = new BufferedReader(
                        new InputStreamReader(is, StandardCharsets.UTF_8));

                String jsonText = readAll(rd);
                json = JsonParser.parseString(jsonText).getAsJsonArray().get(0).getAsJsonObject();
    }

    public static Boolean isNewestVersion(){

            String version = json.get("version_number").getAsString();

            return version.equalsIgnoreCase(DupePlusPlus.plugin.getPluginMeta().getVersion());
    }

    public static String latestVersion(){
        return json.get("version_number").getAsString();
    }
}
