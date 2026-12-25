package p260s6;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f42901d;

    public h(int i10, int i11, int i12, int i13) {
        this.f42898a = i10;
        this.f42899b = i11;
        this.f42900c = i12;
        this.f42901d = i13;
    }

    public final int a() {
        return this.f42901d;
    }

    public final int b() {
        return this.f42898a;
    }

    public final int c() {
        return this.f42900c;
    }

    public final int d() {
        return this.f42899b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f42898a == hVar.f42898a && this.f42899b == hVar.f42899b && this.f42900c == hVar.f42900c && this.f42901d == hVar.f42901d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f42898a) * 31) + Integer.hashCode(this.f42899b)) * 31) + Integer.hashCode(this.f42900c)) * 31) + Integer.hashCode(this.f42901d);
    }

    public String toString() {
        return "ColorEdges(left=" + this.f42898a + ", top=" + this.f42899b + ", right=" + this.f42900c + ", bottom=" + this.f42901d + ")";
    }

    public /* synthetic */ h(int i10, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? -16777216 : i10, (i14 & 2) != 0 ? -16777216 : i11, (i14 & 4) != 0 ? -16777216 : i12, (i14 & 8) != 0 ? -16777216 : i13);
    }
}
