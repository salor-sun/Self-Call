package p009a8;

/* JADX INFO: loaded from: classes2.dex */
abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f19973a = b();

    private static final class b implements j {
        private b() {
        }
    }

    static String a(String str) {
        if (d(str)) {
            return null;
        }
        return str;
    }

    private static j b() {
        return new b();
    }

    static String c(String str) {
        return str == null ? "" : str;
    }

    static boolean d(String str) {
        return str == null || str.isEmpty();
    }
}
