package com.facebook.react.views.text;

import android.os.Build;
import android.text.TextUtils;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.L;
import com.facebook.react.uimanager.Z;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class r {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int f30753F = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f30763e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f30765g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f30759a = Float.NaN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f30760b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f30761c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f30762d = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f30764f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected float f30766h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f30767i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f30768j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f30769k = -1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected float f30770l = -1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected float f30771m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f30772n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f30773o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected u f30774p = u.NONE;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected float f30775q = 0.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected float f30776r = 0.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected float f30777s = 0.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected int f30778t = 1426063360;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f30779u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected boolean f30780v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected boolean f30781w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected L.d f30782x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected L.e f30783y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected int f30784z = -1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected int f30754A = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected String f30755B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected String f30756C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    protected boolean f30757D = false;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    protected float f30758E = Float.NaN;

    private r() {
    }

    private void C(String str) {
        if (str == null) {
            this.f30782x = null;
        } else {
            this.f30782x = L.d.g(str);
        }
    }

    private void D(boolean z10) {
        if (z10 != this.f30761c) {
            this.f30761c = z10;
            H(this.f30769k);
            N(this.f30770l);
        }
    }

    private void E(Integer num) {
        this.f30764f = num != null;
        if (num != null) {
            this.f30765g = num.intValue();
        }
    }

    private void F(Integer num) {
        this.f30760b = num != null;
        if (num != null) {
            this.f30763e = num.intValue();
        }
    }

    private void G(String str) {
        this.f30755B = str;
    }

    private void H(float f10) {
        this.f30769k = f10;
        if (f10 != -1.0f) {
            f10 = (float) (this.f30761c ? Math.ceil(J.l(f10, this.f30762d)) : Math.ceil(J.i(f10)));
        }
        this.f30768j = (int) f10;
    }

    private void I(String str) {
        this.f30784z = p.b(str);
    }

    private void J(com.facebook.react.common.mapbuffer.a aVar) {
        if (aVar == null || aVar.getCount() == 0) {
            this.f30756C = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = aVar.iterator();
        while (it.hasNext()) {
            String strC = ((com.facebook.react.common.mapbuffer.a.c) it.next()).c();
            if (strC != null) {
                switch (strC) {
                    case "stylistic-thirteen":
                        arrayList.add("'ss13'");
                        break;
                    case "stylistic-fifteen":
                        arrayList.add("'ss15'");
                        break;
                    case "stylistic-eighteen":
                        arrayList.add("'ss18'");
                        break;
                    case "proportional-nums":
                        arrayList.add("'pnum'");
                        break;
                    case "lining-nums":
                        arrayList.add("'lnum'");
                        break;
                    case "tabular-nums":
                        arrayList.add("'tnum'");
                        break;
                    case "oldstyle-nums":
                        arrayList.add("'onum'");
                        break;
                    case "stylistic-eight":
                        arrayList.add("'ss08'");
                        break;
                    case "stylistic-seven":
                        arrayList.add("'ss07'");
                        break;
                    case "stylistic-three":
                        arrayList.add("'ss03'");
                        break;
                    case "stylistic-eleven":
                        arrayList.add("'ss11'");
                        break;
                    case "stylistic-five":
                        arrayList.add("'ss05'");
                        break;
                    case "stylistic-four":
                        arrayList.add("'ss04'");
                        break;
                    case "stylistic-nine":
                        arrayList.add("'ss09'");
                        break;
                    case "stylistic-one":
                        arrayList.add("'ss01'");
                        break;
                    case "stylistic-six":
                        arrayList.add("'ss06'");
                        break;
                    case "stylistic-ten":
                        arrayList.add("'ss10'");
                        break;
                    case "stylistic-two":
                        arrayList.add("'ss02'");
                        break;
                    case "stylistic-sixteen":
                        arrayList.add("'ss16'");
                        break;
                    case "stylistic-twelve":
                        arrayList.add("'ss12'");
                        break;
                    case "stylistic-twenty":
                        arrayList.add("'ss20'");
                        break;
                    case "small-caps":
                        arrayList.add("'smcp'");
                        break;
                    case "stylistic-nineteen":
                        arrayList.add("'ss19'");
                        break;
                    case "stylistic-fourteen":
                        arrayList.add("'ss14'");
                        break;
                    case "stylistic-seventeen":
                        arrayList.add("'ss17'");
                        break;
                }
            }
        }
        this.f30756C = TextUtils.join(", ", arrayList);
    }

    private void K(String str) {
        this.f30754A = p.d(str);
    }

    private void L(String str) {
        this.f30773o = n(str);
    }

    private void M(float f10) {
        this.f30771m = f10;
    }

    private void N(float f10) {
        this.f30770l = f10;
        if (f10 == -1.0f) {
            this.f30759a = Float.NaN;
        } else {
            this.f30759a = this.f30761c ? J.k(f10) : J.i(f10);
        }
    }

    private void O(float f10) {
        if (f10 != this.f30762d) {
            this.f30762d = f10;
            H(this.f30769k);
            N(this.f30770l);
        }
    }

    private void P(float f10) {
        this.f30766h = f10;
    }

    private void Q(L.e eVar) {
        this.f30783y = eVar;
    }

    private void R(String str) {
        this.f30779u = false;
        this.f30780v = false;
        if (str != null) {
            for (String str2 : str.split("-")) {
                if ("underline".equals(str2)) {
                    this.f30779u = true;
                } else if ("strikethrough".equals(str2)) {
                    this.f30780v = true;
                }
            }
        }
    }

    private void S(int i10) {
        if (i10 != this.f30778t) {
            this.f30778t = i10;
        }
    }

    private void T(float f10) {
        this.f30775q = J.i(f10);
    }

    private void U(float f10) {
        this.f30776r = J.i(f10);
    }

    private void V(float f10) {
        if (f10 != this.f30777s) {
            this.f30777s = f10;
        }
    }

    private void W(String str) {
        if (str == null || "none".equals(str)) {
            this.f30774p = u.NONE;
            return;
        }
        if ("uppercase".equals(str)) {
            this.f30774p = u.UPPERCASE;
            return;
        }
        if ("lowercase".equals(str)) {
            this.f30774p = u.LOWERCASE;
            return;
        }
        if ("capitalize".equals(str)) {
            this.f30774p = u.CAPITALIZE;
            return;
        }
        p146k4.a.I("ReactNative", "Invalid textTransform: " + str);
        this.f30774p = u.NONE;
    }

    public static r a(com.facebook.react.common.mapbuffer.a aVar) {
        r rVar = new r();
        Iterator it = aVar.iterator();
        while (it.hasNext()) {
            com.facebook.react.common.mapbuffer.a.c cVar = (com.facebook.react.common.mapbuffer.a.c) it.next();
            switch (cVar.getKey()) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    rVar.F(Integer.valueOf(cVar.d()));
                    break;
                case 1:
                    rVar.E(Integer.valueOf(cVar.d()));
                    break;
                case 2:
                    rVar.P((float) cVar.a());
                    break;
                case 3:
                    rVar.G(cVar.c());
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    rVar.H((float) cVar.a());
                    break;
                case 6:
                    rVar.K(cVar.c());
                    break;
                case 7:
                    rVar.I(cVar.c());
                    break;
                case 8:
                    rVar.J(cVar.e());
                    break;
                case 9:
                    rVar.D(cVar.f());
                    break;
                case 10:
                    rVar.M((float) cVar.a());
                    break;
                case 11:
                    rVar.N((float) cVar.a());
                    break;
                case 15:
                    rVar.R(cVar.c());
                    break;
                case 18:
                    rVar.V((float) cVar.a());
                    break;
                case 19:
                    rVar.S(cVar.d());
                    break;
                case 20:
                    rVar.T((float) cVar.a());
                    break;
                case 21:
                    rVar.U((float) cVar.a());
                    break;
                case 23:
                    rVar.L(cVar.c());
                    break;
                case 24:
                    rVar.C(cVar.c());
                    break;
                case 26:
                    rVar.Q(L.e.values()[cVar.d()]);
                    break;
                case 27:
                    rVar.W(cVar.c());
                    break;
                case 29:
                    rVar.O((float) cVar.a());
                    break;
            }
        }
        return rVar;
    }

    public static TextUtils.TruncateAt g(String str) {
        if (str != null) {
            switch (str) {
                case "middle":
                    return TextUtils.TruncateAt.MIDDLE;
                case "clip":
                    return null;
                case "head":
                    return TextUtils.TruncateAt.START;
                case "tail":
                    return TextUtils.TruncateAt.END;
            }
        }
        return null;
    }

    public static int l(String str) {
        if (str == null) {
            return 0;
        }
        if (str.equals("normal")) {
            return 1;
        }
        return !str.equals("none") ? 2 : 0;
    }

    public static int m(Z z10, int i10) {
        if (!z10.c("textAlign")) {
            return i10;
        }
        if (!"justify".equals(z10.b("textAlign")) || Build.VERSION.SDK_INT < 26) {
            return f30753F;
        }
        return 1;
    }

    public static int n(String str) {
        if (str != null && !"undefined".equals(str)) {
            if ("rtl".equals(str)) {
                return 1;
            }
            if ("ltr".equals(str)) {
                return 0;
            }
            p146k4.a.I("ReactNative", "Invalid layoutDirection: " + str);
        }
        return -1;
    }

    public static int r(Z z10, boolean z11, int i10) {
        if (!z10.c("textAlign")) {
            return i10;
        }
        String strB = z10.b("textAlign");
        if ("justify".equals(strB)) {
            return 3;
        }
        if (strB != null && !"auto".equals(strB)) {
            if ("left".equals(strB)) {
                return z11 ? 5 : 3;
            }
            if ("right".equals(strB)) {
                return z11 ? 3 : 5;
            }
            if ("center".equals(strB)) {
                return 1;
            }
            p146k4.a.I("ReactNative", "Invalid textAlign: " + strB);
        }
        return 0;
    }

    public static int s(String str) {
        if (str == null) {
            return 1;
        }
        if (str.equals("balanced")) {
            return 2;
        }
        return !str.equals("simple") ? 1 : 0;
    }

    public boolean A() {
        return this.f30780v;
    }

    public boolean B() {
        return this.f30779u;
    }

    public L.d b() {
        return this.f30782x;
    }

    public int c() {
        return this.f30765g;
    }

    public int d() {
        return this.f30763e;
    }

    public int e() {
        return this.f30768j;
    }

    public float f() {
        if (!Float.isNaN(this.f30759a) && !Float.isNaN(this.f30758E)) {
            float f10 = this.f30758E;
            if (f10 > this.f30759a) {
                return f10;
            }
        }
        return this.f30759a;
    }

    public String h() {
        return this.f30755B;
    }

    public String i() {
        return this.f30756C;
    }

    public int j() {
        return this.f30784z;
    }

    public int k() {
        return this.f30754A;
    }

    public float o() {
        float fK = this.f30761c ? J.k(this.f30771m) : J.i(this.f30771m);
        int i10 = this.f30768j;
        if (i10 > 0) {
            return fK / i10;
        }
        throw new IllegalArgumentException("FontSize should be a positive value. Current value: " + this.f30768j);
    }

    public float p() {
        return this.f30766h;
    }

    public L.e q() {
        return this.f30783y;
    }

    public int t() {
        return this.f30778t;
    }

    public float u() {
        return this.f30775q;
    }

    public float v() {
        return this.f30776r;
    }

    public float w() {
        return this.f30777s;
    }

    public u x() {
        return this.f30774p;
    }

    public boolean y() {
        return this.f30764f;
    }

    public boolean z() {
        return this.f30760b;
    }
}
