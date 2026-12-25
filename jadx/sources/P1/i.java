package P1;

import G1.O;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12696d;

    public i(String str, long j10, long j11) {
        this.f12695c = str == null ? "" : str;
        this.f12693a = j10;
        this.f12694b = j11;
    }

    public i a(i iVar, String str) {
        String strC = c(str);
        i iVar2 = null;
        if (iVar != null && strC.equals(iVar.c(str))) {
            long j10 = this.f12694b;
            if (j10 != -1) {
                long j11 = this.f12693a;
                if (j11 + j10 == iVar.f12693a) {
                    long j12 = iVar.f12694b;
                    return new i(strC, j11, j12 != -1 ? j10 + j12 : -1L);
                }
            }
            long j13 = iVar.f12694b;
            if (j13 != -1) {
                long j14 = iVar.f12693a;
                if (j14 + j13 == this.f12693a) {
                    iVar2 = new i(strC, j14, j10 != -1 ? j13 + j10 : -1L);
                }
            }
        }
        return iVar2;
    }

    public Uri b(String str) {
        return O.g(str, this.f12695c);
    }

    public String c(String str) {
        return O.f(str, this.f12695c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f12693a == iVar.f12693a && this.f12694b == iVar.f12694b && this.f12695c.equals(iVar.f12695c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f12696d == 0) {
            this.f12696d = ((((527 + ((int) this.f12693a)) * 31) + ((int) this.f12694b)) * 31) + this.f12695c.hashCode();
        }
        return this.f12696d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f12695c + ", start=" + this.f12693a + ", length=" + this.f12694b + ")";
    }
}
