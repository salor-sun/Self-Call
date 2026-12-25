package T7;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final T7.c f16758m = new i(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f16759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f16760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f16761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f16762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    T7.c f16763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    T7.c f16764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    T7.c f16765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    T7.c f16766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    f f16767i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    f f16768j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    f f16769k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    f f16770l;

    public interface c {
        T7.c a(T7.c cVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i10, int i11) {
        return c(context, i10, i11, 0);
    }

    private static b c(Context context, int i10, int i11, int i12) {
        return d(context, i10, i11, new T7.a(i12));
    }

    private static b d(Context context, int i10, int i11, T7.c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(B7.k.f2040w5);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(B7.k.f2049x5, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(B7.k.f1600A5, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(B7.k.f1609B5, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(B7.k.f2067z5, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(B7.k.f2058y5, i12);
            T7.c cVarM = m(typedArrayObtainStyledAttributes, B7.k.f1618C5, cVar);
            T7.c cVarM2 = m(typedArrayObtainStyledAttributes, B7.k.f1645F5, cVarM);
            T7.c cVarM3 = m(typedArrayObtainStyledAttributes, B7.k.f1654G5, cVarM);
            T7.c cVarM4 = m(typedArrayObtainStyledAttributes, B7.k.f1636E5, cVarM);
            return new b().z(i13, cVarM2).E(i14, cVarM3).u(i15, cVarM4).q(i16, m(typedArrayObtainStyledAttributes, B7.k.f1627D5, cVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i10, int i11) {
        return f(context, attributeSet, i10, i11, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return g(context, attributeSet, i10, i11, new T7.a(i12));
    }

    public static b g(Context context, AttributeSet attributeSet, int i10, int i11, T7.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B7.k.f1853c4, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(B7.k.f1863d4, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(B7.k.f1873e4, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static T7.c m(TypedArray typedArray, int i10, T7.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new T7.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new i(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public f h() {
        return this.f16769k;
    }

    public d i() {
        return this.f16762d;
    }

    public T7.c j() {
        return this.f16766h;
    }

    public d k() {
        return this.f16761c;
    }

    public T7.c l() {
        return this.f16765g;
    }

    public f n() {
        return this.f16770l;
    }

    public f o() {
        return this.f16768j;
    }

    public f p() {
        return this.f16767i;
    }

    public d q() {
        return this.f16759a;
    }

    public T7.c r() {
        return this.f16763e;
    }

    public d s() {
        return this.f16760b;
    }

    public T7.c t() {
        return this.f16764f;
    }

    public boolean u(RectF rectF) {
        boolean z10 = this.f16770l.getClass().equals(f.class) && this.f16768j.getClass().equals(f.class) && this.f16767i.getClass().equals(f.class) && this.f16769k.getClass().equals(f.class);
        float fA = this.f16763e.a(rectF);
        return z10 && ((this.f16764f.a(rectF) > fA ? 1 : (this.f16764f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f16766h.a(rectF) > fA ? 1 : (this.f16766h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f16765g.a(rectF) > fA ? 1 : (this.f16765g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f16760b instanceof j) && (this.f16759a instanceof j) && (this.f16761c instanceof j) && (this.f16762d instanceof j));
    }

    public b v() {
        return new b(this);
    }

    public k w(float f10) {
        return v().o(f10).m();
    }

    public k x(T7.c cVar) {
        return v().p(cVar).m();
    }

    public k y(c cVar) {
        return v().C(cVar.a(r())).H(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }

    private k(b bVar) {
        this.f16759a = bVar.f16771a;
        this.f16760b = bVar.f16772b;
        this.f16761c = bVar.f16773c;
        this.f16762d = bVar.f16774d;
        this.f16763e = bVar.f16775e;
        this.f16764f = bVar.f16776f;
        this.f16765g = bVar.f16777g;
        this.f16766h = bVar.f16778h;
        this.f16767i = bVar.f16779i;
        this.f16768j = bVar.f16780j;
        this.f16769k = bVar.f16781k;
        this.f16770l = bVar.f16782l;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f16771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f16772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f16773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f16774d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private T7.c f16775e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private T7.c f16776f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private T7.c f16777g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private T7.c f16778h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f f16779i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f f16780j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private f f16781k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private f f16782l;

        public b() {
            this.f16771a = h.b();
            this.f16772b = h.b();
            this.f16773c = h.b();
            this.f16774d = h.b();
            this.f16775e = new T7.a(0.0f);
            this.f16776f = new T7.a(0.0f);
            this.f16777g = new T7.a(0.0f);
            this.f16778h = new T7.a(0.0f);
            this.f16779i = h.c();
            this.f16780j = h.c();
            this.f16781k = h.c();
            this.f16782l = h.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f16757a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f16705a;
            }
            return -1.0f;
        }

        public b A(d dVar) {
            this.f16771a = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                B(fN);
            }
            return this;
        }

        public b B(float f10) {
            this.f16775e = new T7.a(f10);
            return this;
        }

        public b C(T7.c cVar) {
            this.f16775e = cVar;
            return this;
        }

        public b D(int i10, float f10) {
            return F(h.a(i10)).G(f10);
        }

        public b E(int i10, T7.c cVar) {
            return F(h.a(i10)).H(cVar);
        }

        public b F(d dVar) {
            this.f16772b = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                G(fN);
            }
            return this;
        }

        public b G(float f10) {
            this.f16776f = new T7.a(f10);
            return this;
        }

        public b H(T7.c cVar) {
            this.f16776f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f10) {
            return B(f10).G(f10).w(f10).s(f10);
        }

        public b p(T7.c cVar) {
            return C(cVar).H(cVar).x(cVar).t(cVar);
        }

        public b q(int i10, T7.c cVar) {
            return r(h.a(i10)).t(cVar);
        }

        public b r(d dVar) {
            this.f16774d = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                s(fN);
            }
            return this;
        }

        public b s(float f10) {
            this.f16778h = new T7.a(f10);
            return this;
        }

        public b t(T7.c cVar) {
            this.f16778h = cVar;
            return this;
        }

        public b u(int i10, T7.c cVar) {
            return v(h.a(i10)).x(cVar);
        }

        public b v(d dVar) {
            this.f16773c = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                w(fN);
            }
            return this;
        }

        public b w(float f10) {
            this.f16777g = new T7.a(f10);
            return this;
        }

        public b x(T7.c cVar) {
            this.f16777g = cVar;
            return this;
        }

        public b y(int i10, float f10) {
            return A(h.a(i10)).B(f10);
        }

        public b z(int i10, T7.c cVar) {
            return A(h.a(i10)).C(cVar);
        }

        public b(k kVar) {
            this.f16771a = h.b();
            this.f16772b = h.b();
            this.f16773c = h.b();
            this.f16774d = h.b();
            this.f16775e = new T7.a(0.0f);
            this.f16776f = new T7.a(0.0f);
            this.f16777g = new T7.a(0.0f);
            this.f16778h = new T7.a(0.0f);
            this.f16779i = h.c();
            this.f16780j = h.c();
            this.f16781k = h.c();
            this.f16782l = h.c();
            this.f16771a = kVar.f16759a;
            this.f16772b = kVar.f16760b;
            this.f16773c = kVar.f16761c;
            this.f16774d = kVar.f16762d;
            this.f16775e = kVar.f16763e;
            this.f16776f = kVar.f16764f;
            this.f16777g = kVar.f16765g;
            this.f16778h = kVar.f16766h;
            this.f16779i = kVar.f16767i;
            this.f16780j = kVar.f16768j;
            this.f16781k = kVar.f16769k;
            this.f16782l = kVar.f16770l;
        }
    }

    public k() {
        this.f16759a = h.b();
        this.f16760b = h.b();
        this.f16761c = h.b();
        this.f16762d = h.b();
        this.f16763e = new T7.a(0.0f);
        this.f16764f = new T7.a(0.0f);
        this.f16765g = new T7.a(0.0f);
        this.f16766h = new T7.a(0.0f);
        this.f16767i = h.c();
        this.f16768j = h.c();
        this.f16769k = h.c();
        this.f16770l = h.c();
    }
}
