package H1;

import D1.H;

/* JADX INFO: loaded from: classes.dex */
public final class d implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6535a;

    public d(int i10) {
        this.f6535a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f6535a == ((d) obj).f6535a;
    }

    public int hashCode() {
        return this.f6535a;
    }

    public String toString() {
        return "Mp4AlternateGroup: " + this.f6535a;
    }
}
