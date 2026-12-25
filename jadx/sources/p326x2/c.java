package p326x2;

import G1.G;
import G1.H;
import G1.M;
import java.nio.ByteBuffer;
import p228q2.b;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p228q2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f45121a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G f45122b = new G();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private M f45123c;

    @Override // p228q2.c
    protected D1.H b(b bVar, ByteBuffer byteBuffer) {
        D1.H.a eVar;
        M m10 = this.f45123c;
        if (m10 == null || bVar.f41896z != m10.f()) {
            M m11 = new M(bVar.f8133v);
            this.f45123c = m11;
            m11.a(bVar.f8133v - bVar.f41896z);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f45121a.Z(bArrArray, iLimit);
        this.f45122b.o(bArrArray, iLimit);
        this.f45122b.r(39);
        long jH = (((long) this.f45122b.h(1)) << 32) | ((long) this.f45122b.h(32));
        this.f45122b.r(20);
        int iH = this.f45122b.h(12);
        int iH2 = this.f45122b.h(8);
        this.f45121a.c0(14);
        if (iH2 == 0) {
            eVar = new e();
        } else if (iH2 == 255) {
            eVar = a.d(this.f45121a, iH, jH);
        } else if (iH2 == 4) {
            eVar = f.d(this.f45121a);
        } else if (iH2 != 5) {
            eVar = iH2 != 6 ? null : g.d(this.f45121a, jH, this.f45123c);
        } else {
            eVar = d.d(this.f45121a, jH, this.f45123c);
        }
        return eVar == null ? new D1.H(new D1.H.a[0]) : new D1.H(eVar);
    }
}
