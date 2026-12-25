package p270t2;

import D1.G;
import D1.H;
import p066e8.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43203b;

    public b(String str, String str2) {
        this.f43202a = p009a8.b.f(str);
        this.f43203b = str2;
    }

    @Override // D1.H.a
    public void b(G.b bVar) {
        String str = this.f43202a;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numP = f.p(this.f43203b);
                if (numP != null) {
                    bVar.s0(numP);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numP2 = f.p(this.f43203b);
                if (numP2 != null) {
                    bVar.r0(numP2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numP3 = f.p(this.f43203b);
                if (numP3 != null) {
                    bVar.t0(numP3);
                    break;
                }
                break;
            case "ALBUM":
                bVar.P(this.f43203b);
                break;
            case "GENRE":
                bVar.c0(this.f43203b);
                break;
            case "TITLE":
                bVar.q0(this.f43203b);
                break;
            case "DESCRIPTION":
                bVar.W(this.f43203b);
                break;
            case "DISCNUMBER":
                Integer numP4 = f.p(this.f43203b);
                if (numP4 != null) {
                    bVar.X(numP4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                bVar.O(this.f43203b);
                break;
            case "ARTIST":
                bVar.Q(this.f43203b);
                break;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f43202a.equals(bVar.f43202a) && this.f43203b.equals(bVar.f43203b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f43202a.hashCode()) * 31) + this.f43203b.hashCode();
    }

    public String toString() {
        return "VC: " + this.f43202a + "=" + this.f43203b;
    }
}
