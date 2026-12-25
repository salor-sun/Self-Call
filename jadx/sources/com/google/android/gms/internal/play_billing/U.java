package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f31580a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f31581b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    T f31582c;

    public final U a(Object obj, Object obj2) {
        int i10 = this.f31581b + 1;
        Object[] objArr = this.f31580a;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            this.f31580a = Arrays.copyOf(objArr, M.a(length, i11));
        }
        J.a(obj, obj2);
        Object[] objArr2 = this.f31580a;
        int i12 = this.f31581b;
        int i13 = i12 + i12;
        objArr2[i13] = obj;
        objArr2[i13 + 1] = obj2;
        this.f31581b = i12 + 1;
        return this;
    }

    public final V b() {
        T t10 = this.f31582c;
        if (t10 != null) {
            throw t10.a();
        }
        C2192g0 c2192g0H = C2192g0.h(this.f31581b, this.f31580a, this);
        T t11 = this.f31582c;
        if (t11 == null) {
            return c2192g0H;
        }
        throw t11.a();
    }
}
