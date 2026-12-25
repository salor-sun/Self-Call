package com.facebook.imagepipeline.producers;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p133j5.InterfaceC2565c;

/* JADX INFO: loaded from: classes.dex */
public class Y implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p132j4.n f28857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p105h5.k f28858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p174m4.i f28859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p174m4.a f28860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f28861e;

    class a implements p047d3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g0 f28862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0 f28863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC2029n f28864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p048d4.d f28865d;

        a(g0 g0Var, e0 e0Var, InterfaceC2029n interfaceC2029n, p048d4.d dVar) {
            this.f28862a = g0Var;
            this.f28863b = e0Var;
            this.f28864c = interfaceC2029n;
            this.f28865d = dVar;
        }

        @Override // p047d3.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(p047d3.f fVar) {
            if (Y.g(fVar)) {
                this.f28862a.c(this.f28863b, "PartialDiskCacheProducer", null);
                this.f28864c.b();
            } else if (fVar.n()) {
                this.f28862a.k(this.f28863b, "PartialDiskCacheProducer", fVar.i(), null);
                Y.this.i(this.f28864c, this.f28863b, this.f28865d, null);
            } else {
                p203o5.k kVar = (p203o5.k) fVar.j();
                if (kVar != null) {
                    g0 g0Var = this.f28862a;
                    e0 e0Var = this.f28863b;
                    g0Var.j(e0Var, "PartialDiskCacheProducer", Y.f(g0Var, e0Var, true, kVar.M()));
                    p119i5.b bVarG = p119i5.b.g(kVar.M() - 1);
                    kVar.v0(bVarG);
                    int iM = kVar.M();
                    p287u5.b bVarE = this.f28863b.E();
                    if (bVarG.c(bVarE.b())) {
                        this.f28863b.j("disk", "partial");
                        this.f28862a.b(this.f28863b, "PartialDiskCacheProducer", true);
                        this.f28864c.c(kVar, 9);
                    } else {
                        this.f28864c.c(kVar, 8);
                        Y.this.i(this.f28864c, new l0(p287u5.c.b(bVarE).z(p119i5.b.d(iM - 1)).a(), this.f28863b), this.f28865d, kVar);
                    }
                } else {
                    g0 g0Var2 = this.f28862a;
                    e0 e0Var2 = this.f28863b;
                    g0Var2.j(e0Var2, "PartialDiskCacheProducer", Y.f(g0Var2, e0Var2, false, 0));
                    Y.this.i(this.f28864c, this.f28863b, this.f28865d, kVar);
                }
            }
            return null;
        }
    }

    class b extends AbstractC2021f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f28867a;

        b(AtomicBoolean atomicBoolean) {
            this.f28867a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f28867a.set(true);
        }
    }

    private static class c extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p132j4.n f28869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p048d4.d f28870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p174m4.i f28871e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p174m4.a f28872f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final p203o5.k f28873g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f28874h;

        private void q(InputStream inputStream, OutputStream outputStream, int i10) throws IOException {
            byte[] bArr = (byte[]) this.f28872f.get(16384);
            int i11 = i10;
            while (i11 > 0) {
                try {
                    int i12 = inputStream.read(bArr, 0, Math.min(16384, i11));
                    if (i12 < 0) {
                        break;
                    } else if (i12 > 0) {
                        outputStream.write(bArr, 0, i12);
                        i11 -= i12;
                    }
                } catch (Throwable th) {
                    this.f28872f.a(bArr);
                    throw th;
                }
            }
            this.f28872f.a(bArr);
            if (i11 > 0) {
                throw new IOException(String.format(null, "Failed to read %d bytes - finished %d short", Integer.valueOf(i10), Integer.valueOf(i11)));
            }
        }

        private p174m4.k r(p203o5.k kVar, p203o5.k kVar2) throws IOException {
            int i10 = ((p119i5.b) p132j4.k.g(kVar2.o())).f37633a;
            p174m4.k kVarE = this.f28871e.e(kVar2.M() + i10);
            q(kVar.E(), kVarE, i10);
            q(kVar2.E(), kVarE, kVar2.M());
            return kVarE;
        }

        private void t(p174m4.k kVar) throws Throwable {
            p203o5.k kVar2;
            Throwable th;
            p188n4.a aVarW = p188n4.a.W(kVar.a());
            try {
                kVar2 = new p203o5.k(aVarW);
                try {
                    kVar2.b0();
                    p().c(kVar2, 1);
                    p203o5.k.e(kVar2);
                    p188n4.a.E(aVarW);
                } catch (Throwable th2) {
                    th = th2;
                    p203o5.k.e(kVar2);
                    p188n4.a.E(aVarW);
                    throw th;
                }
            } catch (Throwable th3) {
                kVar2 = null;
                th = th3;
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void i(p203o5.k kVar, int i10) {
            if (AbstractC2018c.f(i10)) {
                return;
            }
            if (this.f28873g == null || kVar == null || kVar.o() == null) {
                if (!this.f28874h || !AbstractC2018c.n(i10, 8) || !AbstractC2018c.e(i10) || kVar == null || kVar.z() == p006a5.c.f19939d) {
                    p().c(kVar, i10);
                    return;
                } else {
                    ((InterfaceC2565c) this.f28869c.get()).b().p(this.f28870d, kVar);
                    p().c(kVar, i10);
                    return;
                }
            }
            try {
                try {
                    t(r(this.f28873g, kVar));
                } catch (IOException e10) {
                    p146k4.a.n("PartialDiskCacheProducer", "Error while merging image data", e10);
                    p().a(e10);
                }
                kVar.close();
                this.f28873g.close();
                ((InterfaceC2565c) this.f28869c.get()).b().s(this.f28870d);
            } catch (Throwable th) {
                kVar.close();
                this.f28873g.close();
                throw th;
            }
        }

        private c(InterfaceC2029n interfaceC2029n, p132j4.n nVar, p048d4.d dVar, p174m4.i iVar, p174m4.a aVar, p203o5.k kVar, boolean z10) {
            super(interfaceC2029n);
            this.f28869c = nVar;
            this.f28870d = dVar;
            this.f28871e = iVar;
            this.f28872f = aVar;
            this.f28873g = kVar;
            this.f28874h = z10;
        }
    }

    public Y(p132j4.n nVar, p105h5.k kVar, p174m4.i iVar, p174m4.a aVar, d0 d0Var) {
        this.f28857a = nVar;
        this.f28858b = kVar;
        this.f28859c = iVar;
        this.f28860d = aVar;
        this.f28861e = d0Var;
    }

    private static Uri e(p287u5.b bVar) {
        return bVar.v().buildUpon().appendQueryParameter("fresco_partial", "true").build();
    }

    static Map f(g0 g0Var, e0 e0Var, boolean z10, int i10) {
        if (g0Var.f(e0Var, "PartialDiskCacheProducer")) {
            return z10 ? p132j4.g.of("cached_value_found", String.valueOf(z10), "encodedImageSize", String.valueOf(i10)) : p132j4.g.of("cached_value_found", String.valueOf(z10));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g(p047d3.f fVar) {
        if (fVar.l()) {
            return true;
        }
        return fVar.n() && (fVar.i() instanceof CancellationException);
    }

    private p047d3.d h(InterfaceC2029n interfaceC2029n, e0 e0Var, p048d4.d dVar) {
        return new a(e0Var.u(), e0Var, interfaceC2029n, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(InterfaceC2029n interfaceC2029n, e0 e0Var, p048d4.d dVar, p203o5.k kVar) {
        this.f28861e.b(new c(interfaceC2029n, this.f28857a, dVar, this.f28859c, this.f28860d, kVar, e0Var.E().y(32)), e0Var);
    }

    private void j(AtomicBoolean atomicBoolean, e0 e0Var) {
        e0Var.b(new b(atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        p287u5.b bVarE = e0Var.E();
        boolean zY = e0Var.E().y(16);
        boolean zY2 = e0Var.E().y(32);
        if (!zY && !zY2) {
            this.f28861e.b(interfaceC2029n, e0Var);
            return;
        }
        g0 g0VarU = e0Var.u();
        g0VarU.d(e0Var, "PartialDiskCacheProducer");
        p048d4.d dVarA = this.f28858b.a(bVarE, e(bVarE), e0Var.a());
        if (!zY) {
            g0VarU.j(e0Var, "PartialDiskCacheProducer", f(g0VarU, e0Var, false, 0));
            i(interfaceC2029n, e0Var, dVarA, null);
        } else {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ((InterfaceC2565c) this.f28857a.get()).b().m(dVarA, atomicBoolean).e(h(interfaceC2029n, e0Var, dVarA));
            j(atomicBoolean, e0Var);
        }
    }
}
