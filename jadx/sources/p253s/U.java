package p253s;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class U implements InterfaceC2960i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2973w f42646c;

    public U(int i10, int i11, InterfaceC2973w interfaceC2973w) {
        this.f42644a = i10;
        this.f42645b = i11;
        this.f42646c = interfaceC2973w;
    }

    public boolean equals(Object obj) {
        if (obj instanceof U) {
            U u10 = (U) obj;
            if (u10.f42644a == this.f42644a && u10.f42645b == this.f42645b && n.c(u10.f42646c, this.f42646c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p253s.InterfaceC2960i
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public w0 a(V v10) {
        return new w0(this.f42644a, this.f42645b, this.f42646c);
    }

    public int hashCode() {
        return (((this.f42644a * 31) + this.f42646c.hashCode()) * 31) + this.f42645b;
    }

    public /* synthetic */ U(int i10, int i11, InterfaceC2973w interfaceC2973w, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 300 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? AbstractC2975y.c() : interfaceC2973w);
    }
}
