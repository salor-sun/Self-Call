package O1;

import G1.Y;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import p023b8.AbstractC1940x;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f11820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f11821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f11822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Random f11823d;

    public b() {
        this(new Random());
    }

    private static void b(Object obj, long j10, Map map) {
        if (map.containsKey(obj)) {
            j10 = Math.max(j10, ((Long) Y.l((Long) map.get(obj))).longValue());
        }
        map.put(obj, Long.valueOf(j10));
    }

    private List c(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        h(jElapsedRealtime, this.f11820a);
        h(jElapsedRealtime, this.f11821b);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            P1.b bVar = (P1.b) list.get(i10);
            if (!this.f11820a.containsKey(bVar.f12644b) && !this.f11821b.containsKey(Integer.valueOf(bVar.f12645c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(P1.b bVar, P1.b bVar2) {
        int iCompare = Integer.compare(bVar.f12645c, bVar2.f12645c);
        return iCompare != 0 ? iCompare : bVar.f12644b.compareTo(bVar2.f12644b);
    }

    public static int f(List list) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < list.size(); i10++) {
            hashSet.add(Integer.valueOf(((P1.b) list.get(i10)).f12645c));
        }
        return hashSet.size();
    }

    private static void h(long j10, Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j10) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            map.remove(arrayList.get(i10));
        }
    }

    private P1.b k(List list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += ((P1.b) list.get(i11)).f12646d;
        }
        int iNextInt = this.f11823d.nextInt(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            P1.b bVar = (P1.b) list.get(i13);
            i12 += bVar.f12646d;
            if (iNextInt < i12) {
                return bVar;
            }
        }
        return (P1.b) AbstractC1940x.d(list);
    }

    public void e(P1.b bVar, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j10;
        b(bVar.f12644b, jElapsedRealtime, this.f11820a);
        int i10 = bVar.f12645c;
        if (i10 != Integer.MIN_VALUE) {
            b(Integer.valueOf(i10), jElapsedRealtime, this.f11821b);
        }
    }

    public int g(List list) {
        HashSet hashSet = new HashSet();
        List listC = c(list);
        for (int i10 = 0; i10 < listC.size(); i10++) {
            hashSet.add(Integer.valueOf(((P1.b) listC.get(i10)).f12645c));
        }
        return hashSet.size();
    }

    public void i() {
        this.f11820a.clear();
        this.f11821b.clear();
        this.f11822c.clear();
    }

    public P1.b j(List list) {
        List listC = c(list);
        if (listC.size() < 2) {
            return (P1.b) AbstractC1940x.c(listC, null);
        }
        Collections.sort(listC, new Comparator() { // from class: O1.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b.d((P1.b) obj, (P1.b) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        int i10 = ((P1.b) listC.get(0)).f12645c;
        for (int i11 = 0; i11 < listC.size(); i11++) {
            P1.b bVar = (P1.b) listC.get(i11);
            if (i10 != bVar.f12645c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return (P1.b) listC.get(0);
            }
            arrayList.add(new Pair(bVar.f12644b, Integer.valueOf(bVar.f12646d)));
        }
        P1.b bVar2 = (P1.b) this.f11822c.get(arrayList);
        if (bVar2 != null) {
            return bVar2;
        }
        P1.b bVarK = k(listC.subList(0, arrayList.size()));
        this.f11822c.put(arrayList, bVarK);
        return bVarK;
    }

    b(Random random) {
        this.f11822c = new HashMap();
        this.f11823d = random;
        this.f11820a = new HashMap();
        this.f11821b = new HashMap();
    }
}
