package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2277x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f31824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2272w f31825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C2272w f31826c;

    /* synthetic */ C2277x(String str, AbstractC2282y abstractC2282y) {
        C2272w c2272w = new C2272w();
        this.f31825b = c2272w;
        this.f31826c = c2272w;
        str.getClass();
        this.f31824a = str;
    }

    public final C2277x a(Object obj) {
        C2272w c2272w = new C2272w();
        this.f31826c.f31820b = c2272w;
        this.f31826c = c2272w;
        c2272w.f31819a = obj;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f31824a);
        sb2.append('{');
        C2272w c2272w = this.f31825b.f31820b;
        String str = "";
        while (c2272w != null) {
            Object obj = c2272w.f31819a;
            sb2.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            c2272w = c2272w.f31820b;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
