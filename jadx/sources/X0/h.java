package X0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.List;
import p225q.C2880z;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n f18418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C2880z f18419b;

    public static class a extends c1.h.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private W0.h.e f18420a;

        public a(W0.h.e eVar) {
            this.f18420a = eVar;
        }

        @Override // c1.h.c
        public void a(int i10) {
            W0.h.e eVar = this.f18420a;
            if (eVar != null) {
                eVar.f(i10);
            }
        }

        @Override // c1.h.c
        public void b(Typeface typeface) {
            W0.h.e eVar = this.f18420a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        p018b3.a.c("TypefaceCompat static init");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f18418a = new m();
        } else if (i10 >= 28) {
            f18418a = new l();
        } else if (i10 >= 26) {
            f18418a = new k();
        } else if (j.k()) {
            f18418a = new j();
        } else {
            f18418a = new i();
        }
        f18419b = new C2880z(16);
        p018b3.a.f();
    }

    public static Typeface a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, c1.h.b[] bVarArr, int i10) {
        p018b3.a.c("TypefaceCompat.createFromFontInfo");
        try {
            return f18418a.b(context, cancellationSignal, bVarArr, i10);
        } finally {
            p018b3.a.f();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        p018b3.a.c("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f18418a.c(context, cancellationSignal, list, i10);
        } finally {
            p018b3.a.f();
        }
    }

    public static Typeface d(Context context, W0.e.b bVar, Resources resources, int i10, String str, int i11, int i12, W0.h.e eVar, Handler handler, boolean z10) {
        Typeface typefaceA;
        if (bVar instanceof W0.e.C0263e) {
            W0.e.C0263e c0263e = (W0.e.C0263e) bVar;
            Typeface typefaceH = h(c0263e.d());
            if (typefaceH != null) {
                if (eVar != null) {
                    eVar.d(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceA = p030c1.h.c(context, c0263e.a() != null ? g.a(new Object[]{c0263e.c(), c0263e.a()}) : g.a(new Object[]{c0263e.c()}), i12, !z10 ? eVar != null : c0263e.b() != 0, z10 ? c0263e.e() : -1, W0.h.e.e(handler), new a(eVar));
        } else {
            typefaceA = f18418a.a(context, (W0.e.c) bVar, resources, i12);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.d(typefaceA, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f18419b.d(f(resources, i10, str, i11, i12), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface e(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceE = f18418a.e(context, resources, i10, str, i12);
        if (typefaceE != null) {
            f18419b.d(f(resources, i10, str, i11, i12), typefaceE);
        }
        return typefaceE;
    }

    private static String f(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    public static Typeface g(Resources resources, int i10, String str, int i11, int i12) {
        return (Typeface) f18419b.c(f(resources, i10, str, i11, i12));
    }

    private static Typeface h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
