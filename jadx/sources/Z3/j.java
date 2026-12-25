package Z3;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f19529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f19530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class f19531c;

    public j() {
    }

    public void a(Class cls, Class cls2, Class cls3) {
        this.f19529a = cls;
        this.f19530b = cls2;
        this.f19531c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f19529a.equals(jVar.f19529a) && this.f19530b.equals(jVar.f19530b) && l.e(this.f19531c, jVar.f19531c);
    }

    public int hashCode() {
        int iHashCode = ((this.f19529a.hashCode() * 31) + this.f19530b.hashCode()) * 31;
        Class cls = this.f19531c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f19529a + ", second=" + this.f19530b + '}';
    }

    public j(Class cls, Class cls2, Class cls3) {
        a(cls, cls2, cls3);
    }
}
