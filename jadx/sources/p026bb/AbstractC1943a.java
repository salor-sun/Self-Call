package p026bb;

import java.io.Serializable;

/* JADX INFO: renamed from: bb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1943a implements InterfaceC1952j, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Object f27331q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Class f27332r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f27333s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f27334t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f27335u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f27336v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f27337w;

    public AbstractC1943a(int i10, Object obj, Class cls, String str, String str2, int i11) {
        this.f27331q = obj;
        this.f27332r = cls;
        this.f27333s = str;
        this.f27334t = str2;
        this.f27335u = (i11 & 1) == 1;
        this.f27336v = i10;
        this.f27337w = i11 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC1943a)) {
            return false;
        }
        AbstractC1943a abstractC1943a = (AbstractC1943a) obj;
        return this.f27335u == abstractC1943a.f27335u && this.f27336v == abstractC1943a.f27336v && this.f27337w == abstractC1943a.f27337w && n.c(this.f27331q, abstractC1943a.f27331q) && n.c(this.f27332r, abstractC1943a.f27332r) && this.f27333s.equals(abstractC1943a.f27333s) && this.f27334t.equals(abstractC1943a.f27334t);
    }

    public int hashCode() {
        Object obj = this.f27331q;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f27332r;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f27333s.hashCode()) * 31) + this.f27334t.hashCode()) * 31) + (this.f27335u ? 1231 : 1237)) * 31) + this.f27336v) * 31) + this.f27337w;
    }

    @Override // p026bb.InterfaceC1952j
    public int p() {
        return this.f27336v;
    }

    public String toString() {
        return E.k(this);
    }
}
