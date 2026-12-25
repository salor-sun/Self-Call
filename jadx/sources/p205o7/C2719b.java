package p205o7;

import p191n7.a;
import p219p7.AbstractC2806m;

/* JADX INFO: renamed from: o7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2719b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f40590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f40591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.d f40592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f40593d;

    private C2719b(a aVar, a.d dVar, String str) {
        this.f40591b = aVar;
        this.f40592c = dVar;
        this.f40593d = str;
        this.f40590a = AbstractC2806m.b(aVar, dVar, str);
    }

    public static C2719b a(a aVar, a.d dVar, String str) {
        return new C2719b(aVar, dVar, str);
    }

    public final String b() {
        return this.f40591b.b();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2719b)) {
            return false;
        }
        C2719b c2719b = (C2719b) obj;
        return AbstractC2806m.a(this.f40591b, c2719b.f40591b) && AbstractC2806m.a(this.f40592c, c2719b.f40592c) && AbstractC2806m.a(this.f40593d, c2719b.f40593d);
    }

    public final int hashCode() {
        return this.f40590a;
    }
}
