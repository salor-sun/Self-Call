package p167lb;

import Ma.D;
import Ma.j;
import Ma.m;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.n;
import p125ib.h;
import p125ib.k;
import p251rb.Z;

/* JADX INFO: renamed from: lb.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2636o0 extends H0 implements k, Function2, h {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Lazy f39098G;

    /* JADX INFO: renamed from: lb.o0$a */
    public static final class a extends K0.d implements h.a, o {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final C2636o0 f39099z;

        public a(C2636o0 c2636o0) {
            n.g(c2636o0, "property");
            this.f39099z = c2636o0;
        }

        @Override // ib.k.a
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public C2636o0 o() {
            return this.f39099z;
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) throws p139jb.a {
            r0(obj, obj2, obj3);
            return D.f10906a;
        }

        public void r0(Object obj, Object obj2, Object obj3) throws p139jb.a {
            o().D0(obj, obj2, obj3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2636o0(AbstractC2614d0 abstractC2614d0, Z z10) {
        super(abstractC2614d0, z10);
        n.g(abstractC2614d0, "container");
        n.g(z10, "descriptor");
        this.f39098G = j.a(m.PUBLICATION, new C2634n0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a A0(C2636o0 c2636o0) {
        return new a(c2636o0);
    }

    @Override // p125ib.h
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public a j() {
        return (a) this.f39098G.getValue();
    }

    public void D0(Object obj, Object obj2, Object obj3) throws p139jb.a {
        j().t(obj, obj2, obj3);
    }
}
