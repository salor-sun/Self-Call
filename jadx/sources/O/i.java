package O;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p308vc.AbstractC3083a;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11792a;

    public i(int i10) {
        this.f11792a = i10;
    }

    public final int a() {
        return this.f11792a;
    }

    public final void b(int i10) {
        this.f11792a = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("IntRef(element = ");
        sb2.append(this.f11792a);
        sb2.append(")@");
        String string = Integer.toString(hashCode(), AbstractC3083a.a(16));
        p026bb.n.f(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    public /* synthetic */ i(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
