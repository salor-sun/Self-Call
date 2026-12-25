package com.th3rdwave.safeareacontext;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f33858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f33859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f33860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f33861d;

    public c(float f10, float f11, float f12, float f13) {
        this.f33858a = f10;
        this.f33859b = f11;
        this.f33860c = f12;
        this.f33861d = f13;
    }

    public final float a() {
        return this.f33861d;
    }

    public final float b() {
        return this.f33860c;
    }

    public final float c() {
        return this.f33858a;
    }

    public final float d() {
        return this.f33859b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f33858a, cVar.f33858a) == 0 && Float.compare(this.f33859b, cVar.f33859b) == 0 && Float.compare(this.f33860c, cVar.f33860c) == 0 && Float.compare(this.f33861d, cVar.f33861d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f33858a) * 31) + Float.hashCode(this.f33859b)) * 31) + Float.hashCode(this.f33860c)) * 31) + Float.hashCode(this.f33861d);
    }

    public String toString() {
        return "Rect(x=" + this.f33858a + ", y=" + this.f33859b + ", width=" + this.f33860c + ", height=" + this.f33861d + ")";
    }
}
