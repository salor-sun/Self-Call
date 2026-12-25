package D1;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet f2811a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2812b = "media3.common";

    public static synchronized void a(String str) {
        if (f2811a.add(str)) {
            f2812b += ", " + str;
        }
    }

    public static synchronized String b() {
        return f2812b;
    }
}
