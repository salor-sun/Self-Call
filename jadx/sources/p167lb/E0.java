package p167lb;

import Ma.j;
import java.lang.reflect.Member;
import kotlin.Lazy;
import p026bb.n;
import p125ib.m;
import p251rb.Z;

/* JADX INFO: loaded from: classes2.dex */
public class E0 extends K0 implements m {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Lazy f38928E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Lazy f38929F;

    public static final class a extends K0.c implements m.a {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final E0 f38930z;

        public a(E0 e10) {
            n.g(e10, "property");
            this.f38930z = e10;
        }

        @Override // kotlin.jvm.functions.Function1
        public Object c(Object obj) {
            return k0().get(obj);
        }

        @Override // ib.k.a
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public E0 o() {
            return this.f38930z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(AbstractC2614d0 abstractC2614d0, String str, String str2, Object obj) {
        super(abstractC2614d0, str, str2, obj);
        n.g(abstractC2614d0, "container");
        n.g(str, "name");
        n.g(str2, "signature");
        Ma.m mVar = Ma.m.PUBLICATION;
        this.f38928E = j.a(mVar, new C0(this));
        this.f38929F = j.a(mVar, new D0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a u0(E0 e10) {
        return new a(e10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Member x0(E0 e10) {
        return e10.n0();
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return get(obj);
    }

    @Override // p125ib.m
    public Object get(Object obj) {
        return h().t(obj);
    }

    @Override // p167lb.K0
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a r0() {
        return (a) this.f38928E.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(AbstractC2614d0 abstractC2614d0, Z z10) {
        super(abstractC2614d0, z10);
        n.g(abstractC2614d0, "container");
        n.g(z10, "descriptor");
        Ma.m mVar = Ma.m.PUBLICATION;
        this.f38928E = j.a(mVar, new C0(this));
        this.f38929F = j.a(mVar, new D0(this));
    }
}
