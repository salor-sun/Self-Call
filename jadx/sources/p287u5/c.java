package p287u5;

import android.net.Uri;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p119i5.b;
import p119i5.d;
import p119i5.f;
import p119i5.g;
import p119i5.h;
import p132j4.k;
import p133j5.C2582u;
import p133j5.EnumC2576n;
import p231q5.e;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Set f43479t = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e f43493n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f43497r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f43480a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b.c f43481b = b.c.FULL_FETCH;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f43482c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f43483d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f43484e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f43485f = d.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.EnumC0588b f43486g = b.EnumC0588b.DEFAULT;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f43487h = C2582u.K().a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f43488i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f43489j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f f43490k = f.HIGH;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private d f43491l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f43492m = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f43494o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Boolean f43495p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private EnumC2576n f43496q = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f43498s = null;

    public static class a extends RuntimeException {
        public a(String str) {
            super("Invalid request builder: " + str);
        }
    }

    private c() {
    }

    private c B(int i10) {
        this.f43482c = i10;
        if (this.f43486g != b.EnumC0588b.DYNAMIC) {
            this.f43498s = null;
        }
        return this;
    }

    public static c b(b bVar) {
        return x(bVar.v()).F(bVar.h()).z(bVar.b()).A(bVar.c()).H(bVar.j()).G(bVar.i()).I(bVar.k()).B(bVar.d()).J(bVar.l()).K(bVar.p()).M(bVar.o()).N(bVar.r()).L(bVar.q()).P(bVar.t()).Q(bVar.z()).C(bVar.e()).D(bVar.f()).E(bVar.g()).O(bVar.s());
    }

    public static boolean s(Uri uri) {
        Set set = f43479t;
        if (set != null && uri != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(uri.getScheme())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static c x(Uri uri) {
        return new c().R(uri);
    }

    public c A(b.EnumC0588b enumC0588b) {
        this.f43486g = enumC0588b;
        return this;
    }

    public c C(int i10) {
        this.f43497r = i10;
        return this;
    }

    public c D(String str) {
        this.f43498s = str;
        return this;
    }

    public c E(EnumC2576n enumC2576n) {
        this.f43496q = enumC2576n;
        return this;
    }

    public c F(d dVar) {
        this.f43485f = dVar;
        return this;
    }

    public c G(boolean z10) {
        this.f43489j = z10;
        return this;
    }

    public c H(boolean z10) {
        this.f43488i = z10;
        return this;
    }

    public c I(b.c cVar) {
        this.f43481b = cVar;
        return this;
    }

    public c J(d dVar) {
        this.f43491l = dVar;
        return this;
    }

    public c K(boolean z10) {
        this.f43487h = z10;
        return this;
    }

    public c L(e eVar) {
        this.f43493n = eVar;
        return this;
    }

    public c M(f fVar) {
        this.f43490k = fVar;
        return this;
    }

    public c N(g gVar) {
        this.f43483d = gVar;
        return this;
    }

    public c O(Boolean bool) {
        this.f43495p = bool;
        return this;
    }

    public c P(h hVar) {
        this.f43484e = hVar;
        return this;
    }

    public c Q(Boolean bool) {
        this.f43492m = bool;
        return this;
    }

    public c R(Uri uri) {
        k.g(uri);
        this.f43480a = uri;
        return this;
    }

    public Boolean S() {
        return this.f43492m;
    }

    protected void T() {
        Uri uri = this.f43480a;
        if (uri == null) {
            throw new a("Source must be set!");
        }
        if (p244r4.f.m(uri)) {
            if (!this.f43480a.isAbsolute()) {
                throw new a("Resource URI path must be absolute.");
            }
            if (this.f43480a.getPath().isEmpty()) {
                throw new a("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.f43480a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new a("Resource URI path must be a resource id.");
            }
        }
        if (p244r4.f.h(this.f43480a) && !this.f43480a.isAbsolute()) {
            throw new a("Asset URI path must be absolute.");
        }
    }

    public b a() {
        T();
        return new b(this);
    }

    public b c() {
        return this.f43494o;
    }

    public b.EnumC0588b d() {
        return this.f43486g;
    }

    public int e() {
        return this.f43482c;
    }

    public int f() {
        return this.f43497r;
    }

    public String g() {
        return this.f43498s;
    }

    public EnumC2576n h() {
        return this.f43496q;
    }

    public d i() {
        return this.f43485f;
    }

    public boolean j() {
        return this.f43489j;
    }

    public b.c k() {
        return this.f43481b;
    }

    public d l() {
        return this.f43491l;
    }

    public e m() {
        return this.f43493n;
    }

    public f n() {
        return this.f43490k;
    }

    public g o() {
        return this.f43483d;
    }

    public Boolean p() {
        return this.f43495p;
    }

    public h q() {
        return this.f43484e;
    }

    public Uri r() {
        return this.f43480a;
    }

    public boolean t() {
        if ((this.f43482c & 48) == 0) {
            return p244r4.f.n(this.f43480a) || s(this.f43480a);
        }
        return false;
    }

    public boolean u() {
        return this.f43488i;
    }

    public boolean v() {
        return (this.f43482c & 15) == 0;
    }

    public boolean w() {
        return this.f43487h;
    }

    public c y(boolean z10) {
        return z10 ? P(h.c()) : P(h.e());
    }

    public c z(b bVar) {
        this.f43494o = bVar;
        return this;
    }
}
