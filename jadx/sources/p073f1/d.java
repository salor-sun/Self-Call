package p073f1;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35163b;

    public d(Object obj, Object obj2) {
        this.f35162a = obj;
        this.f35163b = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f35162a, this.f35162a) && c.a(dVar.f35163b, this.f35163b);
    }

    public int hashCode() {
        Object obj = this.f35162a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f35163b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f35162a + " " + this.f35163b + "}";
    }
}
