package p079f7;

import java.util.Map;
import p121i7.a;

/* JADX INFO: loaded from: classes2.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f35510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f35511b;

    b(a aVar, Map map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f35510a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f35511b = map;
    }

    @Override // p079f7.f
    a e() {
        return this.f35510a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f35510a.equals(fVar.e()) && this.f35511b.equals(fVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // p079f7.f
    Map h() {
        return this.f35511b;
    }

    public int hashCode() {
        return ((this.f35510a.hashCode() ^ 1000003) * 1000003) ^ this.f35511b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f35510a + ", values=" + this.f35511b + "}";
    }
}
