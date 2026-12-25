package Q1;

import G1.AbstractC0879a;
import android.net.Uri;
import java.util.Map;
import p023b8.Y;

/* JADX INFO: renamed from: Q1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1256l implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f13594a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private D1.A.f f13595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f13596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private I1.f.a f13597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f13598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p046d2.k f13599f;

    private u b(D1.A.f fVar) {
        I1.f.a aVarC = this.f13597d;
        if (aVarC == null) {
            aVarC = new I1.p.b().c(this.f13598e);
        }
        Uri uri = fVar.f2729c;
        K k10 = new K(uri == null ? null : uri.toString(), fVar.f2734h, aVarC);
        Y it = fVar.f2731e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            k10.c((String) entry.getKey(), (String) entry.getValue());
        }
        C1252h.b bVarE = new C1252h.b().f(fVar.f2727a, J.f13500d).c(fVar.f2732f).d(fVar.f2733g).e(p066e8.f.o(fVar.f2736j));
        p046d2.k kVar = this.f13599f;
        if (kVar != null) {
            bVarE.b(kVar);
        }
        C1252h c1252hA = bVarE.a(k10);
        c1252hA.G(0, fVar.d());
        return c1252hA;
    }

    @Override // Q1.w
    public u a(D1.A a10) {
        u uVar;
        AbstractC0879a.e(a10.f2669b);
        D1.A.f fVar = a10.f2669b.f2772c;
        if (fVar == null) {
            return u.f13620a;
        }
        synchronized (this.f13594a) {
            try {
                if (!fVar.equals(this.f13595b)) {
                    this.f13595b = fVar;
                    this.f13596c = b(fVar);
                }
                uVar = (u) AbstractC0879a.e(this.f13596c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }
}
