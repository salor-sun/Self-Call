package K2;

import G1.AbstractC0879a;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f8170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f8171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f8172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f8173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f8174j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap f8175k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HashMap f8176l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f8177m;

    private c(String str, String str2, long j10, long j11, g gVar, String[] strArr, String str3, String str4, c cVar) {
        this.f8165a = str;
        this.f8166b = str2;
        this.f8173i = str4;
        this.f8170f = gVar;
        this.f8171g = strArr;
        this.f8167c = str2 != null;
        this.f8168d = j10;
        this.f8169e = j11;
        this.f8172h = (String) AbstractC0879a.e(str3);
        this.f8174j = cVar;
        this.f8175k = new HashMap();
        this.f8176l = new HashMap();
    }

    private void b(Map map, F1.a.b bVar, int i10, int i11, int i12) {
        g gVarF = f.f(this.f8170f, this.f8171g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (gVarF != null) {
            f.a(spannableStringBuilder2, i10, i11, gVarF, this.f8174j, map, i12);
            if ("p".equals(this.f8165a)) {
                if (gVarF.m() != Float.MAX_VALUE) {
                    bVar.m((gVarF.m() * (-90.0f)) / 100.0f);
                }
                if (gVarF.o() != null) {
                    bVar.p(gVarF.o());
                }
                if (gVarF.i() != null) {
                    bVar.j(gVarF.i());
                }
            }
        }
    }

    public static c c(String str, long j10, long j11, g gVar, String[] strArr, String str2, String str3, c cVar) {
        return new c(str, null, j10, j11, gVar, strArr, str2, str3, cVar);
    }

    public static c d(String str) {
        return new c(null, f.b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static void e(SpannableStringBuilder spannableStringBuilder) {
        for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), "");
        }
        for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
            if (spannableStringBuilder.charAt(i10) == ' ') {
                int i11 = i10 + 1;
                int i12 = i11;
                while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                    i12++;
                }
                int i13 = i12 - i11;
                if (i13 > 0) {
                    spannableStringBuilder.delete(i10, i13 + i10);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
            if (spannableStringBuilder.charAt(i14) == '\n') {
                int i15 = i14 + 1;
                if (spannableStringBuilder.charAt(i15) == ' ') {
                    spannableStringBuilder.delete(i15, i14 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
            if (spannableStringBuilder.charAt(i16) == ' ') {
                int i17 = i16 + 1;
                if (spannableStringBuilder.charAt(i17) == '\n') {
                    spannableStringBuilder.delete(i16, i17);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    private void i(TreeSet treeSet, boolean z10) {
        boolean zEquals = "p".equals(this.f8165a);
        boolean zEquals2 = "div".equals(this.f8165a);
        if (z10 || zEquals || (zEquals2 && this.f8173i != null)) {
            long j10 = this.f8168d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f8169e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f8177m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f8177m.size(); i10++) {
            ((c) this.f8177m.get(i10)).i(treeSet, z10 || zEquals);
        }
    }

    private static SpannableStringBuilder k(String str, Map map) {
        if (!map.containsKey(str)) {
            F1.a.b bVar = new F1.a.b();
            bVar.o(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) AbstractC0879a.e(((F1.a.b) map.get(str)).e());
    }

    private void n(long j10, String str, List list) {
        if (!"".equals(this.f8172h)) {
            str = this.f8172h;
        }
        if (m(j10) && "div".equals(this.f8165a) && this.f8173i != null) {
            list.add(new Pair(str, this.f8173i));
            return;
        }
        for (int i10 = 0; i10 < g(); i10++) {
            f(i10).n(j10, str, list);
        }
    }

    private void o(long j10, Map map, Map map2, String str, Map map3) {
        if (m(j10)) {
            String str2 = "".equals(this.f8172h) ? str : this.f8172h;
            Iterator it = this.f8176l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                int iIntValue = this.f8175k.containsKey(str3) ? ((Integer) this.f8175k.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    b(map, (F1.a.b) AbstractC0879a.e((F1.a.b) map3.get(str3)), iIntValue, iIntValue2, ((e) AbstractC0879a.e((e) map2.get(str2))).f8201j);
                }
            }
            for (int i10 = 0; i10 < g(); i10++) {
                f(i10).o(j10, map, map2, str2, map3);
            }
        }
    }

    private void p(long j10, boolean z10, String str, Map map) {
        this.f8175k.clear();
        this.f8176l.clear();
        if ("metadata".equals(this.f8165a)) {
            return;
        }
        if (!"".equals(this.f8172h)) {
            str = this.f8172h;
        }
        String str2 = str;
        if (this.f8167c && z10) {
            k(str2, map).append((CharSequence) AbstractC0879a.e(this.f8166b));
            return;
        }
        if ("br".equals(this.f8165a) && z10) {
            k(str2, map).append('\n');
            return;
        }
        if (m(j10)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f8175k.put((String) entry.getKey(), Integer.valueOf(((CharSequence) AbstractC0879a.e(((F1.a.b) entry.getValue()).e())).length()));
            }
            boolean zEquals = "p".equals(this.f8165a);
            int i10 = 0;
            while (i10 < g()) {
                f(i10).p(j10, z10 || zEquals, str2, map);
                i10++;
                j10 = j10;
                map = map;
            }
            Map map2 = map;
            if (zEquals) {
                f.c(k(str2, map2));
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                this.f8176l.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) AbstractC0879a.e(((F1.a.b) entry2.getValue()).e())).length()));
            }
        }
    }

    public void a(c cVar) {
        if (this.f8177m == null) {
            this.f8177m = new ArrayList();
        }
        this.f8177m.add(cVar);
    }

    public c f(int i10) {
        List list = this.f8177m;
        if (list != null) {
            return (c) list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List list = this.f8177m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List h(long j10, Map map, Map map2, Map map3) {
        List<Pair> arrayList = new ArrayList();
        n(j10, this.f8172h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(j10, false, this.f8172h, treeMap);
        o(j10, map, map2, this.f8172h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e eVar = (e) AbstractC0879a.e((e) map2.get(pair.first));
                arrayList2.add(new F1.a.b().f(bitmapDecodeByteArray).k(eVar.f8193b).l(0).h(eVar.f8194c, 0).i(eVar.f8196e).n(eVar.f8197f).g(eVar.f8198g).r(eVar.f8201j).a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = (e) AbstractC0879a.e((e) map2.get(entry.getKey()));
            F1.a.b bVar = (F1.a.b) entry.getValue();
            e((SpannableStringBuilder) AbstractC0879a.e(bVar.e()));
            bVar.h(eVar2.f8194c, eVar2.f8195d);
            bVar.i(eVar2.f8196e);
            bVar.k(eVar2.f8193b);
            bVar.n(eVar2.f8197f);
            bVar.q(eVar2.f8200i, eVar2.f8199h);
            bVar.r(eVar2.f8201j);
            arrayList2.add(bVar.a());
        }
        return arrayList2;
    }

    public long[] j() {
        TreeSet treeSet = new TreeSet();
        int i10 = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = ((Long) it.next()).longValue();
            i10++;
        }
        return jArr;
    }

    public String[] l() {
        return this.f8171g;
    }

    public boolean m(long j10) {
        long j11 = this.f8168d;
        if (j11 == -9223372036854775807L && this.f8169e == -9223372036854775807L) {
            return true;
        }
        if (j11 <= j10 && this.f8169e == -9223372036854775807L) {
            return true;
        }
        if (j11 != -9223372036854775807L || j10 >= this.f8169e) {
            return j11 <= j10 && j10 < this.f8169e;
        }
        return true;
    }
}
