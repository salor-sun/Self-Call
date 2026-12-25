package com.google.android.gms.internal.play_billing;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class O2 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f31550q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ S2 f31551r;

    O2(S2 s10, W1 w10, Object obj) {
        Objects.requireNonNull(s10);
        this.f31551r = s10;
        this.f31550q = obj;
    }

    private static final boolean f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public final W1 a() {
        return null;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ((O2) obj).getClass();
        throw null;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return f(null, entry.getKey()) && f(this.f31550q, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f31550q;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f31550q;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f31551r.q();
        Object obj2 = this.f31550q;
        this.f31550q = obj;
        return obj2;
    }

    public final String toString() {
        return "null=" + String.valueOf(this.f31550q);
    }
}
