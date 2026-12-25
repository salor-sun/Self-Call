package com.google.android.gms.internal.play_billing;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class M2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Z2 f31541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f31542b = 0;

    static {
        int i10 = AbstractC2259t1.f31796a;
        f31541a = new C2165b3();
    }

    public static void A(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.p(i10, list, z10);
    }

    public static void B(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.g(i10, list, z10);
    }

    public static void C(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.F(i10, list, z10);
    }

    public static void D(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.u(i10, list, z10);
    }

    public static void E(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.E(i10, list, z10);
    }

    public static void a(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.K(i10, list, z10);
    }

    public static void b(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.w(i10, list, z10);
    }

    public static void c(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.o(i10, list, z10);
    }

    public static void d(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.s(i10, list, z10);
    }

    static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int f(int i10, A2 a10, L2 l10) {
        int iW = N1.w(i10 << 3);
        return iW + iW + ((AbstractC2249r1) a10).b(l10);
    }

    static int g(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2176d2)) {
            int iX = 0;
            while (i10 < size) {
                iX += N1.x(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iX;
        }
        C2176d2 c2176d2 = (C2176d2) list;
        int iX2 = 0;
        while (i10 < size) {
            iX2 += N1.x(c2176d2.f(i10));
            i10++;
        }
        return iX2;
    }

    static int h(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (N1.w(i10 << 3) + 4);
    }

    static int i(List list) {
        return list.size() * 4;
    }

    static int j(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (N1.w(i10 << 3) + 8);
    }

    static int k(List list) {
        return list.size() * 8;
    }

    static int l(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2176d2)) {
            int iX = 0;
            while (i10 < size) {
                iX += N1.x(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iX;
        }
        C2176d2 c2176d2 = (C2176d2) list;
        int iX2 = 0;
        while (i10 < size) {
            iX2 += N1.x(c2176d2.f(i10));
            i10++;
        }
        return iX2;
    }

    static int m(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iX += N1.x(((Long) list.get(i10)).longValue());
        }
        return iX;
    }

    static int n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2176d2)) {
            int iW = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iW += N1.w((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iW;
        }
        C2176d2 c2176d2 = (C2176d2) list;
        int iW2 = 0;
        while (i10 < size) {
            int iF = c2176d2.f(i10);
            iW2 += N1.w((iF >> 31) ^ (iF + iF));
            i10++;
        }
        return iW2;
    }

    static int o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX = 0;
        for (int i10 = 0; i10 < size; i10++) {
            long jLongValue = ((Long) list.get(i10)).longValue();
            iX += N1.x((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iX;
    }

    static int p(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2176d2)) {
            int iW = 0;
            while (i10 < size) {
                iW += N1.w(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iW;
        }
        C2176d2 c2176d2 = (C2176d2) list;
        int iW2 = 0;
        while (i10 < size) {
            iW2 += N1.w(c2176d2.f(i10));
            i10++;
        }
        return iW2;
    }

    static int q(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iX += N1.x(((Long) list.get(i10)).longValue());
        }
        return iX;
    }

    public static Z2 r() {
        return f31541a;
    }

    static Object s(Object obj, int i10, int i11, Object obj2, Z2 z10) {
        if (obj2 == null) {
            obj2 = C2165b3.a(obj);
        }
        ((C2159a3) obj2).j(i10 << 3, Long.valueOf(i11));
        return obj2;
    }

    static void t(T1 t10, Object obj, Object obj2) {
        android.support.v4.media.session.b.a(obj2);
        throw null;
    }

    static void u(Z2 z10, Object obj, Object obj2) {
        AbstractC2170c2 abstractC2170c2 = (AbstractC2170c2) obj;
        C2159a3 c2159a3E = abstractC2170c2.zzc;
        C2159a3 c2159a3 = ((AbstractC2170c2) obj2).zzc;
        if (!C2159a3.c().equals(c2159a3)) {
            if (C2159a3.c().equals(c2159a3E)) {
                c2159a3E = C2159a3.e(c2159a3E, c2159a3);
            } else {
                c2159a3E.d(c2159a3);
            }
        }
        abstractC2170c2.zzc = c2159a3E;
    }

    public static void v(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.f(i10, list, z10);
    }

    public static void w(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.H(i10, list, z10);
    }

    public static void x(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.B(i10, list, z10);
    }

    public static void y(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.z(i10, list, z10);
    }

    public static void z(int i10, List list, InterfaceC2251r3 interfaceC2251r3, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2251r3.l(i10, list, z10);
    }
}
