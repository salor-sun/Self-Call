package p046d2;

import D1.J;
import I1.k;
import I1.t;
import I1.w;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34147a;

    public j() {
        this(-1);
    }

    @Override // p046d2.k
    public long a(k.c cVar) {
        IOException iOException = cVar.f34156c;
        if ((iOException instanceof J) || (iOException instanceof FileNotFoundException) || (iOException instanceof t) || (iOException instanceof m.h) || k.a(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.f34157d - 1) * 1000, 5000);
    }

    @Override // p046d2.k
    public int b(int i10) {
        int i11 = this.f34147a;
        if (i11 == -1) {
            return i10 == 7 ? 6 : 3;
        }
        return i11;
    }

    @Override // p046d2.k
    public k.b d(k.a aVar, k.c cVar) {
        if (!e(cVar.f34156c)) {
            return null;
        }
        if (aVar.a(1)) {
            return new k.b(1, 300000L);
        }
        if (aVar.a(2)) {
            return new k.b(2, 60000L);
        }
        return null;
    }

    protected boolean e(IOException iOException) {
        if (!(iOException instanceof w)) {
            return false;
        }
        int i10 = ((w) iOException).f7476t;
        return i10 == 403 || i10 == 404 || i10 == 410 || i10 == 416 || i10 == 500 || i10 == 503;
    }

    public j(int i10) {
        this.f34147a = i10;
    }
}
