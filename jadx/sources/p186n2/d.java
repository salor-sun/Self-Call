package p186n2;

import G1.H;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p102h2.C2470n;

/* JADX INFO: loaded from: classes.dex */
final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f39668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f39669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f39670d;

    public d() {
        super(new C2470n());
        this.f39668b = -9223372036854775807L;
        this.f39669c = new long[0];
        this.f39670d = new long[0];
    }

    private static Boolean g(H h10) {
        return Boolean.valueOf(h10.M() == 1);
    }

    private static Object h(H h10, int i10) {
        if (i10 == 0) {
            return j(h10);
        }
        if (i10 == 1) {
            return g(h10);
        }
        if (i10 == 2) {
            return n(h10);
        }
        if (i10 == 3) {
            return l(h10);
        }
        if (i10 == 8) {
            return k(h10);
        }
        if (i10 == 10) {
            return m(h10);
        }
        if (i10 != 11) {
            return null;
        }
        return i(h10);
    }

    private static Date i(H h10) {
        Date date = new Date((long) j(h10).doubleValue());
        h10.c0(2);
        return date;
    }

    private static Double j(H h10) {
        return Double.valueOf(Double.longBitsToDouble(h10.F()));
    }

    private static HashMap k(H h10) {
        int iQ = h10.Q();
        HashMap map = new HashMap(iQ);
        for (int i10 = 0; i10 < iQ; i10++) {
            String strN = n(h10);
            Object objH = h(h10, o(h10));
            if (objH != null) {
                map.put(strN, objH);
            }
        }
        return map;
    }

    private static HashMap l(H h10) {
        HashMap map = new HashMap();
        while (true) {
            String strN = n(h10);
            int iO = o(h10);
            if (iO == 9) {
                return map;
            }
            Object objH = h(h10, iO);
            if (objH != null) {
                map.put(strN, objH);
            }
        }
    }

    private static ArrayList m(H h10) {
        int iQ = h10.Q();
        ArrayList arrayList = new ArrayList(iQ);
        for (int i10 = 0; i10 < iQ; i10++) {
            Object objH = h(h10, o(h10));
            if (objH != null) {
                arrayList.add(objH);
            }
        }
        return arrayList;
    }

    private static String n(H h10) {
        int iU = h10.U();
        int iG = h10.g();
        h10.c0(iU);
        return new String(h10.f(), iG, iU);
    }

    private static int o(H h10) {
        return h10.M();
    }

    @Override // p186n2.e
    protected boolean b(H h10) {
        return true;
    }

    @Override // p186n2.e
    protected boolean c(H h10, long j10) {
        if (o(h10) != 2 || !"onMetaData".equals(n(h10)) || h10.a() == 0 || o(h10) != 8) {
            return false;
        }
        HashMap mapK = k(h10);
        Object obj = mapK.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f39668b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapK.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f39669c = new long[size];
                this.f39670d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f39669c = new long[0];
                        this.f39670d = new long[0];
                        break;
                    }
                    this.f39669c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f39670d[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.f39668b;
    }

    public long[] e() {
        return this.f39670d;
    }

    public long[] f() {
        return this.f39669c;
    }
}
