package M8;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public final class V {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile p012ab.o f10102d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V f10099a = new V();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f10100b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReference f10101c = new AtomicReference("OpenIAP");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10103e = 8;

    public enum a {
        Debug,
        Info,
        Warn,
        Error;


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f10109v = Ta.a.a(a());
    }

    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10110a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Debug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Info.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.Warn.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.Error.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10110a = iArr;
        }
    }

    private V() {
    }

    public static /* synthetic */ void e(V v10, String str, Throwable th, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        if ((i10 & 4) != 0) {
            str2 = v10.c();
        }
        v10.d(str, th, str2);
    }

    private final void j(a aVar, String str, Throwable th, String str2) {
        if (i()) {
            p012ab.o oVar = f10102d;
            if (oVar != null) {
                oVar.r(aVar, str, th);
                return;
            }
            int i10 = b.f10110a[aVar.ordinal()];
            if (i10 == 1) {
                Log.d(str2, str);
                return;
            }
            if (i10 == 2) {
                Log.i(str2, str);
            } else if (i10 == 3) {
                Log.w(str2, str);
            } else {
                if (i10 != 4) {
                    throw new Ma.n();
                }
                Log.e(str2, str, th);
            }
        }
    }

    public final void a(String str, String str2) {
        p026bb.n.g(str, "message");
        p026bb.n.g(str2, "tag");
        b(str, str2);
    }

    public final void b(String str, String str2) {
        p026bb.n.g(str, "message");
        p026bb.n.g(str2, "tag");
        j(a.Debug, str, null, str2);
    }

    public final String c() {
        Object obj = f10101c.get();
        p026bb.n.f(obj, "get(...)");
        return (String) obj;
    }

    public final void d(String str, Throwable th, String str2) {
        p026bb.n.g(str, "message");
        p026bb.n.g(str2, "tag");
        f(str, th, str2);
    }

    public final void f(String str, Throwable th, String str2) {
        p026bb.n.g(str, "message");
        p026bb.n.g(str2, "tag");
        j(a.Error, str, th, str2);
    }

    public final void g(String str, String str2) {
        p026bb.n.g(str, "message");
        p026bb.n.g(str2, "tag");
        h(str, str2);
    }

    public final void h(String str, String str2) {
        p026bb.n.g(str, "message");
        p026bb.n.g(str2, "tag");
        j(a.Info, str, null, str2);
    }

    public final boolean i() {
        return f10100b.get();
    }

    public final void k(String str, String str2) {
        p026bb.n.g(str, "message");
        p026bb.n.g(str2, "tag");
        l(str, str2);
    }

    public final void l(String str, String str2) {
        p026bb.n.g(str, "message");
        p026bb.n.g(str2, "tag");
        j(a.Warn, str, null, str2);
    }
}
