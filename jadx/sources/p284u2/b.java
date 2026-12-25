package p284u2;

import D1.G;
import D1.H;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b implements H.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f43431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f43432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f43433f;

    public b(int i10, String str, String str2, String str3, boolean z10, int i11) {
        AbstractC0879a.a(i11 == -1 || i11 > 0);
        this.f43428a = i10;
        this.f43429b = str;
        this.f43430c = str2;
        this.f43431d = str3;
        this.f43432e = z10;
        this.f43433f = i11;
    }

    public static b d(Map map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        boolean zEquals;
        int i11;
        List list = (List) map.get("icy-br");
        boolean z11 = true;
        int i12 = -1;
        if (list != null) {
            String str3 = (String) list.get(0);
            try {
                i11 = Integer.parseInt(str3) * 1000;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        AbstractC0899v.i("IcyHeaders", "Invalid bitrate: " + str3);
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        AbstractC0899v.i("IcyHeaders", "Invalid bitrate header: " + str3);
                        z10 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
            i10 = i11;
        } else {
            z10 = false;
            i10 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        String str4 = null;
        if (list2 != null) {
            str4 = (String) list2.get(0);
            z10 = true;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str = (String) list3.get(0);
            z10 = true;
        } else {
            str = str4;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str2 = (String) list4.get(0);
            z10 = true;
        } else {
            str2 = str4;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i13 = Integer.parseInt(str5);
                if (i13 > 0) {
                    i12 = i13;
                } else {
                    try {
                        AbstractC0899v.i("IcyHeaders", "Invalid metadata interval: " + str5);
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        AbstractC0899v.i("IcyHeaders", "Invalid metadata interval: " + str5);
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        return z10 ? new b(i10, str4, str, str2, zEquals, i12) : null;
    }

    @Override // D1.H.a
    public void b(G.b bVar) {
        String str = this.f43430c;
        if (str != null) {
            bVar.n0(str);
        }
        String str2 = this.f43429b;
        if (str2 != null) {
            bVar.c0(str2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f43428a == bVar.f43428a && Objects.equals(this.f43429b, bVar.f43429b) && Objects.equals(this.f43430c, bVar.f43430c) && Objects.equals(this.f43431d, bVar.f43431d) && this.f43432e == bVar.f43432e && this.f43433f == bVar.f43433f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (527 + this.f43428a) * 31;
        String str = this.f43429b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f43430c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f43431d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f43432e ? 1 : 0)) * 31) + this.f43433f;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f43430c + "\", genre=\"" + this.f43429b + "\", bitrate=" + this.f43428a + ", metadataInterval=" + this.f43433f;
    }
}
