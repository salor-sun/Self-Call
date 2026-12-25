package p296v0;

import Ma.InterfaceC1153e;
import p026bb.n;

/* JADX INFO: renamed from: v0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3034a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1153e f44386b;

    public C3034a(String str, InterfaceC1153e interfaceC1153e) {
        this.f44385a = str;
        this.f44386b = interfaceC1153e;
    }

    public final InterfaceC1153e a() {
        return this.f44386b;
    }

    public final String b() {
        return this.f44385a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3034a)) {
            return false;
        }
        C3034a c3034a = (C3034a) obj;
        return n.c(this.f44385a, c3034a.f44385a) && n.c(this.f44386b, c3034a.f44386b);
    }

    public int hashCode() {
        String str = this.f44385a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        InterfaceC1153e interfaceC1153e = this.f44386b;
        return iHashCode + (interfaceC1153e != null ? interfaceC1153e.hashCode() : 0);
    }

    public String toString() {
        return "AccessibilityAction(label=" + this.f44385a + ", action=" + this.f44386b + ')';
    }
}
