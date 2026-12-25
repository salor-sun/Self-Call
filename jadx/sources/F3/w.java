package F3;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class w implements f, com.bumptech.glide.load.data.d.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f.a f5371q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final g f5372r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5373s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5374t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private D3.f f5375u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f5376v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f5377w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile J3.n.a f5378x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private File f5379y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private x f5380z;

    w(g gVar, f.a aVar) {
        this.f5372r = gVar;
        this.f5371q = aVar;
    }

    private boolean a() {
        return this.f5377w < this.f5376v.size();
    }

    @Override // F3.f
    public boolean b() {
        p005a4.b.a("ResourceCacheGenerator.startNext");
        try {
            List listC = this.f5372r.c();
            boolean z10 = false;
            if (listC.isEmpty()) {
                p005a4.b.e();
                return false;
            }
            List listM = this.f5372r.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.f5372r.r())) {
                    p005a4.b.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f5372r.i() + " to " + this.f5372r.r());
            }
            while (true) {
                if (this.f5376v != null && a()) {
                    this.f5378x = null;
                    while (!z10 && a()) {
                        List list = this.f5376v;
                        int i10 = this.f5377w;
                        this.f5377w = i10 + 1;
                        this.f5378x = ((J3.n) list.get(i10)).a(this.f5379y, this.f5372r.t(), this.f5372r.f(), this.f5372r.k());
                        if (this.f5378x != null && this.f5372r.u(this.f5378x.f7846c.a())) {
                            this.f5378x.f7846c.f(this.f5372r.l(), this);
                            z10 = true;
                        }
                    }
                    p005a4.b.e();
                    return z10;
                }
                int i11 = this.f5374t + 1;
                this.f5374t = i11;
                if (i11 >= listM.size()) {
                    int i12 = this.f5373s + 1;
                    this.f5373s = i12;
                    if (i12 >= listC.size()) {
                        p005a4.b.e();
                        return false;
                    }
                    this.f5374t = 0;
                }
                D3.f fVar = (D3.f) listC.get(this.f5373s);
                Class cls = (Class) listM.get(this.f5374t);
                this.f5380z = new x(this.f5372r.b(), fVar, this.f5372r.p(), this.f5372r.t(), this.f5372r.f(), this.f5372r.s(cls), cls, this.f5372r.k());
                File fileA = this.f5372r.d().a(this.f5380z);
                this.f5379y = fileA;
                if (fileA != null) {
                    this.f5375u = fVar;
                    this.f5376v = this.f5372r.j(fileA);
                    this.f5377w = 0;
                }
            }
        } catch (Throwable th) {
            p005a4.b.e();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void c(Exception exc) {
        this.f5371q.g(this.f5380z, exc, this.f5378x.f7846c, D3.a.RESOURCE_DISK_CACHE);
    }

    @Override // F3.f
    public void cancel() {
        J3.n.a aVar = this.f5378x;
        if (aVar != null) {
            aVar.f7846c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public void e(Object obj) {
        this.f5371q.a(this.f5375u, obj, this.f5378x.f7846c, D3.a.RESOURCE_DISK_CACHE, this.f5380z);
    }
}
