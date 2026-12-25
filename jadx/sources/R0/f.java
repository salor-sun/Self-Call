package R0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f13995d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f13997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13998g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f13992a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13993b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13994c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f13996e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f13999h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f14000i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14001j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List f14002k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List f14003l = new ArrayList();

    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(m mVar) {
        this.f13995d = mVar;
    }

    @Override // R0.d
    public void a(d dVar) {
        Iterator it = this.f14003l.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f14001j) {
                return;
            }
        }
        this.f13994c = true;
        d dVar2 = this.f13992a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f13993b) {
            this.f13995d.a(this);
            return;
        }
        f fVar = null;
        int i10 = 0;
        for (f fVar2 : this.f14003l) {
            if (!(fVar2 instanceof g)) {
                i10++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i10 == 1 && fVar.f14001j) {
            g gVar = this.f14000i;
            if (gVar != null) {
                if (!gVar.f14001j) {
                    return;
                } else {
                    this.f13997f = this.f13999h * gVar.f13998g;
                }
            }
            d(fVar.f13998g + this.f13997f);
        }
        d dVar3 = this.f13992a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f14002k.add(dVar);
        if (this.f14001j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f14003l.clear();
        this.f14002k.clear();
        this.f14001j = false;
        this.f13998g = 0;
        this.f13994c = false;
        this.f13993b = false;
    }

    public void d(int i10) {
        if (this.f14001j) {
            return;
        }
        this.f14001j = true;
        this.f13998g = i10;
        for (d dVar : this.f14002k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f13995d.f14028b.r());
        sb2.append(":");
        sb2.append(this.f13996e);
        sb2.append("(");
        sb2.append(this.f14001j ? Integer.valueOf(this.f13998g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f14003l.size());
        sb2.append(":d=");
        sb2.append(this.f14002k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
