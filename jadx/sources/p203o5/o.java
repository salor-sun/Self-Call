package p203o5;

/* JADX INFO: loaded from: classes.dex */
public class o implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f40417d = d(Integer.MAX_VALUE, true, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f40418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f40419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f40420c;

    private o(int i10, boolean z10, boolean z11) {
        this.f40418a = i10;
        this.f40419b = z10;
        this.f40420c = z11;
    }

    public static p d(int i10, boolean z10, boolean z11) {
        return new o(i10, z10, z11);
    }

    @Override // p203o5.p
    public boolean a() {
        return this.f40420c;
    }

    @Override // p203o5.p
    public boolean b() {
        return this.f40419b;
    }

    @Override // p203o5.p
    public int c() {
        return this.f40418a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f40418a == oVar.f40418a && this.f40419b == oVar.f40419b && this.f40420c == oVar.f40420c;
    }

    public int hashCode() {
        return (this.f40418a ^ (this.f40419b ? 4194304 : 0)) ^ (this.f40420c ? 8388608 : 0);
    }
}
