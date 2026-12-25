package p046d2;

import G1.A;
import G1.AbstractC0879a;
import G1.AbstractC0880b;
import G1.InterfaceC0887i;
import G1.Y;
import I1.B;
import I1.f;
import I1.n;
import android.content.Context;
import android.os.Handler;
import java.util.HashMap;
import java.util.Map;
import p009a8.p;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1938v;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d, B {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final AbstractC1937u f34118r = AbstractC1937u.J(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final AbstractC1937u f34119s = AbstractC1937u.J(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final AbstractC1937u f34120t = AbstractC1937u.J(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final AbstractC1937u f34121u = AbstractC1937u.J(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final AbstractC1937u f34122v = AbstractC1937u.J(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final AbstractC1937u f34123w = AbstractC1937u.J(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static i f34124x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1938v f34126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a.C0445a f34127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0887i f34128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f34129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f34130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f34131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f34132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f34133i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f34134j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f34135k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f34136l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f34137m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f34138n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f34139o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f34140p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f34141q;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f34142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f34143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f34144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private InterfaceC0887i f34145d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f34146e;

        public b(Context context) {
            this.f34142a = context == null ? null : context.getApplicationContext();
            this.f34144c = 2000;
            this.f34145d = InterfaceC0887i.f6170a;
            this.f34146e = true;
            HashMap map = new HashMap(8);
            this.f34143b = map;
            map.put(0, 1000000L);
            map.put(2, -9223372036854775807L);
            map.put(3, -9223372036854775807L);
            map.put(4, -9223372036854775807L);
            map.put(5, -9223372036854775807L);
            map.put(10, -9223372036854775807L);
            map.put(9, -9223372036854775807L);
            map.put(7, -9223372036854775807L);
        }

        public i a() {
            return new i(this.f34142a, this.f34143b, this.f34144c, this.f34145d, this.f34146e);
        }
    }

    private static int[] k(String str) {
        str.getClass();
        switch (str) {
            case "AD":
            case "AI":
            case "BB":
            case "BQ":
            case "CW":
            case "DM":
            case "KN":
            case "KY":
            case "SX":
            case "VC":
                return new int[]{1, 2, 0, 0, 2, 2};
            case "AE":
                return new int[]{1, 4, 2, 3, 4, 1};
            case "AF":
            case "SZ":
                return new int[]{4, 4, 3, 4, 2, 2};
            case "AG":
            case "CI":
                return new int[]{2, 4, 3, 4, 2, 2};
            case "AL":
                return new int[]{1, 1, 1, 2, 2, 2};
            case "AM":
            case "PA":
                return new int[]{2, 3, 2, 3, 2, 2};
            case "AO":
                return new int[]{3, 4, 4, 3, 2, 2};
            case "AQ":
            case "ER":
            case "NU":
            case "SC":
            case "SH":
                return new int[]{4, 2, 2, 2, 2, 2};
            case "AR":
                return new int[]{2, 2, 2, 2, 1, 2};
            case "AS":
                return new int[]{2, 2, 3, 3, 2, 2};
            case "AT":
            case "EE":
            case "HU":
            case "IS":
            case "LV":
            case "MT":
            case "SE":
                return new int[]{0, 0, 0, 0, 0, 2};
            case "AU":
                return new int[]{0, 3, 1, 1, 3, 0};
            case "AW":
                return new int[]{2, 2, 3, 4, 2, 2};
            case "AX":
            case "CX":
            case "LI":
            case "MS":
            case "PM":
            case "SM":
            case "VA":
                return new int[]{0, 2, 2, 2, 2, 2};
            case "AZ":
            case "DJ":
            case "LY":
            case "SL":
                return new int[]{4, 2, 3, 3, 2, 2};
            case "BA":
            case "JO":
            case "TR":
                return new int[]{1, 1, 1, 1, 2, 2};
            case "BD":
                return new int[]{2, 1, 3, 2, 4, 2};
            case "BE":
                return new int[]{0, 0, 1, 0, 1, 2};
            case "BF":
            case "SD":
            case "SY":
            case "TD":
                return new int[]{4, 3, 4, 4, 2, 2};
            case "BG":
            case "PT":
            case "SI":
                return new int[]{0, 0, 0, 0, 1, 2};
            case "BH":
                return new int[]{1, 3, 1, 3, 4, 2};
            case "BI":
            case "GQ":
            case "HT":
            case "NE":
            case "VE":
            case "YE":
                return new int[]{4, 4, 4, 4, 2, 2};
            case "BJ":
                return new int[]{4, 4, 2, 3, 2, 2};
            case "BL":
            case "MP":
            case "PY":
                return new int[]{1, 2, 2, 2, 2, 2};
            case "BM":
                return new int[]{0, 2, 0, 0, 2, 2};
            case "BN":
                return new int[]{3, 2, 0, 0, 2, 2};
            case "BO":
                return new int[]{1, 2, 4, 4, 2, 2};
            case "BR":
                return new int[]{1, 1, 1, 1, 2, 4};
            case "BS":
                return new int[]{3, 2, 1, 1, 2, 2};
            case "BT":
                return new int[]{3, 1, 2, 2, 3, 2};
            case "BW":
                return new int[]{3, 2, 1, 0, 2, 2};
            case "BY":
                return new int[]{1, 2, 3, 3, 2, 2};
            case "BZ":
            case "CK":
                return new int[]{2, 2, 2, 1, 2, 2};
            case "CA":
            case "UA":
                return new int[]{0, 2, 1, 2, 3, 3};
            case "CD":
            case "ML":
                return new int[]{3, 3, 2, 2, 2, 2};
            case "CF":
                return new int[]{4, 2, 4, 2, 2, 2};
            case "CG":
            case "EG":
            case "MG":
                return new int[]{3, 4, 3, 3, 2, 2};
            case "CH":
                return new int[]{0, 1, 0, 0, 0, 2};
            case "CL":
            case "TH":
                return new int[]{0, 1, 2, 2, 2, 2};
            case "CM":
            case "MR":
                return new int[]{4, 3, 3, 4, 2, 2};
            case "CN":
                return new int[]{2, 0, 1, 1, 3, 1};
            case "CO":
                return new int[]{2, 3, 3, 2, 2, 2};
            case "CR":
            case "NI":
                return new int[]{2, 4, 4, 4, 2, 2};
            case "CU":
            case "KI":
            case "NR":
            case "TL":
                return new int[]{4, 2, 4, 4, 2, 2};
            case "CV":
                return new int[]{2, 3, 0, 1, 2, 2};
            case "CY":
                return new int[]{1, 0, 1, 0, 0, 2};
            case "CZ":
                return new int[]{0, 0, 2, 0, 1, 2};
            case "DE":
                return new int[]{0, 1, 4, 2, 2, 1};
            case "DK":
                return new int[]{0, 0, 2, 0, 0, 2};
            case "DO":
            case "LR":
                return new int[]{3, 4, 4, 4, 2, 2};
            case "DZ":
            case "TJ":
                return new int[]{3, 3, 4, 4, 2, 2};
            case "EC":
                return new int[]{1, 3, 2, 1, 2, 2};
            case "ES":
                return new int[]{0, 0, 0, 0, 1, 0};
            case "ET":
                return new int[]{4, 3, 4, 4, 4, 2};
            case "FI":
                return new int[]{0, 0, 0, 1, 0, 2};
            case "FJ":
                return new int[]{3, 2, 2, 3, 2, 2};
            case "FK":
            case "NF":
            case "SJ":
                return new int[]{3, 2, 2, 2, 2, 2};
            case "FM":
                return new int[]{4, 2, 4, 0, 2, 2};
            case "FO":
                return new int[]{0, 2, 2, 0, 2, 2};
            case "FR":
                return new int[]{1, 1, 1, 1, 0, 2};
            case "GA":
                return new int[]{3, 4, 0, 0, 2, 2};
            case "GB":
                return new int[]{1, 1, 3, 2, 2, 2};
            case "GD":
                return new int[]{2, 2, 0, 0, 2, 2};
            case "GE":
                return new int[]{1, 1, 0, 2, 2, 2};
            case "GF":
                return new int[]{3, 2, 3, 3, 2, 2};
            case "GG":
                return new int[]{0, 2, 1, 1, 2, 2};
            case "GH":
                return new int[]{3, 3, 3, 2, 2, 2};
            case "GI":
            case "IM":
            case "JE":
                return new int[]{0, 2, 0, 1, 2, 2};
            case "GL":
            case "MC":
                return new int[]{1, 2, 2, 0, 2, 2};
            case "GM":
            case "SS":
                return new int[]{4, 3, 2, 4, 2, 2};
            case "GN":
                return new int[]{3, 4, 4, 2, 2, 2};
            case "GP":
                return new int[]{2, 1, 1, 3, 2, 2};
            case "GR":
                return new int[]{1, 0, 0, 0, 1, 2};
            case "GT":
                return new int[]{2, 1, 2, 1, 2, 2};
            case "GU":
                return new int[]{2, 2, 4, 3, 3, 2};
            case "GW":
                return new int[]{4, 4, 1, 2, 2, 2};
            case "GY":
                return new int[]{3, 1, 1, 3, 2, 2};
            case "HK":
                return new int[]{0, 1, 0, 1, 1, 0};
            case "HR":
            case "KW":
                return new int[]{1, 0, 0, 0, 0, 2};
            case "ID":
                return new int[]{3, 1, 3, 3, 2, 4};
            case "IE":
                return new int[]{1, 1, 1, 1, 1, 2};
            case "IL":
                return new int[]{1, 2, 2, 3, 4, 2};
            case "IN":
                return new int[]{1, 1, 3, 2, 2, 3};
            case "IO":
                return new int[]{3, 2, 2, 0, 2, 2};
            case "IQ":
                return new int[]{3, 2, 3, 2, 2, 2};
            case "IR":
                return new int[]{4, 2, 3, 3, 4, 3};
            case "IT":
                return new int[]{0, 1, 1, 2, 1, 2};
            case "JM":
                return new int[]{2, 4, 3, 1, 2, 2};
            case "JP":
                return new int[]{0, 3, 2, 3, 4, 2};
            case "KE":
                return new int[]{3, 2, 1, 1, 1, 2};
            case "KG":
                return new int[]{2, 1, 1, 2, 2, 2};
            case "KH":
                return new int[]{1, 0, 4, 2, 2, 2};
            case "KM":
            case "VU":
                return new int[]{4, 3, 3, 2, 2, 2};
            case "KR":
                return new int[]{0, 2, 2, 4, 4, 4};
            case "KZ":
                return new int[]{2, 1, 2, 2, 3, 2};
            case "LA":
                return new int[]{1, 2, 1, 3, 2, 2};
            case "LB":
                return new int[]{3, 1, 1, 2, 2, 2};
            case "LC":
                return new int[]{2, 2, 1, 1, 2, 2};
            case "LK":
            case "MM":
                return new int[]{3, 2, 3, 3, 4, 2};
            case "LS":
            case "PG":
                return new int[]{4, 3, 3, 3, 2, 2};
            case "LT":
                return new int[]{0, 1, 0, 1, 0, 2};
            case "LU":
                return new int[]{4, 0, 3, 2, 1, 3};
            case "MA":
                return new int[]{3, 3, 1, 1, 2, 2};
            case "MD":
                return new int[]{1, 0, 0, 0, 2, 2};
            case "ME":
                return new int[]{2, 0, 0, 1, 3, 2};
            case "MF":
                return new int[]{1, 2, 2, 3, 2, 2};
            case "MH":
            case "TM":
            case "TV":
            case "WF":
                return new int[]{4, 2, 2, 4, 2, 2};
            case "MK":
                return new int[]{1, 0, 0, 1, 3, 2};
            case "MN":
                return new int[]{2, 0, 2, 2, 2, 2};
            case "MO":
                return new int[]{0, 2, 4, 4, 3, 1};
            case "MQ":
                return new int[]{2, 1, 2, 3, 2, 2};
            case "MU":
                return new int[]{3, 1, 0, 2, 2, 2};
            case "MV":
                return new int[]{3, 2, 1, 3, 4, 2};
            case "MW":
                return new int[]{3, 2, 2, 1, 2, 2};
            case "MX":
                return new int[]{2, 4, 4, 4, 3, 2};
            case "MY":
                return new int[]{1, 0, 4, 1, 1, 0};
            case "MZ":
            case "WS":
                return new int[]{3, 1, 2, 2, 2, 2};
            case "NA":
                return new int[]{3, 4, 3, 2, 2, 2};
            case "NC":
            case "YT":
                return new int[]{2, 3, 3, 4, 2, 2};
            case "NG":
                return new int[]{3, 4, 2, 1, 2, 2};
            case "NL":
                return new int[]{2, 1, 4, 3, 0, 4};
            case "NO":
                return new int[]{0, 0, 3, 0, 0, 2};
            case "NP":
                return new int[]{2, 2, 4, 3, 2, 2};
            case "NZ":
                return new int[]{0, 0, 1, 2, 4, 2};
            case "OM":
                return new int[]{2, 3, 1, 2, 4, 2};
            case "PE":
                return new int[]{1, 2, 4, 4, 3, 2};
            case "PF":
                return new int[]{2, 2, 3, 1, 2, 2};
            case "PH":
                return new int[]{2, 1, 2, 3, 2, 1};
            case "PK":
                return new int[]{3, 3, 3, 3, 2, 2};
            case "PL":
                return new int[]{1, 0, 2, 2, 4, 4};
            case "PR":
                return new int[]{2, 0, 2, 1, 2, 0};
            case "PS":
                return new int[]{3, 4, 1, 3, 2, 2};
            case "PW":
                return new int[]{2, 2, 4, 1, 2, 2};
            case "QA":
                return new int[]{1, 4, 4, 4, 4, 2};
            case "RE":
                return new int[]{0, 3, 2, 3, 1, 2};
            case "RO":
                return new int[]{0, 0, 1, 1, 3, 2};
            case "RS":
                return new int[]{1, 0, 0, 1, 2, 2};
            case "RU":
                return new int[]{1, 0, 0, 1, 3, 3};
            case "RW":
                return new int[]{3, 3, 2, 0, 2, 2};
            case "SA":
                return new int[]{3, 1, 1, 2, 2, 0};
            case "SB":
            case "ZW":
                return new int[]{4, 2, 4, 3, 2, 2};
            case "SG":
                return new int[]{2, 3, 3, 3, 1, 1};
            case "SK":
                return new int[]{0, 1, 1, 1, 2, 2};
            case "SN":
                return new int[]{4, 4, 3, 2, 2, 2};
            case "SO":
                return new int[]{2, 2, 3, 4, 4, 2};
            case "SR":
                return new int[]{2, 4, 4, 1, 2, 2};
            case "ST":
                return new int[]{2, 2, 1, 2, 2, 2};
            case "SV":
                return new int[]{2, 3, 2, 1, 2, 2};
            case "TC":
                return new int[]{3, 2, 1, 2, 2, 2};
            case "TG":
                return new int[]{3, 4, 1, 0, 2, 2};
            case "TN":
                return new int[]{3, 1, 1, 1, 2, 2};
            case "TO":
                return new int[]{3, 2, 4, 3, 2, 2};
            case "TT":
                return new int[]{2, 4, 1, 0, 2, 2};
            case "TW":
                return new int[]{0, 0, 0, 0, 0, 0};
            case "TZ":
                return new int[]{3, 4, 2, 1, 3, 2};
            case "UG":
                return new int[]{3, 3, 2, 3, 4, 2};
            case "US":
                return new int[]{2, 2, 4, 1, 3, 1};
            case "UY":
                return new int[]{2, 1, 1, 2, 1, 2};
            case "UZ":
                return new int[]{1, 2, 3, 4, 3, 2};
            case "VG":
                return new int[]{2, 2, 1, 1, 2, 4};
            case "VI":
                return new int[]{0, 2, 1, 2, 2, 2};
            case "VN":
                return new int[]{0, 0, 1, 2, 2, 2};
            case "XK":
                return new int[]{1, 2, 1, 1, 2, 2};
            case "ZA":
                return new int[]{2, 4, 2, 1, 1, 2};
            case "ZM":
                return new int[]{4, 4, 4, 3, 2, 2};
            default:
                return new int[]{2, 2, 2, 2, 2, 2};
        }
    }

    private long l(int i10) {
        Long lValueOf = (Long) this.f34126b.get(Integer.valueOf(i10));
        if (lValueOf == null) {
            lValueOf = (Long) this.f34126b.get(0);
        } else if (lValueOf.longValue() == -9223372036854775807L) {
            lValueOf = Long.valueOf(m(this.f34141q, i10));
        }
        if (lValueOf == null) {
            lValueOf = 1000000L;
        }
        return lValueOf.longValue();
    }

    private static long m(String str, int i10) {
        int[] iArrK = k(p.d(str));
        if (i10 != 2) {
            if (i10 == 3) {
                return ((Long) f34119s.get(iArrK[1])).longValue();
            }
            if (i10 == 4) {
                return ((Long) f34120t.get(iArrK[2])).longValue();
            }
            if (i10 == 5) {
                return ((Long) f34121u.get(iArrK[3])).longValue();
            }
            if (i10 != 7) {
                if (i10 == 9) {
                    return ((Long) f34123w.get(iArrK[5])).longValue();
                }
                if (i10 != 10) {
                    return 1000000L;
                }
                return ((Long) f34122v.get(iArrK[4])).longValue();
            }
        }
        return ((Long) f34118r.get(iArrK[0])).longValue();
    }

    public static synchronized i n(Context context) {
        try {
            if (f34124x == null) {
                f34124x = new b(context).a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f34124x;
    }

    private static boolean o(n nVar, boolean z10) {
        return z10 && !nVar.d(8);
    }

    private void p(int i10, long j10, long j11) {
        if (i10 == 0 && j10 == 0 && j11 == this.f34137m) {
            return;
        }
        this.f34137m = j11;
        this.f34127c.c(i10, j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void q(int i10) throws Throwable {
        Throwable th;
        try {
            try {
                int i11 = this.f34138n;
                if (i11 != 0) {
                    try {
                        if (!this.f34129e) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (this.f34139o) {
                    i10 = this.f34140p;
                }
                if (i11 != i10 || this.f34141q == null) {
                    this.f34138n = i10;
                    if (i10 == 1 || i10 == 0 || i10 == 8) {
                        return;
                    }
                    if (this.f34141q == null) {
                        this.f34141q = Y.Y(this.f34125a);
                    }
                    this.f34136l = l(i10);
                    long jE = this.f34128d.e();
                    p(this.f34131g > 0 ? (int) (jE - this.f34132h) : 0, this.f34133i, this.f34136l);
                    this.f34132h = jE;
                    this.f34133i = 0L;
                    this.f34135k = 0L;
                    this.f34134j = 0L;
                    this.f34130f.g();
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    @Override // I1.B
    public synchronized void b(f fVar, n nVar, boolean z10, int i10) {
        if (o(nVar, z10)) {
            this.f34133i += (long) i10;
        }
    }

    @Override // p046d2.d
    public void c(d.a aVar) {
        this.f34127c.d(aVar);
    }

    @Override // p046d2.d
    public void d(Handler handler, d.a aVar) {
        AbstractC0879a.e(handler);
        AbstractC0879a.e(aVar);
        this.f34127c.b(handler, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #1 {all -> 0x0072, blocks: (B:3:0x0001, B:7:0x0009, B:11:0x0011, B:13:0x002e, B:23:0x0060, B:22:0x0055), top: B:38:0x0001 }] */
    @Override // I1.B
    public synchronized void e(f fVar, n nVar, boolean z10) throws Throwable {
        Throwable th;
        i iVar;
        try {
            try {
                if (o(nVar, z10)) {
                    AbstractC0879a.g(this.f34131g > 0);
                    long jE = this.f34128d.e();
                    int i10 = (int) (jE - this.f34132h);
                    this.f34134j += (long) i10;
                    long j10 = this.f34135k;
                    long j11 = this.f34133i;
                    this.f34135k = j10 + j11;
                    if (i10 > 0) {
                        this.f34130f.c((int) Math.sqrt(j11), (j11 * 8000.0f) / i10);
                        if (this.f34134j < 2000) {
                            try {
                                if (this.f34135k >= 524288) {
                                    this.f34136l = (long) this.f34130f.f(0.5f);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            this.f34136l = (long) this.f34130f.f(0.5f);
                        }
                        iVar = this;
                        iVar.p(i10, this.f34133i, this.f34136l);
                        iVar.f34132h = jE;
                        iVar.f34133i = 0L;
                    } else {
                        iVar = this;
                    }
                    iVar.f34131g--;
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    @Override // p046d2.d
    public synchronized long g() {
        return this.f34136l;
    }

    @Override // I1.B
    public synchronized void i(f fVar, n nVar, boolean z10) {
        try {
            if (o(nVar, z10)) {
                if (this.f34131g == 0) {
                    this.f34132h = this.f34128d.e();
                }
                this.f34131g++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private i(Context context, Map map, int i10, InterfaceC0887i interfaceC0887i, boolean z10) {
        this.f34125a = context == null ? null : context.getApplicationContext();
        this.f34126b = AbstractC1938v.c(map);
        this.f34127c = new d.a.C0445a();
        this.f34130f = new r(i10);
        this.f34128d = interfaceC0887i;
        this.f34129e = z10;
        if (context == null) {
            this.f34138n = 0;
            this.f34136l = 1000000L;
            return;
        }
        A aE = A.e(context);
        int iG = aE.g();
        this.f34138n = iG;
        this.f34136l = l(iG);
        aE.k(new A.c() { // from class: d2.h
            @Override // G1.A.c
            public final void a(int i11) throws Throwable {
                this.f34117a.q(i11);
            }
        }, AbstractC0880b.a());
    }

    @Override // p046d2.d
    public B f() {
        return this;
    }

    @Override // I1.B
    public void h(f fVar, n nVar, boolean z10) {
    }
}
