package F3;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class n implements D3.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f5338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f5339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final D3.f f5340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f5341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final D3.h f5342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5343j;

    n(Object obj, D3.f fVar, int i10, int i11, Map map, Class cls, Class cls2, D3.h hVar) {
        this.f5335b = Z3.k.d(obj);
        this.f5340g = (D3.f) Z3.k.e(fVar, "Signature must not be null");
        this.f5336c = i10;
        this.f5337d = i11;
        this.f5341h = (Map) Z3.k.d(map);
        this.f5338e = (Class) Z3.k.e(cls, "Resource class must not be null");
        this.f5339f = (Class) Z3.k.e(cls2, "Transcode class must not be null");
        this.f5342i = (D3.h) Z3.k.d(hVar);
    }

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // D3.f
    public boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f5335b.equals(nVar.f5335b) && this.f5340g.equals(nVar.f5340g) && this.f5337d == nVar.f5337d && this.f5336c == nVar.f5336c && this.f5341h.equals(nVar.f5341h) && this.f5338e.equals(nVar.f5338e) && this.f5339f.equals(nVar.f5339f) && this.f5342i.equals(nVar.f5342i)) {
                return true;
            }
        }
        return false;
    }

    @Override // D3.f
    public int hashCode() {
        if (this.f5343j == 0) {
            int iHashCode = this.f5335b.hashCode();
            this.f5343j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f5340g.hashCode()) * 31) + this.f5336c) * 31) + this.f5337d;
            this.f5343j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f5341h.hashCode();
            this.f5343j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f5338e.hashCode();
            this.f5343j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f5339f.hashCode();
            this.f5343j = iHashCode5;
            this.f5343j = (iHashCode5 * 31) + this.f5342i.hashCode();
        }
        return this.f5343j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f5335b + ", width=" + this.f5336c + ", height=" + this.f5337d + ", resourceClass=" + this.f5338e + ", transcodeClass=" + this.f5339f + ", signature=" + this.f5340g + ", hashCode=" + this.f5343j + ", transformations=" + this.f5341h + ", options=" + this.f5342i + '}';
    }
}
