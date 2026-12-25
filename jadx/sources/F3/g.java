package F3;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5194a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f5195b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.e f5196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f5197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class f5200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h.e f5201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private D3.h f5202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f5203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class f5204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f5205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f5206m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private D3.f f5207n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.bumptech.glide.h f5208o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j f5209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f5210q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f5211r;

    g() {
    }

    void a() {
        this.f5196c = null;
        this.f5197d = null;
        this.f5207n = null;
        this.f5200g = null;
        this.f5204k = null;
        this.f5202i = null;
        this.f5208o = null;
        this.f5203j = null;
        this.f5209p = null;
        this.f5194a.clear();
        this.f5205l = false;
        this.f5195b.clear();
        this.f5206m = false;
    }

    G3.b b() {
        return this.f5196c.a();
    }

    List c() {
        if (!this.f5206m) {
            this.f5206m = true;
            this.f5195b.clear();
            List listG = g();
            int size = listG.size();
            for (int i10 = 0; i10 < size; i10++) {
                J3.n.a aVar = (J3.n.a) listG.get(i10);
                if (!this.f5195b.contains(aVar.f7844a)) {
                    this.f5195b.add(aVar.f7844a);
                }
                for (int i11 = 0; i11 < aVar.f7845b.size(); i11++) {
                    if (!this.f5195b.contains(aVar.f7845b.get(i11))) {
                        this.f5195b.add(aVar.f7845b.get(i11));
                    }
                }
            }
        }
        return this.f5195b;
    }

    H3.a d() {
        return this.f5201h.a();
    }

    j e() {
        return this.f5209p;
    }

    int f() {
        return this.f5199f;
    }

    List g() {
        if (!this.f5205l) {
            this.f5205l = true;
            this.f5194a.clear();
            List listI = this.f5196c.h().i(this.f5197d);
            int size = listI.size();
            for (int i10 = 0; i10 < size; i10++) {
                J3.n.a aVarA = ((J3.n) listI.get(i10)).a(this.f5197d, this.f5198e, this.f5199f, this.f5202i);
                if (aVarA != null) {
                    this.f5194a.add(aVarA);
                }
            }
        }
        return this.f5194a;
    }

    t h(Class cls) {
        return this.f5196c.h().h(cls, this.f5200g, this.f5204k);
    }

    Class i() {
        return this.f5197d.getClass();
    }

    List j(File file) {
        return this.f5196c.h().i(file);
    }

    D3.h k() {
        return this.f5202i;
    }

    com.bumptech.glide.h l() {
        return this.f5208o;
    }

    List m() {
        return this.f5196c.h().j(this.f5197d.getClass(), this.f5200g, this.f5204k);
    }

    D3.k n(v vVar) {
        return this.f5196c.h().k(vVar);
    }

    com.bumptech.glide.load.data.e o(Object obj) {
        return this.f5196c.h().l(obj);
    }

    D3.f p() {
        return this.f5207n;
    }

    D3.d q(Object obj) {
        return this.f5196c.h().m(obj);
    }

    Class r() {
        return this.f5204k;
    }

    D3.l s(Class cls) {
        D3.l lVar = (D3.l) this.f5203j.get(cls);
        if (lVar == null) {
            for (Map.Entry entry : this.f5203j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    lVar = (D3.l) entry.getValue();
                    break;
                }
            }
        }
        if (lVar != null) {
            return lVar;
        }
        if (!this.f5203j.isEmpty() || !this.f5210q) {
            return L3.h.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.f5198e;
    }

    boolean u(Class cls) {
        return h(cls) != null;
    }

    void v(com.bumptech.glide.e eVar, Object obj, D3.f fVar, int i10, int i11, j jVar, Class cls, Class cls2, com.bumptech.glide.h hVar, D3.h hVar2, Map map, boolean z10, boolean z11, h.e eVar2) {
        this.f5196c = eVar;
        this.f5197d = obj;
        this.f5207n = fVar;
        this.f5198e = i10;
        this.f5199f = i11;
        this.f5209p = jVar;
        this.f5200g = cls;
        this.f5201h = eVar2;
        this.f5204k = cls2;
        this.f5208o = hVar;
        this.f5202i = hVar2;
        this.f5203j = map;
        this.f5210q = z10;
        this.f5211r = z11;
    }

    boolean w(v vVar) {
        return this.f5196c.h().n(vVar);
    }

    boolean x() {
        return this.f5211r;
    }

    boolean y(D3.f fVar) {
        List listG = g();
        int size = listG.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((J3.n.a) listG.get(i10)).f7844a.equals(fVar)) {
                return true;
            }
        }
        return false;
    }
}
