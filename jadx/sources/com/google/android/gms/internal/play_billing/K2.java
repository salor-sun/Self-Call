package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class K2 implements InterfaceC2285y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A2 f31531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f31533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f31534d;

    K2(A2 a10, String str, Object[] objArr) {
        this.f31531a = a10;
        this.f31532b = str;
        this.f31533c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f31534d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f31534d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    final String a() {
        return this.f31532b;
    }

    final Object[] b() {
        return this.f31533c;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2285y2
    public final A2 c() {
        return this.f31531a;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2285y2
    public final boolean d() {
        return (this.f31534d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2285y2
    public final int g() {
        int i10 = this.f31534d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
