package K2;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8206e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f8212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f8213l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Layout.Alignment f8216o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Layout.Alignment f8217p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f8219r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f8221t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f8222u;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8207f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8208g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8209h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f8210i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8211j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f8214m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f8215n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f8218q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f8220s = Float.MAX_VALUE;

    private g t(g gVar, boolean z10) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f8204c && gVar.f8204c) {
                z(gVar.f8203b);
            }
            if (this.f8209h == -1) {
                this.f8209h = gVar.f8209h;
            }
            if (this.f8210i == -1) {
                this.f8210i = gVar.f8210i;
            }
            if (this.f8202a == null && (str = gVar.f8202a) != null) {
                this.f8202a = str;
            }
            if (this.f8207f == -1) {
                this.f8207f = gVar.f8207f;
            }
            if (this.f8208g == -1) {
                this.f8208g = gVar.f8208g;
            }
            if (this.f8215n == -1) {
                this.f8215n = gVar.f8215n;
            }
            if (this.f8216o == null && (alignment2 = gVar.f8216o) != null) {
                this.f8216o = alignment2;
            }
            if (this.f8217p == null && (alignment = gVar.f8217p) != null) {
                this.f8217p = alignment;
            }
            if (this.f8218q == -1) {
                this.f8218q = gVar.f8218q;
            }
            if (this.f8211j == -1) {
                this.f8211j = gVar.f8211j;
                this.f8212k = gVar.f8212k;
            }
            if (this.f8219r == null) {
                this.f8219r = gVar.f8219r;
            }
            if (this.f8220s == Float.MAX_VALUE) {
                this.f8220s = gVar.f8220s;
            }
            if (this.f8221t == null) {
                this.f8221t = gVar.f8221t;
            }
            if (this.f8222u == null) {
                this.f8222u = gVar.f8222u;
            }
            if (z10 && !this.f8206e && gVar.f8206e) {
                w(gVar.f8205d);
            }
            if (z10 && this.f8214m == -1 && (i10 = gVar.f8214m) != -1) {
                this.f8214m = i10;
            }
        }
        return this;
    }

    public g A(String str) {
        this.f8202a = str;
        return this;
    }

    public g B(float f10) {
        this.f8212k = f10;
        return this;
    }

    public g C(int i10) {
        this.f8211j = i10;
        return this;
    }

    public g D(String str) {
        this.f8213l = str;
        return this;
    }

    public g E(boolean z10) {
        this.f8210i = z10 ? 1 : 0;
        return this;
    }

    public g F(boolean z10) {
        this.f8207f = z10 ? 1 : 0;
        return this;
    }

    public g G(Layout.Alignment alignment) {
        this.f8217p = alignment;
        return this;
    }

    public g H(String str) {
        this.f8221t = str;
        return this;
    }

    public g I(int i10) {
        this.f8215n = i10;
        return this;
    }

    public g J(int i10) {
        this.f8214m = i10;
        return this;
    }

    public g K(float f10) {
        this.f8220s = f10;
        return this;
    }

    public g L(Layout.Alignment alignment) {
        this.f8216o = alignment;
        return this;
    }

    public g M(boolean z10) {
        this.f8218q = z10 ? 1 : 0;
        return this;
    }

    public g N(b bVar) {
        this.f8219r = bVar;
        return this;
    }

    public g O(boolean z10) {
        this.f8208g = z10 ? 1 : 0;
        return this;
    }

    public g a(g gVar) {
        return t(gVar, true);
    }

    public int b() {
        if (this.f8206e) {
            return this.f8205d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public String c() {
        return this.f8222u;
    }

    public int d() {
        if (this.f8204c) {
            return this.f8203b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String e() {
        return this.f8202a;
    }

    public float f() {
        return this.f8212k;
    }

    public int g() {
        return this.f8211j;
    }

    public String h() {
        return this.f8213l;
    }

    public Layout.Alignment i() {
        return this.f8217p;
    }

    public String j() {
        return this.f8221t;
    }

    public int k() {
        return this.f8215n;
    }

    public int l() {
        return this.f8214m;
    }

    public float m() {
        return this.f8220s;
    }

    public int n() {
        int i10 = this.f8209h;
        if (i10 == -1 && this.f8210i == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f8210i == 1 ? 2 : 0);
    }

    public Layout.Alignment o() {
        return this.f8216o;
    }

    public boolean p() {
        return this.f8218q == 1;
    }

    public b q() {
        return this.f8219r;
    }

    public boolean r() {
        return this.f8206e;
    }

    public boolean s() {
        return this.f8204c;
    }

    public boolean u() {
        return this.f8207f == 1;
    }

    public boolean v() {
        return this.f8208g == 1;
    }

    public g w(int i10) {
        this.f8205d = i10;
        this.f8206e = true;
        return this;
    }

    public g x(boolean z10) {
        this.f8209h = z10 ? 1 : 0;
        return this;
    }

    public g y(String str) {
        this.f8222u = str;
        return this;
    }

    public g z(int i10) {
        this.f8203b = i10;
        this.f8204c = true;
        return this;
    }
}
