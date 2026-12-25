package com.th3rdwave.safeareacontext;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f33851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f33852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f33853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f33854d;

    public a(float f10, float f11, float f12, float f13) {
        this.f33851a = f10;
        this.f33852b = f11;
        this.f33853c = f12;
        this.f33854d = f13;
    }

    public final float a() {
        return this.f33853c;
    }

    public final float b() {
        return this.f33854d;
    }

    public final float c() {
        return this.f33852b;
    }

    public final float d() {
        return this.f33851a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f33851a, aVar.f33851a) == 0 && Float.compare(this.f33852b, aVar.f33852b) == 0 && Float.compare(this.f33853c, aVar.f33853c) == 0 && Float.compare(this.f33854d, aVar.f33854d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f33851a) * 31) + Float.hashCode(this.f33852b)) * 31) + Float.hashCode(this.f33853c)) * 31) + Float.hashCode(this.f33854d);
    }

    public String toString() {
        return "EdgeInsets(top=" + this.f33851a + ", right=" + this.f33852b + ", bottom=" + this.f33853c + ", left=" + this.f33854d + ")";
    }
}
