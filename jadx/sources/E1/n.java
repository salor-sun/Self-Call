package E1;

import G1.AbstractC0879a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1937u f4450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f4451b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f4452c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o.a f4453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o.a f4454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4455f;

    public n(AbstractC1937u abstractC1937u) {
        this.f4450a = abstractC1937u;
        o.a aVar = o.a.f4457e;
        this.f4453d = aVar;
        this.f4454e = aVar;
        this.f4455f = false;
    }

    private int c() {
        return this.f4452c.length - 1;
    }

    private void g(ByteBuffer byteBuffer) {
        boolean z10;
        for (boolean z11 = true; z11; z11 = z10) {
            z10 = false;
            for (int i10 = 0; i10 <= c(); i10++) {
                if (!this.f4452c[i10].hasRemaining()) {
                    o oVar = (o) this.f4451b.get(i10);
                    if (!oVar.c()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f4452c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : o.f4456a;
                        long jRemaining = byteBuffer2.remaining();
                        oVar.f(byteBuffer2);
                        this.f4452c[i10] = oVar.d();
                        z10 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f4452c[i10].hasRemaining();
                    } else if (!this.f4452c[i10].hasRemaining() && i10 < c()) {
                        ((o) this.f4451b.get(i10 + 1)).g();
                    }
                }
            }
        }
    }

    public o.a a(o.a aVar) throws o.b {
        if (aVar.equals(o.a.f4457e)) {
            throw new o.b(aVar);
        }
        for (int i10 = 0; i10 < this.f4450a.size(); i10++) {
            o oVar = (o) this.f4450a.get(i10);
            o.a aVarE = oVar.e(aVar);
            if (oVar.b()) {
                AbstractC0879a.g(!aVarE.equals(o.a.f4457e));
                aVar = aVarE;
            }
        }
        this.f4454e = aVar;
        return aVar;
    }

    public void b() {
        this.f4451b.clear();
        this.f4453d = this.f4454e;
        this.f4455f = false;
        for (int i10 = 0; i10 < this.f4450a.size(); i10++) {
            o oVar = (o) this.f4450a.get(i10);
            oVar.flush();
            if (oVar.b()) {
                this.f4451b.add(oVar);
            }
        }
        this.f4452c = new ByteBuffer[this.f4451b.size()];
        for (int i11 = 0; i11 <= c(); i11++) {
            this.f4452c[i11] = ((o) this.f4451b.get(i11)).d();
        }
    }

    public ByteBuffer d() {
        if (!f()) {
            return o.f4456a;
        }
        ByteBuffer byteBuffer = this.f4452c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(o.f4456a);
        return this.f4452c[c()];
    }

    public boolean e() {
        return this.f4455f && ((o) this.f4451b.get(c())).c() && !this.f4452c[c()].hasRemaining();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f4450a.size() != nVar.f4450a.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f4450a.size(); i10++) {
            if (this.f4450a.get(i10) != nVar.f4450a.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean f() {
        return !this.f4451b.isEmpty();
    }

    public void h() {
        if (!f() || this.f4455f) {
            return;
        }
        this.f4455f = true;
        ((o) this.f4451b.get(0)).g();
    }

    public int hashCode() {
        return this.f4450a.hashCode();
    }

    public void i(ByteBuffer byteBuffer) {
        if (!f() || this.f4455f) {
            return;
        }
        g(byteBuffer);
    }

    public void j() {
        for (int i10 = 0; i10 < this.f4450a.size(); i10++) {
            o oVar = (o) this.f4450a.get(i10);
            oVar.flush();
            oVar.reset();
        }
        this.f4452c = new ByteBuffer[0];
        o.a aVar = o.a.f4457e;
        this.f4453d = aVar;
        this.f4454e = aVar;
        this.f4455f = false;
    }
}
