package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class W implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final p174m4.i f28852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p174m4.a f28853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X f28854c;

    class a implements X.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C f28855a;

        a(C c10) {
            this.f28855a = c10;
        }

        @Override // com.facebook.imagepipeline.producers.X.a
        public void a(Throwable th) {
            W.this.l(this.f28855a, th);
        }

        @Override // com.facebook.imagepipeline.producers.X.a
        public void b() {
            W.this.k(this.f28855a);
        }

        @Override // com.facebook.imagepipeline.producers.X.a
        public void c(InputStream inputStream, int i10) throws Throwable {
            if (p301v5.b.d()) {
                p301v5.b.a("NetworkFetcher->onResponse");
            }
            W.this.m(this.f28855a, inputStream, i10);
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        }
    }

    public W(p174m4.i iVar, p174m4.a aVar, X x10) {
        this.f28852a = iVar;
        this.f28853b = aVar;
        this.f28854c = x10;
    }

    protected static float e(int i10, int i11) {
        return i11 > 0 ? i10 / i11 : 1.0f - ((float) Math.exp(((double) (-i10)) / 50000.0d));
    }

    private Map f(C c10, int i10) {
        if (c10.d().f(c10.b(), "NetworkFetchProducer")) {
            return this.f28854c.d(c10, i10);
        }
        return null;
    }

    protected static void j(p174m4.k kVar, int i10, p119i5.b bVar, InterfaceC2029n interfaceC2029n, e0 e0Var) throws Throwable {
        p188n4.a aVarW = p188n4.a.W(kVar.a());
        p203o5.k kVar2 = null;
        try {
            p203o5.k kVar3 = new p203o5.k(aVarW);
            try {
                kVar3.v0(bVar);
                kVar3.b0();
                interfaceC2029n.c(kVar3, i10);
                p203o5.k.e(kVar3);
                p188n4.a.E(aVarW);
            } catch (Throwable th) {
                th = th;
                kVar2 = kVar3;
                p203o5.k.e(kVar2);
                p188n4.a.E(aVarW);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(C c10) {
        c10.d().c(c10.b(), "NetworkFetchProducer", null);
        c10.a().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(C c10, Throwable th) {
        c10.d().k(c10.b(), "NetworkFetchProducer", th, null);
        c10.d().b(c10.b(), "NetworkFetchProducer", false);
        c10.b().s("network");
        c10.a().a(th);
    }

    private boolean n(C c10, e0 e0Var) {
        p175m5.e eVarI = e0Var.e().i();
        if (eVarI != null && eVarI.c() && c10.b().z()) {
            return this.f28854c.c(c10);
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        e0Var.u().d(e0Var, "NetworkFetchProducer");
        C cE = this.f28854c.e(interfaceC2029n, e0Var);
        this.f28854c.a(cE, new a(cE));
    }

    protected long g() {
        return SystemClock.uptimeMillis();
    }

    protected void h(p174m4.k kVar, C c10) throws Throwable {
        Map mapF = f(c10, kVar.size());
        g0 g0VarD = c10.d();
        g0VarD.j(c10.b(), "NetworkFetchProducer", mapF);
        g0VarD.b(c10.b(), "NetworkFetchProducer", true);
        c10.b().s("network");
        j(kVar, c10.e() | 1, c10.f(), c10.a(), c10.b());
    }

    protected void i(p174m4.k kVar, C c10) throws Throwable {
        if (n(c10, c10.b())) {
            long jG = g();
            if (jG - c10.c() >= 100) {
                c10.h(jG);
                c10.d().h(c10.b(), "NetworkFetchProducer", "intermediate_result");
                j(kVar, c10.e(), c10.f(), c10.a(), c10.b());
            }
        }
    }

    protected void m(C c10, InputStream inputStream, int i10) throws Throwable {
        p174m4.k kVarE = i10 > 0 ? this.f28852a.e(i10) : this.f28852a.c();
        byte[] bArr = (byte[]) this.f28853b.get(16384);
        while (true) {
            try {
                int i11 = inputStream.read(bArr);
                if (i11 < 0) {
                    this.f28854c.b(c10, kVarE.size());
                    h(kVarE, c10);
                    this.f28853b.a(bArr);
                    kVarE.close();
                    return;
                }
                if (i11 > 0) {
                    kVarE.write(bArr, 0, i11);
                    i(kVarE, c10);
                    c10.a().d(e(kVarE.size(), i10));
                }
            } catch (Throwable th) {
                this.f28853b.a(bArr);
                kVarE.close();
                throw th;
            }
        }
    }
}
