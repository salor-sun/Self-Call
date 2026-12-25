package L7;

import Q7.b;
import android.content.Context;
import android.graphics.Color;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f8579f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f8580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f8584e;

    public a(Context context) {
        this(b.b(context, B7.a.f1346x, false), J7.a.b(context, B7.a.f1345w, 0), J7.a.b(context, B7.a.f1344v, 0), J7.a.b(context, B7.a.f1341s, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean e(int i10) {
        return X0.a.k(i10, 255) == this.f8583d;
    }

    public float a(float f10) {
        float f11 = this.f8584e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i10, float f10) {
        int i11;
        float fA = a(f10);
        int iAlpha = Color.alpha(i10);
        int iJ = J7.a.j(X0.a.k(i10, 255), this.f8581b, fA);
        if (fA > 0.0f && (i11 = this.f8582c) != 0) {
            iJ = J7.a.i(iJ, X0.a.k(i11, f8579f));
        }
        return X0.a.k(iJ, iAlpha);
    }

    public int c(int i10, float f10) {
        return (this.f8580a && e(i10)) ? b(i10, f10) : i10;
    }

    public boolean d() {
        return this.f8580a;
    }

    public a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f8580a = z10;
        this.f8581b = i10;
        this.f8582c = i11;
        this.f8583d = i12;
        this.f8584e = f10;
    }
}
