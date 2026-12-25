package com.swmansion.rnscreens.utils;

/* JADX INFO: loaded from: classes2.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f33813b;

    public b(int i10, boolean z10) {
        this.f33812a = i10;
        this.f33813b = z10;
    }

    public final int a() {
        return this.f33812a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f33812a == bVar.f33812a && this.f33813b == bVar.f33813b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f33812a) * 31) + Boolean.hashCode(this.f33813b);
    }

    public String toString() {
        return "CacheKey(fontSize=" + this.f33812a + ", isTitleEmpty=" + this.f33813b + ")";
    }
}
