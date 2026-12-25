package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2025j implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f28925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f28928d;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.j$a */
    private static class a extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f28929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f28930d;

        a(InterfaceC2029n interfaceC2029n, int i10, int i11) {
            super(interfaceC2029n);
            this.f28929c = i10;
            this.f28930d = i11;
        }

        private void q(p188n4.a aVar) {
            p203o5.e eVar;
            Bitmap bitmapH0;
            int rowBytes;
            if (aVar == null || !aVar.T() || (eVar = (p203o5.e) aVar.M()) == null || eVar.isClosed() || !(eVar instanceof p203o5.f) || (bitmapH0 = ((p203o5.f) eVar).H0()) == null || (rowBytes = bitmapH0.getRowBytes() * bitmapH0.getHeight()) < this.f28929c || rowBytes > this.f28930d) {
                return;
            }
            bitmapH0.prepareToDraw();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void i(p188n4.a aVar, int i10) {
            q(aVar);
            p().c(aVar, i10);
        }
    }

    public C2025j(d0 d0Var, int i10, int i11, boolean z10) {
        p132j4.k.b(Boolean.valueOf(i10 <= i11));
        this.f28925a = (d0) p132j4.k.g(d0Var);
        this.f28926b = i10;
        this.f28927c = i11;
        this.f28928d = z10;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        if (!e0Var.M() || this.f28928d) {
            this.f28925a.b(new a(interfaceC2029n, this.f28926b, this.f28927c), e0Var);
        } else {
            this.f28925a.b(interfaceC2029n, e0Var);
        }
    }
}
