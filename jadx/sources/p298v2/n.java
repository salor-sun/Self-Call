package p298v2;

import D1.G;
import G1.AbstractC0879a;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p023b8.AbstractC1937u;
import p066e8.f;

/* JADX INFO: loaded from: classes.dex */
public final class n extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC1937u f44598d;

    public n(String str, String str2, List list) {
        super(str);
        AbstractC0879a.a(!list.isEmpty());
        this.f44596b = str2;
        AbstractC1937u abstractC1937uZ = AbstractC1937u.z(list);
        this.f44598d = abstractC1937uZ;
        this.f44597c = (String) abstractC1937uZ.get(0);
    }

    private static List d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // D1.H.a
    public void b(G.b bVar) {
        String str = this.f44584a;
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b10 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b10 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b10 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b10 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b10 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b10 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b10 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b10 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b10 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b10 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b10 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b10 = 11;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b10 = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b10 = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b10 = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b10 = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b10 = 16;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b10 = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b10 = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b10 = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b10 = 20;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b10 = 21;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b10 = 22;
                }
                break;
        }
        try {
            switch (b10) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                case 10:
                    bVar.P((CharSequence) this.f44598d.get(0));
                    break;
                case 1:
                case 11:
                    bVar.U((CharSequence) this.f44598d.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = (String) this.f44598d.get(0);
                    bVar.i0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).h0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    bVar.Q((CharSequence) this.f44598d.get(0));
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                case 19:
                    bVar.O((CharSequence) this.f44598d.get(0));
                    break;
                case 5:
                case 20:
                    bVar.V((CharSequence) this.f44598d.get(0));
                    break;
                case 6:
                case 21:
                    String[] strArrT1 = Y.t1((String) this.f44598d.get(0), "/");
                    bVar.t0(Integer.valueOf(Integer.parseInt(strArrT1[0]))).s0(strArrT1.length > 1 ? Integer.valueOf(Integer.parseInt(strArrT1[1])) : null);
                    break;
                case 7:
                case 17:
                    bVar.q0((CharSequence) this.f44598d.get(0));
                    break;
                case 8:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    bVar.v0((CharSequence) this.f44598d.get(0));
                    break;
                case 9:
                case 22:
                    bVar.j0(Integer.valueOf(Integer.parseInt((String) this.f44598d.get(0))));
                    break;
                case 12:
                    Integer numP = f.p((String) this.f44598d.get(0));
                    if (numP != null) {
                        String strA = j.a(numP.intValue());
                        if (strA != null) {
                            bVar.c0(strA);
                        }
                    } else {
                        bVar.c0((CharSequence) this.f44598d.get(0));
                    }
                    break;
                case 14:
                    List listD = d((String) this.f44598d.get(0));
                    int size = listD.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.h0((Integer) listD.get(2));
                            }
                        }
                        bVar.i0((Integer) listD.get(1));
                    }
                    bVar.j0((Integer) listD.get(0));
                    break;
                case 15:
                    List listD2 = d((String) this.f44598d.get(0));
                    int size2 = listD2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.k0((Integer) listD2.get(2));
                            }
                        }
                        bVar.l0((Integer) listD2.get(1));
                    }
                    bVar.m0((Integer) listD2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (Objects.equals(this.f44584a, nVar.f44584a) && Objects.equals(this.f44596b, nVar.f44596b) && this.f44598d.equals(nVar.f44598d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f44584a.hashCode()) * 31;
        String str = this.f44596b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f44598d.hashCode();
    }

    @Override // p298v2.i
    public String toString() {
        return this.f44584a + ": description=" + this.f44596b + ": values=" + this.f44598d;
    }
}
