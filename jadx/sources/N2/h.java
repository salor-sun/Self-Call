package N2;

import D1.J;
import G1.H;
import G1.Y;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f11440a = Pattern.compile("^NOTE([ \t].*)?$");

    public static Matcher a(H h10) {
        String strX;
        while (true) {
            String strX2 = h10.x();
            if (strX2 == null) {
                return null;
            }
            if (f11440a.matcher(strX2).matches()) {
                do {
                    strX = h10.x();
                    if (strX == null) {
                        break;
                    }
                } while (!strX.isEmpty());
            } else {
                Matcher matcher = e.f11414a.matcher(strX2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean b(H h10) {
        String strX = h10.x();
        return strX != null && strX.startsWith("WEBVTT");
    }

    public static float c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) {
        String[] strArrU1 = Y.u1(str, "\\.");
        long j10 = 0;
        for (String str2 : Y.t1(strArrU1[0], ":")) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrU1.length == 2) {
            String strTrim = strArrU1[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: " + strTrim);
            }
            j11 += Long.parseLong(strTrim);
        }
        return j11 * 1000;
    }

    public static void e(H h10) throws J {
        int iG = h10.g();
        if (b(h10)) {
            return;
        }
        h10.b0(iG);
        throw J.a("Expected WEBVTT. Got " + h10.x(), null);
    }
}
