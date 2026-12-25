package F3;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class c implements f, com.bumptech.glide.load.data.d.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f5180q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final g f5181r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f.a f5182s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5183t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private D3.f f5184u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f5185v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f5186w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile J3.n.a f5187x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private File f5188y;

    c(g gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean a() {
        return this.f5186w < this.f5185v.size();
    }

    @Override // F3.f
    public boolean b() {
        p005a4.b.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z10 = false;
                if (this.f5185v != null && a()) {
                    this.f5187x = null;
                    while (!z10 && a()) {
                        List list = this.f5185v;
                        int i10 = this.f5186w;
                        this.f5186w = i10 + 1;
                        this.f5187x = ((J3.n) list.get(i10)).a(this.f5188y, this.f5181r.t(), this.f5181r.f(), this.f5181r.k());
                        if (this.f5187x != null && this.f5181r.u(this.f5187x.f7846c.a())) {
                            this.f5187x.f7846c.f(this.f5181r.l(), this);
                            z10 = true;
                        }
                    }
                    p005a4.b.e();
                    return z10;
                }
                int i11 = this.f5183t + 1;
                this.f5183t = i11;
                if (i11 >= this.f5180q.size()) {
                    p005a4.b.e();
                    return false;
                }
                D3.f fVar = (D3.f) this.f5180q.get(this.f5183t);
                File fileA = this.f5181r.d().a(new d(fVar, this.f5181r.p()));
                this.f5188y = fileA;
                if (fileA != null) {
                    this.f5184u = fVar;
                    this.f5185v = this.f5181r.j(fileA);
                    this.f5186w = 0;
                }
            } catch (Throwable th) {
                p005a4.b.e();
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f5182s.g(this.f5184u, exc, this.f5187x.f7846c, D3.a.DATA_DISK_CACHE);
    }

    @Override // F3.f
    public void cancel() {
        J3.n.a aVar = this.f5187x;
        if (aVar != null) {
            aVar.f7846c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void e(Object obj) {
        this.f5182s.a(this.f5184u, obj, this.f5187x.f7846c, D3.a.DATA_DISK_CACHE, this.f5184u);
    }

    c(List list, g gVar, f.a aVar) {
        this.f5183t = -1;
        this.f5180q = list;
        this.f5181r = gVar;
        this.f5182s = aVar;
    }
}
