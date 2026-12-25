package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public class t0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0[] f29027a;

    private class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f29028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f29029d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p119i5.g f29030e;

        public a(InterfaceC2029n interfaceC2029n, e0 e0Var, int i10) {
            super(interfaceC2029n);
            this.f29028c = e0Var;
            this.f29029d = i10;
            this.f29030e = e0Var.E().r();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2034t, com.facebook.imagepipeline.producers.AbstractC2018c
        protected void h(Throwable th) {
            if (t0.this.e(this.f29029d + 1, p(), this.f29028c)) {
                return;
            }
            p().a(th);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(p203o5.k kVar, int i10) {
            if (kVar != null && (AbstractC2018c.f(i10) || v0.c(kVar, this.f29030e))) {
                p().c(kVar, i10);
            } else if (AbstractC2018c.e(i10)) {
                p203o5.k.e(kVar);
                if (t0.this.e(this.f29029d + 1, p(), this.f29028c)) {
                    return;
                }
                p().c(null, 1);
            }
        }
    }

    public t0(u0... u0VarArr) {
        u0[] u0VarArr2 = (u0[]) p132j4.k.g(u0VarArr);
        this.f29027a = u0VarArr2;
        p132j4.k.e(0, u0VarArr2.length);
    }

    private int d(int i10, p119i5.g gVar) {
        while (true) {
            u0[] u0VarArr = this.f29027a;
            if (i10 >= u0VarArr.length) {
                return -1;
            }
            if (u0VarArr[i10].a(gVar)) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(int i10, InterfaceC2029n interfaceC2029n, e0 e0Var) {
        int iD = d(i10, e0Var.E().r());
        if (iD == -1) {
            return false;
        }
        this.f29027a[iD].b(new a(interfaceC2029n, e0Var, iD), e0Var);
        return true;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        if (e0Var.E().r() == null) {
            interfaceC2029n.c(null, 1);
        } else {
            if (e(0, interfaceC2029n, e0Var)) {
                return;
            }
            interfaceC2029n.c(null, 1);
        }
    }
}
