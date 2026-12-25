package I2;

import E2.d;
import E2.r;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import G1.InterfaceC0891m;
import G1.Y;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f7496g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f7498b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f7500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7501e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7502f = -3.4028235E38f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f7499c = new H();

    public b(List list) {
        if (list == null || list.isEmpty()) {
            this.f7497a = false;
            this.f7498b = null;
            return;
        }
        this.f7497a = true;
        String strK = Y.K((byte[]) list.get(0));
        AbstractC0879a.a(strK.startsWith("Format:"));
        this.f7498b = (a) AbstractC0879a.e(a.a(strK));
        j(new H((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    private static int d(long j10, List list, List list2) {
        int i10;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j10) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j10) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        list.add(i10, Long.valueOf(j10));
        list2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i10 - 1)));
        return i10;
    }

    private static float e(int i10) {
        if (i10 == 0) {
            return 0.05f;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static F1.a f(String str, int i10, c cVar, c.b bVar, float f10, float f11) {
        SpannableString spannableString = new SpannableString(str);
        F1.a.b bVarT = new F1.a.b().o(spannableString).t(i10);
        if (cVar != null) {
            if (cVar.f7505c != null) {
                spannableString.setSpan(new ForegroundColorSpan(cVar.f7505c.intValue()), 0, spannableString.length(), 33);
            }
            if (cVar.f7512j == 3 && cVar.f7506d != null) {
                spannableString.setSpan(new BackgroundColorSpan(cVar.f7506d.intValue()), 0, spannableString.length(), 33);
            }
            float f12 = cVar.f7507e;
            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                bVarT.q(f12 / f11, 1);
            }
            boolean z10 = cVar.f7508f;
            if (z10 && cVar.f7509g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z10) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (cVar.f7509g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (cVar.f7510h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (cVar.f7511i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i11 = bVar.f7528a;
        if (i11 == -1) {
            i11 = cVar != null ? cVar.f7504b : -1;
        }
        bVarT.p(p(i11)).l(o(i11)).i(n(i11));
        PointF pointF = bVar.f7529b;
        if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
            bVarT.k(e(bVarT.d()));
            bVarT.h(e(bVarT.c()), 0);
        } else {
            bVarT.k(pointF.x / f10);
            bVarT.h(bVar.f7529b.y / f11, 0);
        }
        return bVarT.a();
    }

    private Charset g(H h10) {
        Charset charsetW = h10.W();
        return charsetW != null ? charsetW : StandardCharsets.UTF_8;
    }

    private void h(String str, a aVar, List list, List list2) {
        int i10;
        int i11;
        AbstractC0879a.a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", aVar.f7495f);
        if (strArrSplit.length != aVar.f7495f) {
            AbstractC0899v.i("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        int i12 = aVar.f7490a;
        if (i12 != -1) {
            try {
                i10 = Integer.parseInt(strArrSplit[i12].trim());
            } catch (RuntimeException unused) {
                AbstractC0899v.i("SsaParser", "Fail to parse layer: " + strArrSplit[aVar.f7490a]);
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        int i13 = i10;
        long jM = m(strArrSplit[aVar.f7491b]);
        if (jM == -9223372036854775807L) {
            AbstractC0899v.i("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long jM2 = m(strArrSplit[aVar.f7492c]);
        if (jM2 == -9223372036854775807L || jM2 <= jM) {
            AbstractC0899v.i("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.f7500d;
        c cVar = (map == null || (i11 = aVar.f7493d) == -1) ? null : (c) map.get(strArrSplit[i11].trim());
        String str2 = strArrSplit[aVar.f7494e];
        F1.a aVarF = f(c.b.d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), i13, cVar, c.b.b(str2), this.f7501e, this.f7502f);
        int iD = d(jM2, list2, list);
        for (int iD2 = d(jM, list2, list); iD2 < iD; iD2++) {
            ((List) list.get(iD2)).add(aVarF);
        }
    }

    private void i(H h10, List list, List list2, Charset charset) {
        a aVarA = this.f7497a ? this.f7498b : null;
        while (true) {
            String strY = h10.y(charset);
            if (strY == null) {
                return;
            }
            if (strY.startsWith("Format:")) {
                aVarA = a.a(strY);
            } else if (strY.startsWith("Dialogue:")) {
                if (aVarA == null) {
                    AbstractC0899v.i("SsaParser", "Skipping dialogue line before complete format: " + strY);
                } else {
                    h(strY, aVarA, list, list2);
                }
            }
        }
    }

    private void j(H h10, Charset charset) {
        while (true) {
            String strY = h10.y(charset);
            if (strY == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strY)) {
                k(h10, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strY)) {
                this.f7500d = l(h10, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strY)) {
                AbstractC0899v.g("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strY)) {
                return;
            }
        }
    }

    private void k(H h10, Charset charset) {
        while (true) {
            String strY = h10.y(charset);
            if (strY == null) {
                return;
            }
            if (h10.a() != 0 && h10.l(charset) == 91) {
                return;
            }
            String[] strArrSplit = strY.split(":");
            if (strArrSplit.length == 2) {
                String strE = p009a8.b.e(strArrSplit[0].trim());
                strE.getClass();
                if (strE.equals("playresx")) {
                    this.f7501e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strE.equals("playresy")) {
                    try {
                        this.f7502f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map l(H h10, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c.a aVarA = null;
        while (true) {
            String strY = h10.y(charset);
            if (strY == null || (h10.a() != 0 && h10.l(charset) == 91)) {
                break;
            }
            if (strY.startsWith("Format:")) {
                aVarA = c.a.a(strY);
            } else if (strY.startsWith("Style:")) {
                if (aVarA == null) {
                    AbstractC0899v.i("SsaParser", "Skipping 'Style:' line before 'Format:' line: " + strY);
                } else {
                    c cVarB = c.b(strY, aVarA);
                    if (cVarB != null) {
                        linkedHashMap.put(cVarB.f7503a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long m(String str) {
        Matcher matcher = f7496g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) Y.l(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) Y.l(matcher.group(2))) * 60000000) + (Long.parseLong((String) Y.l(matcher.group(3))) * 1000000) + (Long.parseLong((String) Y.l(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    private static int n(int i10) {
        switch (i10) {
            case -1:
                return Integer.MIN_VALUE;
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            default:
                AbstractC0899v.i("SsaParser", "Unknown alignment: " + i10);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    private static int o(int i10) {
        switch (i10) {
            case -1:
                return Integer.MIN_VALUE;
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            default:
                AbstractC0899v.i("SsaParser", "Unknown alignment: " + i10);
                return Integer.MIN_VALUE;
            case 1:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    private static Layout.Alignment p(int i10) {
        switch (i10) {
            case -1:
                return null;
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            default:
                AbstractC0899v.i("SsaParser", "Unknown alignment: " + i10);
                return null;
            case 1:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // E2.r
    public int b() {
        return 1;
    }

    @Override // E2.r
    public void c(byte[] bArr, int i10, int i11, r.b bVar, InterfaceC0891m interfaceC0891m) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f7499c.Z(bArr, i10 + i11);
        this.f7499c.b0(i10);
        Charset charsetG = g(this.f7499c);
        if (!this.f7497a) {
            j(this.f7499c, charsetG);
        }
        i(this.f7499c, arrayList, arrayList2, charsetG);
        ArrayList arrayList3 = (bVar.f4538a == -9223372036854775807L || !bVar.f4539b) ? null : new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            List list = (List) arrayList.get(i12);
            if (!list.isEmpty() || i12 == 0) {
                if (i12 == arrayList.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = ((Long) arrayList2.get(i12)).longValue();
                long jLongValue2 = ((Long) arrayList2.get(i12 + 1)).longValue();
                d dVar = new d(list, jLongValue, jLongValue2 - jLongValue);
                long j10 = bVar.f4538a;
                if (j10 == -9223372036854775807L || jLongValue2 >= j10) {
                    interfaceC0891m.accept(dVar);
                } else if (arrayList3 != null) {
                    arrayList3.add(dVar);
                }
            }
        }
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                interfaceC0891m.accept((d) it.next());
            }
        }
    }
}
