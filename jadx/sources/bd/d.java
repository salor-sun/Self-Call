package bd;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f27443a = Character.toString('.');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char f27444b = File.separatorChar;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char f27445c;

    static {
        if (d()) {
            f27445c = '/';
        } else {
            f27445c = '\\';
        }
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        int iB = b(str);
        return iB == -1 ? "" : str.substring(iB + 1);
    }

    public static int b(String str) {
        int iLastIndexOf;
        if (str != null && c(str) <= (iLastIndexOf = str.lastIndexOf(46))) {
            return iLastIndexOf;
        }
        return -1;
    }

    public static int c(String str) {
        if (str == null) {
            return -1;
        }
        return Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
    }

    static boolean d() {
        return f27444b == '\\';
    }
}
