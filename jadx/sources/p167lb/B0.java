package p167lb;

import Ma.j;
import Ma.m;
import kotlin.Lazy;
import p026bb.n;
import p125ib.l;
import p251rb.Z;

/* JADX INFO: loaded from: classes2.dex */
public class B0 extends K0 implements l {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Lazy f38920E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Lazy f38921F;

    public static final class a extends K0.c implements l.a {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final B0 f38922z;

        public a(B0 b10) {
            n.g(b10, "property");
            this.f38922z = b10;
        }

        @Override // p012ab.a
        public Object invoke() {
            return o().get();
        }

        @Override // ib.k.a
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public B0 o() {
            return this.f38922z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(AbstractC2614d0 abstractC2614d0, Z z10) {
        super(abstractC2614d0, z10);
        n.g(abstractC2614d0, "container");
        n.g(z10, "descriptor");
        m mVar = m.PUBLICATION;
        this.f38920E = j.a(mVar, new C2657z0(this));
        this.f38921F = j.a(mVar, new A0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a u0(B0 b10) {
        return new a(b10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object x0(B0 b10) {
        return b10.p0(b10.n0(), null, null);
    }

    @Override // p125ib.l
    public Object get() {
        return r0().t(new Object[0]);
    }

    @Override // p012ab.a
    public Object invoke() {
        return get();
    }

    @Override // p167lb.K0
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public a r0() {
        return (a) this.f38920E.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(AbstractC2614d0 abstractC2614d0, String str, String str2, Object obj) {
        super(abstractC2614d0, str, str2, obj);
        n.g(abstractC2614d0, "container");
        n.g(str, "name");
        n.g(str2, "signature");
        m mVar = m.PUBLICATION;
        this.f38920E = j.a(mVar, new C2657z0(this));
        this.f38921F = j.a(mVar, new A0(this));
    }
}
