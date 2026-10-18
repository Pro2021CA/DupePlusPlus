package me.Pro2021CA.dupePlusPlus;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class UpdateCheckerModrinth {

    private static String readAll(Reader rd) throws IOException {
        StringBuilder sb = new StringBuilder();
        int cp;
        while ((cp = rd.read()) != -1) {
            sb.append((char) cp);
        }
        return sb.toString();
    }


    public static Boolean isNewestVersion() throws IOException {
        try(
                InputStream is = new URL("https://api.modrinth.com/v2/project/1hvFBTVN/version").openStream();
                BufferedReader rd = new BufferedReader(
                        new InputStreamReader(is, StandardCharsets.UTF_8))) {

            String jsonText = readAll(rd);
            JsonObject json = JsonParser.parseString(jsonText).getAsJsonArray().get(0).getAsJsonObject();

            String version = json.get("version_number").getAsString();
            version = version.replace("-SNAPSHOT", "");

            if(version != DupePlusPlus.plugin.getPluginMeta().getVersion()){
                return false;
            }
        }
        return true;
    }
}
