package D7;

import B7.h;
import B7.i;
import B7.j;
import B7.k;
import Q7.d;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.internal.m;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final float f3641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f3642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final float f3643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float f3644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final float f3645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f3646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f3647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f3648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f3649k;

    b(Context context, int i10, int i11, int i12, a aVar) {
        a aVar2 = new a();
        this.f3640b = aVar2;
        aVar = aVar == null ? new a() : aVar;
        if (i10 != 0) {
            aVar.f3670q = i10;
        }
        TypedArray typedArrayC = c(context, aVar.f3670q, i11, i12);
        Resources resources = context.getResources();
        this.f3641c = typedArrayC.getDimensionPixelSize(k.f1684K, -1);
        this.f3647i = context.getResources().getDimensionPixelSize(B7.c.f1373R);
        this.f3648j = context.getResources().getDimensionPixelSize(B7.c.f1375T);
        this.f3642d = typedArrayC.getDimensionPixelSize(k.f1774U, -1);
        this.f3643e = typedArrayC.getDimension(k.f1756S, resources.getDimension(B7.c.f1416s));
        this.f3645g = typedArrayC.getDimension(k.f1801X, resources.getDimension(B7.c.f1417t));
        this.f3644f = typedArrayC.getDimension(k.f1675J, resources.getDimension(B7.c.f1416s));
        this.f3646h = typedArrayC.getDimension(k.f1765T, resources.getDimension(B7.c.f1417t));
        boolean z10 = true;
        this.f3649k = typedArrayC.getInt(k.f1869e0, 1);
        aVar2.f3678y = aVar.f3678y == -2 ? 255 : aVar.f3678y;
        if (aVar.f3650A != -2) {
            aVar2.f3650A = aVar.f3650A;
        } else if (typedArrayC.hasValue(k.f1859d0)) {
            aVar2.f3650A = typedArrayC.getInt(k.f1859d0, 0);
        } else {
            aVar2.f3650A = -1;
        }
        if (aVar.f3679z != null) {
            aVar2.f3679z = aVar.f3679z;
        } else if (typedArrayC.hasValue(k.f1711N)) {
            aVar2.f3679z = typedArrayC.getString(k.f1711N);
        }
        aVar2.f3654E = aVar.f3654E;
        aVar2.f3655F = aVar.f3655F == null ? context.getString(i.f1561s) : aVar.f3655F;
        aVar2.f3656G = aVar.f3656G == 0 ? h.f1519a : aVar.f3656G;
        aVar2.f3657H = aVar.f3657H == 0 ? i.f1566x : aVar.f3657H;
        if (aVar.f3659J != null && !aVar.f3659J.booleanValue()) {
            z10 = false;
        }
        aVar2.f3659J = Boolean.valueOf(z10);
        aVar2.f3651B = aVar.f3651B == -2 ? typedArrayC.getInt(k.f1839b0, -2) : aVar.f3651B;
        aVar2.f3652C = aVar.f3652C == -2 ? typedArrayC.getInt(k.f1849c0, -2) : aVar.f3652C;
        aVar2.f3674u = Integer.valueOf(aVar.f3674u == null ? typedArrayC.getResourceId(k.f1693L, j.f1569a) : aVar.f3674u.intValue());
        aVar2.f3675v = Integer.valueOf(aVar.f3675v == null ? typedArrayC.getResourceId(k.f1702M, 0) : aVar.f3675v.intValue());
        aVar2.f3676w = Integer.valueOf(aVar.f3676w == null ? typedArrayC.getResourceId(k.f1783V, j.f1569a) : aVar.f3676w.intValue());
        aVar2.f3677x = Integer.valueOf(aVar.f3677x == null ? typedArrayC.getResourceId(k.f1792W, 0) : aVar.f3677x.intValue());
        aVar2.f3671r = Integer.valueOf(aVar.f3671r == null ? J(context, typedArrayC, k.f1657H) : aVar.f3671r.intValue());
        aVar2.f3673t = Integer.valueOf(aVar.f3673t == null ? typedArrayC.getResourceId(k.f1720O, j.f1571c) : aVar.f3673t.intValue());
        if (aVar.f3672s != null) {
            aVar2.f3672s = aVar.f3672s;
        } else if (typedArrayC.hasValue(k.f1729P)) {
            aVar2.f3672s = Integer.valueOf(J(context, typedArrayC, k.f1729P));
        } else {
            aVar2.f3672s = Integer.valueOf(new d(context, aVar2.f3673t.intValue()).i().getDefaultColor());
        }
        aVar2.f3658I = Integer.valueOf(aVar.f3658I == null ? typedArrayC.getInt(k.f1666I, 8388661) : aVar.f3658I.intValue());
        aVar2.f3660K = Integer.valueOf(aVar.f3660K == null ? typedArrayC.getDimensionPixelSize(k.f1747R, resources.getDimensionPixelSize(B7.c.f1374S)) : aVar.f3660K.intValue());
        aVar2.f3661L = Integer.valueOf(aVar.f3661L == null ? typedArrayC.getDimensionPixelSize(k.f1738Q, resources.getDimensionPixelSize(B7.c.f1418u)) : aVar.f3661L.intValue());
        aVar2.f3662M = Integer.valueOf(aVar.f3662M == null ? typedArrayC.getDimensionPixelOffset(k.f1810Y, 0) : aVar.f3662M.intValue());
        aVar2.f3663N = Integer.valueOf(aVar.f3663N == null ? typedArrayC.getDimensionPixelOffset(k.f1879f0, 0) : aVar.f3663N.intValue());
        aVar2.f3664O = Integer.valueOf(aVar.f3664O == null ? typedArrayC.getDimensionPixelOffset(k.f1819Z, aVar2.f3662M.intValue()) : aVar.f3664O.intValue());
        aVar2.f3665P = Integer.valueOf(aVar.f3665P == null ? typedArrayC.getDimensionPixelOffset(k.f1889g0, aVar2.f3663N.intValue()) : aVar.f3665P.intValue());
        aVar2.f3668S = Integer.valueOf(aVar.f3668S == null ? typedArrayC.getDimensionPixelOffset(k.f1829a0, 0) : aVar.f3668S.intValue());
        aVar2.f3666Q = Integer.valueOf(aVar.f3666Q == null ? 0 : aVar.f3666Q.intValue());
        aVar2.f3667R = Integer.valueOf(aVar.f3667R == null ? 0 : aVar.f3667R.intValue());
        aVar2.f3669T = Boolean.valueOf(aVar.f3669T == null ? typedArrayC.getBoolean(k.f1648G, false) : aVar.f3669T.booleanValue());
        typedArrayC.recycle();
        if (aVar.f3653D == null) {
            aVar2.f3653D = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            aVar2.f3653D = aVar.f3653D;
        }
        this.f3639a = aVar;
    }

    private static int J(Context context, TypedArray typedArray, int i10) {
        return Q7.c.a(context, typedArray, i10).getDefaultColor();
    }

    private TypedArray c(Context context, int i10, int i11, int i12) {
        AttributeSet attributeSetI;
        int styleAttribute;
        if (i10 != 0) {
            attributeSetI = com.google.android.material.drawable.d.i(context, i10, "badge");
            styleAttribute = attributeSetI.getStyleAttribute();
        } else {
            attributeSetI = null;
            styleAttribute = 0;
        }
        return m.i(context, attributeSetI, k.f1639F, i11, styleAttribute == 0 ? i12 : styleAttribute, new int[0]);
    }

    a A() {
        return this.f3639a;
    }

    String B() {
        return this.f3640b.f3679z;
    }

    int C() {
        return this.f3640b.f3673t.intValue();
    }

    int D() {
        return this.f3640b.f3665P.intValue();
    }

    int E() {
        return this.f3640b.f3663N.intValue();
    }

    boolean F() {
        return this.f3640b.f3650A != -1;
    }

    boolean G() {
        return this.f3640b.f3679z != null;
    }

    boolean H() {
        return this.f3640b.f3669T.booleanValue();
    }

    boolean I() {
        return this.f3640b.f3659J.booleanValue();
    }

    void K(int i10) {
        this.f3639a.f3678y = i10;
        this.f3640b.f3678y = i10;
    }

    void L(int i10) {
        this.f3639a.f3671r = Integer.valueOf(i10);
        this.f3640b.f3671r = Integer.valueOf(i10);
    }

    void M(int i10) {
        this.f3639a.f3672s = Integer.valueOf(i10);
        this.f3640b.f3672s = Integer.valueOf(i10);
    }

    void N(int i10) {
        this.f3639a.f3650A = i10;
        this.f3640b.f3650A = i10;
    }

    void O(String str) {
        this.f3639a.f3679z = str;
        this.f3640b.f3679z = str;
    }

    void P(boolean z10) {
        this.f3639a.f3659J = Boolean.valueOf(z10);
        this.f3640b.f3659J = Boolean.valueOf(z10);
    }

    void a() {
        N(-1);
    }

    void b() {
        O(null);
    }

    int d() {
        return this.f3640b.f3666Q.intValue();
    }

    int e() {
        return this.f3640b.f3667R.intValue();
    }

    int f() {
        return this.f3640b.f3678y;
    }

    int g() {
        return this.f3640b.f3671r.intValue();
    }

    int h() {
        return this.f3640b.f3658I.intValue();
    }

    int i() {
        return this.f3640b.f3660K.intValue();
    }

    int j() {
        return this.f3640b.f3675v.intValue();
    }

    int k() {
        return this.f3640b.f3674u.intValue();
    }

    int l() {
        return this.f3640b.f3672s.intValue();
    }

    int m() {
        return this.f3640b.f3661L.intValue();
    }

    int n() {
        return this.f3640b.f3677x.intValue();
    }

    int o() {
        return this.f3640b.f3676w.intValue();
    }

    int p() {
        return this.f3640b.f3657H;
    }

    CharSequence q() {
        return this.f3640b.f3654E;
    }

    CharSequence r() {
        return this.f3640b.f3655F;
    }

    int s() {
        return this.f3640b.f3656G;
    }

    int t() {
        return this.f3640b.f3664O.intValue();
    }

    int u() {
        return this.f3640b.f3662M.intValue();
    }

    int v() {
        return this.f3640b.f3668S.intValue();
    }

    int w() {
        return this.f3640b.f3651B;
    }

    int x() {
        return this.f3640b.f3652C;
    }

    int y() {
        return this.f3640b.f3650A;
    }

    Locale z() {
        return this.f3640b.f3653D;
    }

    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0033a();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private int f3650A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f3651B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private int f3652C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private Locale f3653D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private CharSequence f3654E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private CharSequence f3655F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private int f3656G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private int f3657H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        private Integer f3658I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private Boolean f3659J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private Integer f3660K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        private Integer f3661L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        private Integer f3662M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        private Integer f3663N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        private Integer f3664O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        private Integer f3665P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        private Integer f3666Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        private Integer f3667R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        private Integer f3668S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        private Boolean f3669T;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f3670q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Integer f3671r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Integer f3672s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private Integer f3673t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Integer f3674u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Integer f3675v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Integer f3676w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Integer f3677x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f3678y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f3679z;

        /* JADX INFO: renamed from: D7.b$a$a, reason: collision with other inner class name */
        class C0033a implements Parcelable.Creator {
            C0033a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a() {
            this.f3678y = 255;
            this.f3650A = -2;
            this.f3651B = -2;
            this.f3652C = -2;
            this.f3659J = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f3670q);
            parcel.writeSerializable(this.f3671r);
            parcel.writeSerializable(this.f3672s);
            parcel.writeSerializable(this.f3673t);
            parcel.writeSerializable(this.f3674u);
            parcel.writeSerializable(this.f3675v);
            parcel.writeSerializable(this.f3676w);
            parcel.writeSerializable(this.f3677x);
            parcel.writeInt(this.f3678y);
            parcel.writeString(this.f3679z);
            parcel.writeInt(this.f3650A);
            parcel.writeInt(this.f3651B);
            parcel.writeInt(this.f3652C);
            CharSequence charSequence = this.f3654E;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.f3655F;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.f3656G);
            parcel.writeSerializable(this.f3658I);
            parcel.writeSerializable(this.f3660K);
            parcel.writeSerializable(this.f3661L);
            parcel.writeSerializable(this.f3662M);
            parcel.writeSerializable(this.f3663N);
            parcel.writeSerializable(this.f3664O);
            parcel.writeSerializable(this.f3665P);
            parcel.writeSerializable(this.f3668S);
            parcel.writeSerializable(this.f3666Q);
            parcel.writeSerializable(this.f3667R);
            parcel.writeSerializable(this.f3659J);
            parcel.writeSerializable(this.f3653D);
            parcel.writeSerializable(this.f3669T);
        }

        a(Parcel parcel) {
            this.f3678y = 255;
            this.f3650A = -2;
            this.f3651B = -2;
            this.f3652C = -2;
            this.f3659J = Boolean.TRUE;
            this.f3670q = parcel.readInt();
            this.f3671r = (Integer) parcel.readSerializable();
            this.f3672s = (Integer) parcel.readSerializable();
            this.f3673t = (Integer) parcel.readSerializable();
            this.f3674u = (Integer) parcel.readSerializable();
            this.f3675v = (Integer) parcel.readSerializable();
            this.f3676w = (Integer) parcel.readSerializable();
            this.f3677x = (Integer) parcel.readSerializable();
            this.f3678y = parcel.readInt();
            this.f3679z = parcel.readString();
            this.f3650A = parcel.readInt();
            this.f3651B = parcel.readInt();
            this.f3652C = parcel.readInt();
            this.f3654E = parcel.readString();
            this.f3655F = parcel.readString();
            this.f3656G = parcel.readInt();
            this.f3658I = (Integer) parcel.readSerializable();
            this.f3660K = (Integer) parcel.readSerializable();
            this.f3661L = (Integer) parcel.readSerializable();
            this.f3662M = (Integer) parcel.readSerializable();
            this.f3663N = (Integer) parcel.readSerializable();
            this.f3664O = (Integer) parcel.readSerializable();
            this.f3665P = (Integer) parcel.readSerializable();
            this.f3668S = (Integer) parcel.readSerializable();
            this.f3666Q = (Integer) parcel.readSerializable();
            this.f3667R = (Integer) parcel.readSerializable();
            this.f3659J = (Boolean) parcel.readSerializable();
            this.f3653D = (Locale) parcel.readSerializable();
            this.f3669T = (Boolean) parcel.readSerializable();
        }
    }
}
