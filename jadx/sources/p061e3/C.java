package p061e3;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f34410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f34412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f34413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f34414g;

    public C(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f34408a = str;
        this.f34409b = str2;
        this.f34410c = str3;
        this.f34411d = str4;
        this.f34412e = str5;
        this.f34413f = str6;
        this.f34414g = str7;
    }

    public final String a() {
        return this.f34411d;
    }

    public final String b() {
        return this.f34412e;
    }

    public final String c() {
        return this.f34410c;
    }

    public final String d() {
        return this.f34409b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C) && n.c(((C) obj).f34408a, this.f34408a);
    }

    public int hashCode() {
        return this.f34408a.hashCode();
    }

    public String toString() {
        return this.f34408a;
    }
}
