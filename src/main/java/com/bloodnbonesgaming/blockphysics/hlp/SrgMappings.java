package com.bloodnbonesgaming.blockphysics.hlp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;


public final class SrgMappings {

    private static final String RESOURCE = "/srg-mcp.srg";

    private static final Map<String, String> SRG_TO_MCP = new HashMap<>();
    private static final Map<String, String> MCP_TO_SRG = new HashMap<>();

    private static final Map<String, String> SRG_CLASS_TO_MCP = new HashMap<>();
    private static final Map<String, String> MCP_CLASS_TO_SRG = new HashMap<>();

    private static boolean loaded;
    private static boolean mappingsAvailable;

    private SrgMappings() {}

    private static synchronized void load() {
        if (loaded) {
            return;
        }

        try (InputStream stream = SrgMappings.class.getResourceAsStream(RESOURCE)) {

            if (stream == null) {
                System.out.println("[BlockPhysics] SRG mappings not found. Assuming obfuscated environment.");
                mappingsAvailable = false;
                loaded = true;
                return;
            }

            int classes = 0;
            int fields = 0;
            int methods = 0;

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    line = line.trim();

                    if (line.isEmpty() || line.startsWith("#")) {
                        continue;
                    }

                    String[] parts = line.split("\\s+");

                    if (parts.length < 3) {
                        continue;
                    }

                    switch (parts[0]) {
                        case "CL:":
                            SRG_CLASS_TO_MCP.put(parts[1], parts[2]);
                            MCP_CLASS_TO_SRG.put(parts[2], parts[1]);
                            classes++;
                            break;

                        case "FD:":
                            SRG_TO_MCP.put(parts[1], parts[2]);
                            MCP_TO_SRG.put(parts[2], parts[1]);
                            fields++;
                            break;

                        case "MD:":
                            if (parts.length >= 5) {
                                String srgKey = parts[1] + " " + parts[2];
                                String mcpKey = parts[3] + " " + parts[4];

                                SRG_TO_MCP.put(srgKey, mcpKey);
                                MCP_TO_SRG.put(mcpKey, srgKey);
                                methods++;
                            }
                            break;
                    }
                }
            }

            mappingsAvailable = classes > 0 || fields > 0 || methods > 0;

            if (!mappingsAvailable) {
                System.out.println("[BlockPhysics] SRG mappings are empty. Assuming obfuscated environment.");
            } else {
                System.out.println("[BlockPhysics] Loaded mappings: classes=" + classes + ", fields=" + fields + ", methods=" + methods);
            }

        } catch (Exception e) {
            SRG_TO_MCP.clear();
            MCP_TO_SRG.clear();
            SRG_CLASS_TO_MCP.clear();
            MCP_CLASS_TO_SRG.clear();

            mappingsAvailable = false;

            System.out.println("[BlockPhysics] Failed to load SRG mappings. Assuming obfuscated environment.");
            e.printStackTrace();
        }

        loaded = true;
    }

    public static boolean isObfuscatedEnvironment() {
        load();
        return !mappingsAvailable;
    }

    public static String getAlternativeMethodName(String owner, String name, String desc) {
        load();

        if (!mappingsAvailable) {
            return name;
        }

        String key = owner + "/" + name + " " + desc;

        String mapped = SRG_TO_MCP.get(key);

        if (mapped == null) {
            mapped = MCP_TO_SRG.get(key);
        }

        if (mapped == null) {
            return null;
        }

        int separator = mapped.indexOf(' ');
        String method = separator >= 0 ? mapped.substring(0, separator) : mapped;

        return method.substring(method.lastIndexOf('/') + 1);
    }

    public static String getAlternativeFieldName(String owner, String name) {
        load();

        if (!mappingsAvailable) {
            return name;
        }

        String key = owner + "/" + name;

        String mapped = SRG_TO_MCP.get(key);

        if (mapped == null) {
            mapped = MCP_TO_SRG.get(key);
        }

        if (mapped == null) {
            return null;
        }

        return mapped.substring(mapped.lastIndexOf('/') + 1);
    }

    public static String getAlternativeClassName(String name) {
        load();

        if (!mappingsAvailable) {
            return name;
        }

        String mapped = SRG_CLASS_TO_MCP.get(name);

        if (mapped == null) {
            mapped = MCP_CLASS_TO_SRG.get(name);
        }

        return mapped != null ? mapped : name;
    }
}
