package p167lb;

import Ma.D;
import Ma.j;
import Ma.m;
import kotlin.Lazy;
import p026bb.n;
import p125ib.i;
import p251rb.Z;

/* JADX INFO: renamed from: lb.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2632m0 extends E0 implements i {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Lazy f39086G;

    /* JADX INFO: renamed from: lb.m0$a */
    public static final class a extends K0.d implements i.a {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final C2632m0 f39087z;

        public a(C2632m0 c2632m0) {
            n.g(c2632m0, "property");
            this.f39087z = c2632m0;
        }

        @Override // ib.k.a
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public C2632m0 o() {
            return this.f39087z;
        }

        public void r0(Object obj, Object obj2) throws p139jb.a {
            o().C0(obj, obj2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws p139jb.a {
            r0(obj, obj2);
            return D.f10906a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2632m0(AbstractC2614d0 abstractC2614d0, String str, String str2, Object obj) {
        super(abstractC2614d0, str, str2, obj);
        n.g(abstractC2614d0, "container");
        n.g(str, "name");
        n.g(str2, "signature");
        this.f39086G = j.a(m.PUBLICATION, new C2630l0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a z0(C2632m0 c2632m0) {
        return new a(c2632m0);
    }

    @Override // p125ib.i, p125ib.h
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public a j() {
        return (a) this.f39086G.getValue();
    }

    public void C0(Object obj, Object obj2) throws p139jb.a {
        j().t(obj, obj2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2632m0(AbstractC2614d0 abstractC2614d0, Z z10) {
        super(abstractC2614d0, z10);
        n.g(abstractC2614d0, "container");
        n.g(z10, "descriptor");
        this.f39086G = j.a(m.PUBLICATION, new C2630l0(this));
    }
}
