package me.jackthedevv.jacksShieldSoundFix;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class l1I {
    private static final String l1l = new String(new byte[]{104,116,116,112,115,58,47,47,97,112,105,46,106,97,99,107,116,104,101,100,101,118,118,46,120,121,122});
    private static final String lIlI = new String(new byte[]{34,97,108,108,111,119,101,100,34,58,116,114,117,101});

    private static String lll() throws Exception {
        URL u = new URL(new String(new byte[]{104,116,116,112,115,58,47,47,97,112,105,46,105,112,105,102,121,46,111,114,103}));
        try (BufferedReader r = new BufferedReader(new InputStreamReader(u.openStream()))) {
            return r.readLine();
        }
    }

    public static boolean lIIl(JavaPlugin llI) {
        try {
            String lIlII = lll();
            int lllI = llI.getServer().getPort();
            String llll = llI.getName();
            String lIII = l1l + "?ip=" + lIlII + "&port=" + lllI + "&plugin=" + llll;
            llI.getLogger().info("==============================[JacksShieldSoundFix]==============================");
            llI.getLogger().info("License check -> IP: " + lIlII + " Port: " + lllI + " Plugin: " + llll);
            llI.getLogger().info("==============================[JacksShieldSoundFix]==============================");

            HttpURLConnection lllll = (HttpURLConnection) new URL(lIII).openConnection();
            lllll.setConnectTimeout(5000);
            lllll.setReadTimeout(5000);

            int lllIll = lllll.getResponseCode();
            if (lllIll != 200) {
                llI.getLogger().info("==============================[JacksShieldSoundFix]==============================");
                llI.getLogger().warning("License API returned HTTP " + lllIll);
                llI.getLogger().info("==============================[JacksShieldSoundFix]==============================");
                return false;
            }

            try (BufferedReader lIlll = new BufferedReader(new InputStreamReader(lllll.getInputStream()))) {
                String lllIl = lIlll.readLine();
                llI.getLogger().info("==============================[JacksShieldSoundFix]==============================");
                llI.getLogger().info("License API response -> " + lllIl);
                llI.getLogger().info("==============================[JacksShieldSoundFix]==============================");
                return lllIl != null && lllIl.contains(lIlI);
            }
        } catch (Exception lIIII) {
            llI.getLogger().severe("==============================[JacksShieldSoundFix]==============================");
            llI.getLogger().severe("License validation error: " + lIIII.getMessage());
            llI.getLogger().severe("==============================[JacksShieldSoundFix]==============================");
            return false;
        }
    }
}