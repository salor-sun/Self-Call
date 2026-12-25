package com.facebook.imagepipeline.producers;

import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class L implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p174m4.i f28801b;

    class a extends m0 {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p287u5.b f28802v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ g0 f28803w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ e0 f28804x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC2029n interfaceC2029n, g0 g0Var, e0 e0Var, String str, p287u5.b bVar, g0 g0Var2, e0 e0Var2) {
            super(interfaceC2029n, g0Var, e0Var, str);
            this.f28802v = bVar;
            this.f28803w = g0Var2;
            this.f28804x = e0Var2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p104h4.h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(p203o5.k kVar) {
            p203o5.k.e(kVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p104h4.h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public p203o5.k c() {
            p203o5.k kVarE = L.this.e(this.f28802v);
            if (kVarE == null) {
                this.f28803w.b(this.f28804x, L.this.f(), false);
                this.f28804x.j("local", "fetch");
                return null;
            }
            kVarE.b0();
            this.f28803w.b(this.f28804x, L.this.f(), true);
            this.f28804x.j("local", "fetch");
            this.f28804x.o("image_color_space", kVarE.s());
            return kVarE;
        }
    }

    class b extends AbstractC2021f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f28806a;

        b(m0 m0Var) {
            this.f28806a = m0Var;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f28806a.a();
        }
    }

    protected L(Executor executor, p174m4.i iVar) {
        this.f28800a = executor;
        this.f28801b = iVar;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        g0 g0VarU = e0Var.u();
        p287u5.b bVarE = e0Var.E();
        e0Var.j("local", "fetch");
        a aVar = new a(interfaceC2029n, g0VarU, e0Var, f(), bVarE, g0VarU, e0Var);
        e0Var.b(new b(aVar));
        this.f28800a.execute(aVar);
    }

    protected p203o5.k c(InputStream inputStream, int i10) {
        p188n4.a aVarW = null;
        try {
            aVarW = i10 <= 0 ? p188n4.a.W(this.f28801b.a(inputStream)) : p188n4.a.W(this.f28801b.b(inputStream, i10));
            p203o5.k kVar = new p203o5.k(aVarW);
            p132j4.b.b(inputStream);
            p188n4.a.E(aVarW);
            return kVar;
        } catch (Throwable th) {
            p132j4.b.b(inputStream);
            p188n4.a.E(aVarW);
            throw th;
        }
    }

    protected p203o5.k d(InputStream inputStream, int i10) {
        return c(inputStream, i10);
    }

    protected abstract p203o5.k e(p287u5.b bVar);

    protected abstract String f();
}
