package p337y;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f45408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f45409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private v f45410c;

    public I(float f10, boolean z10, v vVar, x xVar) {
        this.f45408a = f10;
        this.f45409b = z10;
        this.f45410c = vVar;
    }

    public final v a() {
        return this.f45410c;
    }

    public final boolean b() {
        return this.f45409b;
    }

    public final x c() {
        return null;
    }

    public final float d() {
        return this.f45408a;
    }

    public final void e(v vVar) {
        this.f45410c = vVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return Float.compare(this.f45408a, i10.f45408a) == 0 && this.f45409b == i10.f45409b && n.c(this.f45410c, i10.f45410c) && n.c(null, null);
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.f45408a) * 31) + Boolean.hashCode(this.f45409b)) * 31;
        v vVar = this.f45410c;
        return (iHashCode + (vVar == null ? 0 : vVar.hashCode())) * 31;
    }

    public String toString() {
        return "RowColumnParentData(weight=" + this.f45408a + ", fill=" + this.f45409b + ", crossAxisAlignment=" + this.f45410c + ", flowLayoutData=" + ((Object) null) + ')';
    }

    public /* synthetic */ I(float f10, boolean z10, v vVar, x xVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? null : vVar, (i10 & 8) != 0 ? null : xVar);
    }
}
