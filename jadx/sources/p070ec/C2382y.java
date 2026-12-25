package p070ec;

import Qb.b;
import p026bb.n;

/* JADX INFO: renamed from: ec.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2382y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f34787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f34788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f34789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f34790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f34791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f34792f;

    public C2382y(Object obj, Object obj2, Object obj3, Object obj4, String str, b bVar) {
        n.g(str, "filePath");
        n.g(bVar, "classId");
        this.f34787a = obj;
        this.f34788b = obj2;
        this.f34789c = obj3;
        this.f34790d = obj4;
        this.f34791e = str;
        this.f34792f = bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2382y)) {
            return false;
        }
        C2382y c2382y = (C2382y) obj;
        return n.c(this.f34787a, c2382y.f34787a) && n.c(this.f34788b, c2382y.f34788b) && n.c(this.f34789c, c2382y.f34789c) && n.c(this.f34790d, c2382y.f34790d) && n.c(this.f34791e, c2382y.f34791e) && n.c(this.f34792f, c2382y.f34792f);
    }

    public int hashCode() {
        Object obj = this.f34787a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f34788b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f34789c;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.f34790d;
        return ((((iHashCode3 + (obj4 != null ? obj4.hashCode() : 0)) * 31) + this.f34791e.hashCode()) * 31) + this.f34792f.hashCode();
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f34787a + ", compilerVersion=" + this.f34788b + ", languageVersion=" + this.f34789c + ", expectedVersion=" + this.f34790d + ", filePath=" + this.f34791e + ", classId=" + this.f34792f + ')';
    }
}
