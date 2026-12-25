package p287u5;

import android.net.Uri;
import android.os.Build;
import java.io.File;
import p119i5.d;
import p119i5.f;
import p119i5.g;
import p119i5.h;
import p132j4.e;
import p132j4.i;
import p132j4.k;
import p133j5.EnumC2576n;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final e f43442A = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f43443y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static boolean f43444z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f43445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC0588b f43446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f43447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f43448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f43449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f43450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f43451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f43452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d f43453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g f43454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final h f43455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p119i5.b f43456l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final f f43457m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final c f43458n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f43459o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f43460p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f43461q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Boolean f43462r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d f43463s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p231q5.e f43464t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Boolean f43465u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final EnumC2576n f43466v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f43467w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f43468x;

    class a implements e {
        a() {
        }

        @Override // p132j4.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Uri apply(b bVar) {
            if (bVar != null) {
                return bVar.v();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: u5.b$b, reason: collision with other inner class name */
    public enum EnumC0588b {
        SMALL,
        DEFAULT,
        DYNAMIC
    }

    public enum c {
        FULL_FETCH(1),
        DISK_CACHE(2),
        ENCODED_MEMORY_CACHE(3),
        BITMAP_MEMORY_CACHE(4);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f43478q;

        c(int i10) {
            this.f43478q = i10;
        }

        public static c a(c cVar, c cVar2) {
            return cVar.f() > cVar2.f() ? cVar : cVar2;
        }

        public int f() {
            return this.f43478q;
        }
    }

    protected b(p287u5.c cVar) {
        this.f43446b = cVar.d();
        Uri uriR = cVar.r();
        this.f43447c = uriR;
        this.f43448d = x(uriR);
        this.f43450f = cVar.w();
        this.f43451g = cVar.u();
        this.f43452h = cVar.j();
        this.f43453i = cVar.i();
        this.f43454j = cVar.o();
        this.f43455k = cVar.q() == null ? h.c() : cVar.q();
        this.f43456l = cVar.c();
        this.f43457m = cVar.n();
        this.f43458n = cVar.k();
        boolean zT = cVar.t();
        this.f43460p = zT;
        int iE = cVar.e();
        this.f43459o = zT ? iE : iE | 48;
        this.f43461q = cVar.v();
        this.f43462r = cVar.S();
        this.f43463s = cVar.l();
        this.f43464t = cVar.m();
        this.f43465u = cVar.p();
        this.f43466v = cVar.h();
        this.f43468x = cVar.f();
        this.f43467w = cVar.g();
    }

    public static b a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return p287u5.c.x(uri).a();
    }

    private static int x(Uri uri) {
        if (uri == null) {
            return -1;
        }
        if (p244r4.f.n(uri)) {
            return 0;
        }
        if (uri.getPath() != null && p244r4.f.l(uri)) {
            return p160l4.a.c(p160l4.a.b(uri.getPath())) ? 2 : 3;
        }
        if (p244r4.f.k(uri)) {
            return 4;
        }
        if (p244r4.f.h(uri)) {
            return 5;
        }
        if (p244r4.f.m(uri)) {
            return 6;
        }
        if (p244r4.f.g(uri)) {
            return 7;
        }
        return p244r4.f.o(uri) ? 8 : -1;
    }

    public p119i5.b b() {
        return this.f43456l;
    }

    public EnumC0588b c() {
        return this.f43446b;
    }

    public int d() {
        return this.f43459o;
    }

    public int e() {
        return this.f43468x;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (f43443y) {
            int i10 = this.f43445a;
            int i11 = bVar.f43445a;
            if (i10 != 0 && i11 != 0 && i10 != i11) {
                return false;
            }
        }
        if (this.f43451g == bVar.f43451g && this.f43460p == bVar.f43460p && this.f43461q == bVar.f43461q && i.a(this.f43447c, bVar.f43447c) && i.a(this.f43446b, bVar.f43446b) && i.a(this.f43467w, bVar.f43467w) && i.a(this.f43449e, bVar.f43449e) && i.a(this.f43456l, bVar.f43456l) && i.a(this.f43453i, bVar.f43453i) && i.a(this.f43454j, bVar.f43454j) && i.a(this.f43457m, bVar.f43457m) && i.a(this.f43458n, bVar.f43458n) && i.a(Integer.valueOf(this.f43459o), Integer.valueOf(bVar.f43459o)) && i.a(this.f43462r, bVar.f43462r) && i.a(this.f43465u, bVar.f43465u) && i.a(this.f43466v, bVar.f43466v) && i.a(this.f43455k, bVar.f43455k) && this.f43452h == bVar.f43452h) {
            d dVar = this.f43463s;
            p048d4.d dVarA = dVar != null ? dVar.a() : null;
            d dVar2 = bVar.f43463s;
            if (i.a(dVarA, dVar2 != null ? dVar2.a() : null) && this.f43468x == bVar.f43468x) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.f43467w;
    }

    public EnumC2576n g() {
        return this.f43466v;
    }

    public d h() {
        return this.f43453i;
    }

    public int hashCode() {
        boolean z10 = f43444z;
        int i10 = z10 ? this.f43445a : 0;
        if (i10 != 0) {
            return i10;
        }
        d dVar = this.f43463s;
        int iA = B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(B5.a.a(0, this.f43446b), this.f43447c), Boolean.valueOf(this.f43451g)), this.f43456l), this.f43457m), this.f43458n), Integer.valueOf(this.f43459o)), Boolean.valueOf(this.f43460p)), Boolean.valueOf(this.f43461q)), this.f43453i), this.f43462r), this.f43454j), this.f43455k), dVar != null ? dVar.a() : null), this.f43465u), this.f43466v), Integer.valueOf(this.f43468x)), Boolean.valueOf(this.f43452h));
        if (z10) {
            this.f43445a = iA;
        }
        return iA;
    }

    public boolean i() {
        return Build.VERSION.SDK_INT >= 29 && this.f43452h;
    }

    public boolean j() {
        return this.f43451g;
    }

    public c k() {
        return this.f43458n;
    }

    public d l() {
        return this.f43463s;
    }

    public int m() {
        g gVar = this.f43454j;
        if (gVar != null) {
            return gVar.f37668b;
        }
        return 2048;
    }

    public int n() {
        g gVar = this.f43454j;
        if (gVar != null) {
            return gVar.f37667a;
        }
        return 2048;
    }

    public f o() {
        return this.f43457m;
    }

    public boolean p() {
        return this.f43450f;
    }

    public p231q5.e q() {
        return this.f43464t;
    }

    public g r() {
        return this.f43454j;
    }

    public Boolean s() {
        return this.f43465u;
    }

    public h t() {
        return this.f43455k;
    }

    public String toString() {
        return i.b(this).b("uri", this.f43447c).b("cacheChoice", this.f43446b).b("decodeOptions", this.f43453i).b("postprocessor", this.f43463s).b("priority", this.f43457m).b("resizeOptions", this.f43454j).b("rotationOptions", this.f43455k).b("bytesRange", this.f43456l).b("resizingAllowedOverride", this.f43465u).b("downsampleOverride", this.f43466v).c("progressiveRenderingEnabled", this.f43450f).c("localThumbnailPreviewsEnabled", this.f43451g).c("loadThumbnailOnly", this.f43452h).b("lowestPermittedRequestLevel", this.f43458n).a("cachesDisabled", this.f43459o).c("isDiskCacheEnabled", this.f43460p).c("isMemoryCacheEnabled", this.f43461q).b("decodePrefetches", this.f43462r).a("delayMs", this.f43468x).toString();
    }

    public synchronized File u() {
        try {
            if (this.f43449e == null) {
                k.g(this.f43447c.getPath());
                this.f43449e = new File(this.f43447c.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f43449e;
    }

    public Uri v() {
        return this.f43447c;
    }

    public int w() {
        return this.f43448d;
    }

    public boolean y(int i10) {
        return (i10 & d()) == 0;
    }

    public Boolean z() {
        return this.f43462r;
    }
}
