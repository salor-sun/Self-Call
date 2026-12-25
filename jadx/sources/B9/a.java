package B9;

import J3.h;
import J3.i;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f2110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2111j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, i iVar, String str2) {
        super(str, iVar);
        n.g(str2, "cacheKey");
        this.f2110i = str2;
    }

    private final String j() {
        String strC = super.c();
        n.f(strC, "getCacheKey(...)");
        return strC;
    }

    @Override // J3.h
    public String c() {
        return this.f2110i;
    }

    @Override // J3.h, D3.f
    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            return n.c(j(), aVar.j()) && e().equals(aVar.e());
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (n.c(j(), hVar.c()) && e().equals(hVar.e())) {
                return true;
            }
        }
        return false;
    }

    @Override // J3.h, D3.f
    public int hashCode() {
        if (this.f2111j == 0) {
            int iHashCode = j().hashCode();
            this.f2111j = iHashCode;
            this.f2111j = (iHashCode * 31) + e().hashCode();
        }
        return this.f2111j;
    }
}
