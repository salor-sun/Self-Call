package com.google.android.gms.internal.play_billing;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class O1 implements InterfaceC2251r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N1 f31549a;

    private O1(N1 n10) {
        this.f31549a = n10;
        n10.f31547a = this;
    }

    public static O1 L(N1 n10) {
        Object obj = n10.f31547a;
        return obj != null ? (O1) obj : new O1(n10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void A(int i10, int i11) {
        this.f31549a.l(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void B(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2176d2)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f31549a.l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            N1 n10 = this.f31549a;
            n10.q(i10, 2);
            int iX = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iX += N1.x(((Integer) list.get(i12)).intValue());
            }
            n10.s(iX);
            while (i11 < list.size()) {
                n10.m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2176d2 c2176d2 = (C2176d2) list;
        if (!z10) {
            while (i11 < c2176d2.size()) {
                this.f31549a.l(i10, c2176d2.f(i11));
                i11++;
            }
            return;
        }
        N1 n11 = this.f31549a;
        n11.q(i10, 2);
        int iX2 = 0;
        for (int i13 = 0; i13 < c2176d2.size(); i13++) {
            iX2 += N1.x(c2176d2.f(i13));
        }
        n11.s(iX2);
        while (i11 < c2176d2.size()) {
            n11.m(c2176d2.f(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void C(int i10, long j10) {
        this.f31549a.t(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void D(int i10, float f10) {
        this.f31549a.h(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void E(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f31549a.j(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        N1 n10 = this.f31549a;
        n10.q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            i12 += 8;
        }
        n10.s(i12);
        while (i11 < list.size()) {
            n10.k(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void F(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f31549a.t(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        N1 n10 = this.f31549a;
        n10.q(i10, 2);
        int iX = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iX += N1.x(((Long) list.get(i12)).longValue());
        }
        n10.s(iX);
        while (i11 < list.size()) {
            n10.u(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void G(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f31549a.o(i10, (String) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void H(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f31549a.j(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        N1 n10 = this.f31549a;
        n10.q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Double) list.get(i13)).getClass();
            i12 += 8;
        }
        n10.s(i12);
        while (i11 < list.size()) {
            n10.k(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void I(int i10, int i11) {
        this.f31549a.r(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void J(int i10, long j10) {
        this.f31549a.j(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void K(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2176d2)) {
            if (!z10) {
                while (i11 < list.size()) {
                    N1 n10 = this.f31549a;
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    n10.r(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            N1 n11 = this.f31549a;
            n11.q(i10, 2);
            int iW = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iW += N1.w((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            n11.s(iW);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                n11.s((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        C2176d2 c2176d2 = (C2176d2) list;
        if (!z10) {
            while (i11 < c2176d2.size()) {
                N1 n12 = this.f31549a;
                int iF = c2176d2.f(i11);
                n12.r(i10, (iF >> 31) ^ (iF + iF));
                i11++;
            }
            return;
        }
        N1 n13 = this.f31549a;
        n13.q(i10, 2);
        int iW2 = 0;
        for (int i13 = 0; i13 < c2176d2.size(); i13++) {
            int iF2 = c2176d2.f(i13);
            iW2 += N1.w((iF2 >> 31) ^ (iF2 + iF2));
        }
        n13.s(iW2);
        while (i11 < c2176d2.size()) {
            int iF3 = c2176d2.f(i11);
            n13.s((iF3 >> 31) ^ (iF3 + iF3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void a(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f31549a.f(i10, (F1) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void b(int i10, boolean z10) {
        this.f31549a.d(i10, z10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void c(int i10) {
        this.f31549a.q(i10, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void d(int i10, long j10) {
        this.f31549a.j(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void e(int i10, long j10) {
        this.f31549a.t(i10, j10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void f(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f31549a.d(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        N1 n10 = this.f31549a;
        n10.q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Boolean) list.get(i13)).getClass();
            i12++;
        }
        n10.s(i12);
        while (i11 < list.size()) {
            n10.c(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void g(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2176d2)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f31549a.l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            N1 n10 = this.f31549a;
            n10.q(i10, 2);
            int iX = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iX += N1.x(((Integer) list.get(i12)).intValue());
            }
            n10.s(iX);
            while (i11 < list.size()) {
                n10.m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2176d2 c2176d2 = (C2176d2) list;
        if (!z10) {
            while (i11 < c2176d2.size()) {
                this.f31549a.l(i10, c2176d2.f(i11));
                i11++;
            }
            return;
        }
        N1 n11 = this.f31549a;
        n11.q(i10, 2);
        int iX2 = 0;
        for (int i13 = 0; i13 < c2176d2.size(); i13++) {
            iX2 += N1.x(c2176d2.f(i13));
        }
        n11.s(iX2);
        while (i11 < c2176d2.size()) {
            n11.m(c2176d2.f(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void h(int i10, String str) {
        this.f31549a.o(i10, str);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void i(int i10, int i11) {
        this.f31549a.l(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void j(int i10, double d10) {
        this.f31549a.j(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void k(int i10, F1 f10) {
        this.f31549a.f(i10, f10);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void l(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f31549a.j(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        N1 n10 = this.f31549a;
        n10.q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            i12 += 8;
        }
        n10.s(i12);
        while (i11 < list.size()) {
            n10.k(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void m(int i10) {
        this.f31549a.q(i10, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void n(int i10, long j10) {
        this.f31549a.t(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void o(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2176d2)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f31549a.r(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            N1 n10 = this.f31549a;
            n10.q(i10, 2);
            int iW = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iW += N1.w(((Integer) list.get(i12)).intValue());
            }
            n10.s(iW);
            while (i11 < list.size()) {
                n10.s(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2176d2 c2176d2 = (C2176d2) list;
        if (!z10) {
            while (i11 < c2176d2.size()) {
                this.f31549a.r(i10, c2176d2.f(i11));
                i11++;
            }
            return;
        }
        N1 n11 = this.f31549a;
        n11.q(i10, 2);
        int iW2 = 0;
        for (int i13 = 0; i13 < c2176d2.size(); i13++) {
            iW2 += N1.w(c2176d2.f(i13));
        }
        n11.s(iW2);
        while (i11 < c2176d2.size()) {
            n11.s(c2176d2.f(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void p(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f31549a.h(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        N1 n10 = this.f31549a;
        n10.q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Float) list.get(i13)).getClass();
            i12 += 4;
        }
        n10.s(i12);
        while (i11 < list.size()) {
            n10.i(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void q(int i10, C2260t2 c2260t2, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            N1 n10 = this.f31549a;
            n10.q(i10, 2);
            n10.s(C2265u2.b(c2260t2, entry.getKey(), entry.getValue()));
            C2265u2.e(n10, c2260t2, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void r(int i10, Object obj, L2 l10) {
        N1 n10 = this.f31549a;
        AbstractC2249r1 abstractC2249r1 = (AbstractC2249r1) obj;
        n10.q(i10, 2);
        n10.s(abstractC2249r1.b(l10));
        l10.c(abstractC2249r1, this);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void s(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f31549a.t(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        N1 n10 = this.f31549a;
        n10.q(i10, 2);
        int iX = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iX += N1.x(((Long) list.get(i12)).longValue());
        }
        n10.s(iX);
        while (i11 < list.size()) {
            n10.u(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void t(int i10, int i11) {
        this.f31549a.r(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void u(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2176d2)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f31549a.h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            N1 n10 = this.f31549a;
            n10.q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            n10.s(i12);
            while (i11 < list.size()) {
                n10.i(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2176d2 c2176d2 = (C2176d2) list;
        if (!z10) {
            while (i11 < c2176d2.size()) {
                this.f31549a.h(i10, c2176d2.f(i11));
                i11++;
            }
            return;
        }
        N1 n11 = this.f31549a;
        n11.q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2176d2.size(); i15++) {
            c2176d2.f(i15);
            i14 += 4;
        }
        n11.s(i14);
        while (i11 < c2176d2.size()) {
            n11.i(c2176d2.f(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void v(int i10, Object obj, L2 l10) {
        N1 n10 = this.f31549a;
        n10.q(i10, 3);
        l10.c((AbstractC2249r1) obj, this);
        n10.q(i10, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void w(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                N1 n10 = this.f31549a;
                long jLongValue = ((Long) list.get(i11)).longValue();
                n10.t(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i11++;
            }
            return;
        }
        N1 n11 = this.f31549a;
        n11.q(i10, 2);
        int iX = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long jLongValue2 = ((Long) list.get(i12)).longValue();
            iX += N1.x((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        n11.s(iX);
        while (i11 < list.size()) {
            long jLongValue3 = ((Long) list.get(i11)).longValue();
            n11.u((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void x(int i10, int i11) {
        this.f31549a.h(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void y(int i10, int i11) {
        this.f31549a.h(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2251r3
    public final void z(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof C2176d2)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f31549a.h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            N1 n10 = this.f31549a;
            n10.q(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            n10.s(i12);
            while (i11 < list.size()) {
                n10.i(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2176d2 c2176d2 = (C2176d2) list;
        if (!z10) {
            while (i11 < c2176d2.size()) {
                this.f31549a.h(i10, c2176d2.f(i11));
                i11++;
            }
            return;
        }
        N1 n11 = this.f31549a;
        n11.q(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2176d2.size(); i15++) {
            c2176d2.f(i15);
            i14 += 4;
        }
        n11.s(i14);
        while (i11 < c2176d2.size()) {
            n11.i(c2176d2.f(i11));
            i11++;
        }
    }
}
