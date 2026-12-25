package p245r5;

import Ma.D;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f42378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f42379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f42380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile g f42381d;

    static {
        h hVar = new h();
        f42378a = hVar;
        f42379b = hVar.b();
        f42380c = 384;
    }

    private h() {
    }

    public static final g a() {
        if (f42381d == null) {
            synchronized (h.class) {
                try {
                    if (f42381d == null) {
                        f42381d = new g(f42380c, f42379b);
                    }
                    D d10 = D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        g gVar = f42381d;
        n.d(gVar);
        return gVar;
    }

    private final int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return ((long) iMin) > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }
}
