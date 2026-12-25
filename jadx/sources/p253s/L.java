package p253s;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class L implements InterfaceC2960i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f42611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f42612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f42613c;

    public L(float f10, float f11, Object obj) {
        this.f42611a = f10;
        this.f42612b = f11;
        this.f42613c = obj;
    }

    public boolean equals(Object obj) {
        if (obj instanceof L) {
            L l10 = (L) obj;
            if (l10.f42611a == this.f42611a && l10.f42612b == this.f42612b && n.c(l10.f42613c, this.f42613c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p253s.InterfaceC2960i
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public v0 a(V v10) {
        return new v0(this.f42611a, this.f42612b, AbstractC2961j.b(v10, this.f42613c));
    }

    public int hashCode() {
        Object obj = this.f42613c;
        return ((((obj != null ? obj.hashCode() : 0) * 31) + Float.hashCode(this.f42611a)) * 31) + Float.hashCode(this.f42612b);
    }

    public /* synthetic */ L(float f10, float f11, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? null : obj);
    }
}
