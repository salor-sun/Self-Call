package p167lb;

import Ma.j;
import Ma.m;
import java.lang.reflect.Member;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p125ib.k;
import p251rb.Z;

/* JADX INFO: loaded from: classes2.dex */
public class H0 extends K0 implements k, Function2 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Lazy f38936E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Lazy f38937F;

    public static final class a extends K0.c implements k.b, Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final H0 f38938z;

        public a(H0 h10) {
            n.g(h10, "property");
            this.f38938z = h10;
        }

        @Override // ib.k.a
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public H0 o() {
            return this.f38938z;
        }

        @Override // kotlin.jvm.functions.Function2
        public Object w(Object obj, Object obj2) {
            return o().y0(obj, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(AbstractC2614d0 abstractC2614d0, Z z10) {
        super(abstractC2614d0, z10);
        n.g(abstractC2614d0, "container");
        n.g(z10, "descriptor");
        m mVar = m.PUBLICATION;
        this.f38936E = j.a(mVar, new F0(this));
        this.f38937F = j.a(mVar, new G0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a u0(H0 h10) {
        return new a(h10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Member x0(H0 h10) {
        return h10.n0();
    }

    @Override // kotlin.jvm.functions.Function2
    public Object w(Object obj, Object obj2) {
        return y0(obj, obj2);
    }

    public Object y0(Object obj, Object obj2) {
        return r0().t(obj, obj2);
    }

    @Override // p167lb.K0
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public a r0() {
        return (a) this.f38936E.getValue();
    }
}
