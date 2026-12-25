package expo.modules.image.okhttp;

import B9.b;
import Hc.D;
import Hc.E;
import Hc.v;
import Hc.z;
import J3.n;
import J3.o;
import J3.r;
import p064e6.f;
import p064e6.h;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f34966a;

    /* JADX INFO: renamed from: expo.modules.image.okhttp.a$a, reason: collision with other inner class name */
    public static final class C0460a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z f34967a;

        public C0460a(z zVar) {
            p026bb.n.g(zVar, "commonClient");
            this.f34967a = zVar;
        }

        @Override // J3.o
        public n c(r rVar) {
            p026bb.n.g(rVar, "multiFactory");
            return new a(this.f34967a);
        }

        @Override // J3.o
        public void e() {
        }
    }

    public a(z zVar) {
        p026bb.n.g(zVar, "commonClient");
        this.f34966a = zVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D f(final b bVar, v.a aVar) {
        p026bb.n.g(aVar, "chain");
        D dA = aVar.a(aVar.b());
        D.a aVarA0 = dA.a0();
        E eM = dA.m();
        if (eM != null) {
            return aVarA0.b(new h(eM, new f() { // from class: B9.d
                @Override // p064e6.f
                public final void a(long j10, long j11, boolean z10) {
                    expo.modules.image.okhttp.a.g(bVar, j10, j11, z10);
                }
            })).c();
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(b bVar, long j10, long j11, boolean z10) {
        A9.b bVarB = bVar.b();
        if (bVarB != null) {
            bVarB.a(j10, j11, z10);
        }
    }

    @Override // J3.n
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public n.a a(final b bVar, int i10, int i11, D3.h hVar) {
        p026bb.n.g(bVar, "model");
        p026bb.n.g(hVar, "options");
        return new com.bumptech.glide.integration.okhttp3.a(this.f34966a.E().a(new v() { // from class: B9.c
            @Override // Hc.v
            public final D a(v.a aVar) {
                return expo.modules.image.okhttp.a.f(bVar, aVar);
            }
        }).c()).a(bVar.a(), i10, i11, hVar);
    }

    @Override // J3.n
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean b(b bVar) {
        p026bb.n.g(bVar, "model");
        return true;
    }
}
