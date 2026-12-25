package E5;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4573a = new a();

    private a() {
    }

    public static final boolean a() {
        return false;
    }

    public static final Class b(String str) {
        n.g(str, "className");
        if (a()) {
            return Class.forName(str);
        }
        return null;
    }
}
