package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2265u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2260t2 f31806a;

    private C2265u2(EnumC2242p3 enumC2242p3, Object obj, EnumC2242p3 enumC2242p4, Object obj2) {
        this.f31806a = new C2260t2(enumC2242p3, "", enumC2242p4, obj2);
    }

    static int b(C2260t2 c2260t2, Object obj, Object obj2) {
        return X1.a(c2260t2.f31797a, 1, obj) + X1.a(c2260t2.f31799c, 2, obj2);
    }

    public static C2265u2 d(EnumC2242p3 enumC2242p3, Object obj, EnumC2242p3 enumC2242p4, Object obj2) {
        return new C2265u2(enumC2242p3, "", enumC2242p4, obj2);
    }

    static void e(N1 n10, C2260t2 c2260t2, Object obj, Object obj2) {
        X1.e(n10, c2260t2.f31797a, 1, obj);
        X1.e(n10, c2260t2.f31799c, 2, obj2);
    }

    public final int a(int i10, Object obj, Object obj2) {
        C2260t2 c2260t2 = this.f31806a;
        int iW = N1.w(i10 << 3);
        int iB = b(c2260t2, obj, obj2);
        return iW + N1.w(iB) + iB;
    }

    final C2260t2 c() {
        return this.f31806a;
    }
}
