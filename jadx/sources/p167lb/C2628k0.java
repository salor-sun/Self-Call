package p167lb;

import Ma.D;
import Ma.j;
import Ma.m;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p125ib.h;
import p125ib.l;
import p251rb.Z;

/* JADX INFO: renamed from: lb.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2628k0 extends B0 implements l, h {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Lazy f39079G;

    /* JADX INFO: renamed from: lb.k0$a */
    public static final class a extends K0.d implements h.a, Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final C2628k0 f39080z;

        public a(C2628k0 c2628k0) {
            n.g(c2628k0, "property");
            this.f39080z = c2628k0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) throws p139jb.a {
            r0(obj);
            return D.f10906a;
        }

        @Override // ib.k.a
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public C2628k0 o() {
            return this.f39080z;
        }

        public void r0(Object obj) throws p139jb.a {
            o().C0(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2628k0(AbstractC2614d0 abstractC2614d0, Z z10) {
        super(abstractC2614d0, z10);
        n.g(abstractC2614d0, "container");
        n.g(z10, "descriptor");
        this.f39079G = j.a(m.PUBLICATION, new C2626j0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a z0(C2628k0 c2628k0) {
        return new a(c2628k0);
    }

    @Override // p125ib.h
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public a j() {
        return (a) this.f39079G.getValue();
    }

    public void C0(Object obj) throws p139jb.a {
        j().t(obj);
    }
}
