package Ib;

import Na.AbstractC1199u;
import java.util.List;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p265sb.h f7728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0934f f7729b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7730a;

        static {
            int[] iArr = new int[EnumC0939k.values().length];
            try {
                iArr[EnumC0939k.NULLABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0939k.NOT_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7730a = iArr;
        }
    }

    static {
        Qb.c cVar = Ab.I.f529v;
        p026bb.n.f(cVar, "ENHANCED_NULLABILITY_ANNOTATION");
        f7728a = new C0934f(cVar);
        Qb.c cVar2 = Ab.I.f530w;
        p026bb.n.f(cVar2, "ENHANCED_MUTABILITY_ANNOTATION");
        f7729b = new C0934f(cVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p265sb.h e(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new p265sb.o(AbstractC1199u.U0(list)) : (p265sb.h) AbstractC1199u.I0(list);
        }
        throw new IllegalStateException("At least one Annotations object expected");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2934h f(InterfaceC2934h interfaceC2934h, C0936h c0936h, p0 p0Var) {
        p237qb.d dVar = p237qb.d.f42216a;
        if (!q0.a(p0Var) || !(interfaceC2934h instanceof InterfaceC2931e)) {
            return null;
        }
        if (c0936h.e() == EnumC0937i.READ_ONLY && p0Var == p0.FLEXIBLE_LOWER) {
            InterfaceC2931e interfaceC2931e = (InterfaceC2931e) interfaceC2934h;
            if (dVar.c(interfaceC2931e)) {
                return dVar.a(interfaceC2931e);
            }
        }
        if (c0936h.e() == EnumC0937i.MUTABLE && p0Var == p0.FLEXIBLE_UPPER) {
            InterfaceC2931e interfaceC2931e2 = (InterfaceC2931e) interfaceC2934h;
            if (dVar.d(interfaceC2931e2)) {
                return dVar.b(interfaceC2931e2);
            }
        }
        return null;
    }

    public static final p265sb.h g() {
        return f7728a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean h(C0936h c0936h, p0 p0Var) {
        if (!q0.a(p0Var)) {
            return null;
        }
        EnumC0939k enumC0939kF = c0936h.f();
        int i10 = enumC0939kF == null ? -1 : a.f7730a[enumC0939kF.ordinal()];
        if (i10 == 1) {
            return Boolean.TRUE;
        }
        if (i10 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static final boolean i(p126ic.S s10) {
        p026bb.n.g(s10, "<this>");
        return t0.c(p140jc.s.f38434a, s10);
    }
}
