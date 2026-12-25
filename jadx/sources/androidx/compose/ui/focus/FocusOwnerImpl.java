package androidx.compose.ui.focus;

import Ma.D;
import android.os.Trace;
import android.view.KeyEvent;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.C2687b0;
import p198o0.I;
import p198o0.InterfaceC2702j;
import p198o0.X;
import p198o0.n0;
import p225q.J;
import p225q.L;

/* JADX INFO: loaded from: classes.dex */
public final class FocusOwnerImpl implements Y.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y.q f21738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n0 f21739b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Y.f f21741d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J f21743f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k f21745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f21746i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f21740c = new k(n.f21800a.b(), null, null, 6, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.compose.ui.e f21742e = new X() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        public boolean equals(Object other) {
            return other == this;
        }

        @Override // p198o0.X
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public k e() {
            return this.f21751b.x();
        }

        @Override // p198o0.X
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void f(k node) {
        }

        public int hashCode() {
            return this.f21751b.x().hashCode();
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final L f21744g = new L(1);

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21747a;

        static {
            int[] iArr = new int[Y.b.values().length];
            try {
                iArr[Y.b.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Y.b.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Y.b.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Y.b.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f21747a = iArr;
        }
    }

    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k f21748r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ FocusOwnerImpl f21749s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function1 f21750t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k kVar, FocusOwnerImpl focusOwnerImpl, Function1 function1) {
            super(1);
            this.f21748r = kVar;
            this.f21749s = focusOwnerImpl;
            this.f21750t = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(k kVar) {
            boolean zBooleanValue;
            if (p026bb.n.c(kVar, this.f21748r)) {
                zBooleanValue = false;
            } else {
                if (p026bb.n.c(kVar, this.f21749s.x())) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = ((Boolean) this.f21750t.c(kVar)).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    public FocusOwnerImpl(Y.q qVar, n0 n0Var) {
        this.f21738a = qVar;
        this.f21739b = n0Var;
        this.f21741d = new Y.f(this, n0Var);
    }

    private final boolean A(KeyEvent keyEvent) {
        long jA = p100h0.d.a(keyEvent);
        int iB = p100h0.d.b(keyEvent);
        h0.c.a aVar = p100h0.c.f36821a;
        if (p100h0.c.e(iB, aVar.a())) {
            J j10 = this.f21743f;
            if (j10 == null) {
                j10 = new J(3);
                this.f21743f = j10;
            }
            j10.l(jA);
        } else if (p100h0.c.e(iB, aVar.b())) {
            J j11 = this.f21743f;
            if (j11 == null || !j11.a(jA)) {
                return false;
            }
            J j12 = this.f21743f;
            if (j12 != null) {
                j12.m(jA);
            }
        }
        return true;
    }

    private final boolean v(boolean z10, boolean z11) {
        C2687b0 c2687b0Q0;
        if (g() == null) {
            return true;
        }
        if (l() && !z10) {
            return false;
        }
        k kVarG = g();
        p(null);
        if (z11 && kVarG != null) {
            kVarG.Q1(l() ? Y.o.Captured : Y.o.Active, Y.o.Inactive);
            int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            if (!kVarG.e0().t1()) {
                p156l0.a.b("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.e.c cVarQ1 = kVarG.e0().q1();
            I iL = AbstractC2703k.l(kVarG);
            while (iL != null) {
                if ((iL.q0().k().j1() & iA) != 0) {
                    while (cVarQ1 != null) {
                        if ((cVarQ1.o1() & iA) != 0) {
                            I.c cVar = null;
                            androidx.compose.ui.e.c cVarH = cVarQ1;
                            while (cVarH != null) {
                                if (cVarH instanceof k) {
                                    ((k) cVarH).Q1(Y.o.ActiveParent, Y.o.Inactive);
                                } else if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                    int i10 = 0;
                                    for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarH = cVarN1;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                }
                                                if (cVarH != null) {
                                                    cVar.b(cVarH);
                                                    cVarH = null;
                                                }
                                                cVar.b(cVarN1);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarH = AbstractC2703k.h(cVar);
                            }
                        }
                        cVarQ1 = cVarQ1.q1();
                    }
                }
                iL = iL.w0();
                cVarQ1 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
            }
        }
        return true;
    }

    private final k w() {
        return m.b(this.f21740c);
    }

    private final androidx.compose.ui.e.c y(InterfaceC2702j interfaceC2702j) {
        int iA = AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) | AbstractC2695f0.a(8192);
        if (!interfaceC2702j.e0().t1()) {
            p156l0.a.b("visitLocalDescendants called on an unattached node");
        }
        androidx.compose.ui.e.c cVarE0 = interfaceC2702j.e0();
        androidx.compose.ui.e.c cVar = null;
        if ((cVarE0.j1() & iA) != 0) {
            for (androidx.compose.ui.e.c cVarK1 = cVarE0.k1(); cVarK1 != null; cVarK1 = cVarK1.k1()) {
                if ((cVarK1.o1() & iA) != 0) {
                    if ((AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) & cVarK1.o1()) != 0) {
                        return cVar;
                    }
                    cVar = cVarK1;
                }
            }
        }
        return cVar;
    }

    @Override // Y.j
    public boolean a(androidx.compose.ui.focus.b bVar, Z.g gVar) {
        return this.f21738a.a(bVar, gVar);
    }

    @Override // Y.j
    public void b() {
        this.f21738a.b();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0186 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018e, B:116:0x019c, B:117:0x019f, B:119:0x01ae, B:122:0x01bf, B:126:0x01ca, B:129:0x01d0, B:130:0x01d5, B:150:0x0217, B:131:0x01d9, B:133:0x01e0, B:135:0x01e4, B:137:0x01ee, B:139:0x01f5, B:141:0x01f9, B:143:0x01ff, B:145:0x0208, B:146:0x020c, B:147:0x020f, B:151:0x021c, B:152:0x0221, B:154:0x0227, B:156:0x022d, B:159:0x0238, B:161:0x0240, B:168:0x0257, B:169:0x0259, B:170:0x0269, B:172:0x026d, B:174:0x0271, B:201:0x02d0, B:178:0x027d, B:180:0x0286, B:182:0x028c, B:184:0x0295, B:186:0x029c, B:188:0x02a0, B:189:0x02a5, B:191:0x02ab, B:192:0x02b2, B:194:0x02ba, B:195:0x02bf, B:197:0x02c5, B:198:0x02c8, B:202:0x02db, B:206:0x02eb, B:207:0x02fb, B:209:0x02ff, B:211:0x0303, B:238:0x0362, B:215:0x030f, B:217:0x0318, B:219:0x031e, B:221:0x0327, B:223:0x032e, B:225:0x0332, B:226:0x0337, B:228:0x033d, B:229:0x0344, B:231:0x034c, B:232:0x0351, B:234:0x0357, B:235:0x035a, B:240:0x036f, B:242:0x0376, B:247:0x0389, B:248:0x038b, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d9, B:65:0x00dd, B:35:0x007d, B:37:0x0084, B:39:0x0088, B:41:0x0092, B:43:0x0099, B:45:0x009d, B:47:0x00a3, B:49:0x00ac, B:50:0x00b0, B:51:0x00b3, B:54:0x00bb, B:55:0x00c0, B:56:0x00c5, B:58:0x00cb, B:60:0x00d1, B:66:0x00e3, B:68:0x00f3, B:69:0x00f6, B:71:0x0104, B:74:0x0115, B:78:0x0120, B:109:0x0182, B:111:0x0186, B:81:0x0126, B:83:0x012d, B:85:0x0131, B:87:0x013b, B:89:0x0142, B:91:0x0146, B:93:0x014c, B:95:0x0155, B:96:0x0159, B:97:0x015c, B:100:0x0164, B:101:0x0169, B:102:0x016e, B:104:0x0174, B:106:0x017a), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x018b  */
    /* JADX WARN: Code duplicated, block: B:332:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e3 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018e, B:116:0x019c, B:117:0x019f, B:119:0x01ae, B:122:0x01bf, B:126:0x01ca, B:129:0x01d0, B:130:0x01d5, B:150:0x0217, B:131:0x01d9, B:133:0x01e0, B:135:0x01e4, B:137:0x01ee, B:139:0x01f5, B:141:0x01f9, B:143:0x01ff, B:145:0x0208, B:146:0x020c, B:147:0x020f, B:151:0x021c, B:152:0x0221, B:154:0x0227, B:156:0x022d, B:159:0x0238, B:161:0x0240, B:168:0x0257, B:169:0x0259, B:170:0x0269, B:172:0x026d, B:174:0x0271, B:201:0x02d0, B:178:0x027d, B:180:0x0286, B:182:0x028c, B:184:0x0295, B:186:0x029c, B:188:0x02a0, B:189:0x02a5, B:191:0x02ab, B:192:0x02b2, B:194:0x02ba, B:195:0x02bf, B:197:0x02c5, B:198:0x02c8, B:202:0x02db, B:206:0x02eb, B:207:0x02fb, B:209:0x02ff, B:211:0x0303, B:238:0x0362, B:215:0x030f, B:217:0x0318, B:219:0x031e, B:221:0x0327, B:223:0x032e, B:225:0x0332, B:226:0x0337, B:228:0x033d, B:229:0x0344, B:231:0x034c, B:232:0x0351, B:234:0x0357, B:235:0x035a, B:240:0x036f, B:242:0x0376, B:247:0x0389, B:248:0x038b, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d9, B:65:0x00dd, B:35:0x007d, B:37:0x0084, B:39:0x0088, B:41:0x0092, B:43:0x0099, B:45:0x009d, B:47:0x00a3, B:49:0x00ac, B:50:0x00b0, B:51:0x00b3, B:54:0x00bb, B:55:0x00c0, B:56:0x00c5, B:58:0x00cb, B:60:0x00d1, B:66:0x00e3, B:68:0x00f3, B:69:0x00f6, B:71:0x0104, B:74:0x0115, B:78:0x0120, B:109:0x0182, B:111:0x0186, B:81:0x0126, B:83:0x012d, B:85:0x0131, B:87:0x013b, B:89:0x0142, B:91:0x0146, B:93:0x014c, B:95:0x0155, B:96:0x0159, B:97:0x015c, B:100:0x0164, B:101:0x0169, B:102:0x016e, B:104:0x0174, B:106:0x017a), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018e, B:116:0x019c, B:117:0x019f, B:119:0x01ae, B:122:0x01bf, B:126:0x01ca, B:129:0x01d0, B:130:0x01d5, B:150:0x0217, B:131:0x01d9, B:133:0x01e0, B:135:0x01e4, B:137:0x01ee, B:139:0x01f5, B:141:0x01f9, B:143:0x01ff, B:145:0x0208, B:146:0x020c, B:147:0x020f, B:151:0x021c, B:152:0x0221, B:154:0x0227, B:156:0x022d, B:159:0x0238, B:161:0x0240, B:168:0x0257, B:169:0x0259, B:170:0x0269, B:172:0x026d, B:174:0x0271, B:201:0x02d0, B:178:0x027d, B:180:0x0286, B:182:0x028c, B:184:0x0295, B:186:0x029c, B:188:0x02a0, B:189:0x02a5, B:191:0x02ab, B:192:0x02b2, B:194:0x02ba, B:195:0x02bf, B:197:0x02c5, B:198:0x02c8, B:202:0x02db, B:206:0x02eb, B:207:0x02fb, B:209:0x02ff, B:211:0x0303, B:238:0x0362, B:215:0x030f, B:217:0x0318, B:219:0x031e, B:221:0x0327, B:223:0x032e, B:225:0x0332, B:226:0x0337, B:228:0x033d, B:229:0x0344, B:231:0x034c, B:232:0x0351, B:234:0x0357, B:235:0x035a, B:240:0x036f, B:242:0x0376, B:247:0x0389, B:248:0x038b, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d9, B:65:0x00dd, B:35:0x007d, B:37:0x0084, B:39:0x0088, B:41:0x0092, B:43:0x0099, B:45:0x009d, B:47:0x00a3, B:49:0x00ac, B:50:0x00b0, B:51:0x00b3, B:54:0x00bb, B:55:0x00c0, B:56:0x00c5, B:58:0x00cb, B:60:0x00d1, B:66:0x00e3, B:68:0x00f3, B:69:0x00f6, B:71:0x0104, B:74:0x0115, B:78:0x0120, B:109:0x0182, B:111:0x0186, B:81:0x0126, B:83:0x012d, B:85:0x0131, B:87:0x013b, B:89:0x0142, B:91:0x0146, B:93:0x014c, B:95:0x0155, B:96:0x0159, B:97:0x015c, B:100:0x0164, B:101:0x0169, B:102:0x016e, B:104:0x0174, B:106:0x017a), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0104 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018e, B:116:0x019c, B:117:0x019f, B:119:0x01ae, B:122:0x01bf, B:126:0x01ca, B:129:0x01d0, B:130:0x01d5, B:150:0x0217, B:131:0x01d9, B:133:0x01e0, B:135:0x01e4, B:137:0x01ee, B:139:0x01f5, B:141:0x01f9, B:143:0x01ff, B:145:0x0208, B:146:0x020c, B:147:0x020f, B:151:0x021c, B:152:0x0221, B:154:0x0227, B:156:0x022d, B:159:0x0238, B:161:0x0240, B:168:0x0257, B:169:0x0259, B:170:0x0269, B:172:0x026d, B:174:0x0271, B:201:0x02d0, B:178:0x027d, B:180:0x0286, B:182:0x028c, B:184:0x0295, B:186:0x029c, B:188:0x02a0, B:189:0x02a5, B:191:0x02ab, B:192:0x02b2, B:194:0x02ba, B:195:0x02bf, B:197:0x02c5, B:198:0x02c8, B:202:0x02db, B:206:0x02eb, B:207:0x02fb, B:209:0x02ff, B:211:0x0303, B:238:0x0362, B:215:0x030f, B:217:0x0318, B:219:0x031e, B:221:0x0327, B:223:0x032e, B:225:0x0332, B:226:0x0337, B:228:0x033d, B:229:0x0344, B:231:0x034c, B:232:0x0351, B:234:0x0357, B:235:0x035a, B:240:0x036f, B:242:0x0376, B:247:0x0389, B:248:0x038b, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d9, B:65:0x00dd, B:35:0x007d, B:37:0x0084, B:39:0x0088, B:41:0x0092, B:43:0x0099, B:45:0x009d, B:47:0x00a3, B:49:0x00ac, B:50:0x00b0, B:51:0x00b3, B:54:0x00bb, B:55:0x00c0, B:56:0x00c5, B:58:0x00cb, B:60:0x00d1, B:66:0x00e3, B:68:0x00f3, B:69:0x00f6, B:71:0x0104, B:74:0x0115, B:78:0x0120, B:109:0x0182, B:111:0x0186, B:81:0x0126, B:83:0x012d, B:85:0x0131, B:87:0x013b, B:89:0x0142, B:91:0x0146, B:93:0x014c, B:95:0x0155, B:96:0x0159, B:97:0x015c, B:100:0x0164, B:101:0x0169, B:102:0x016e, B:104:0x0174, B:106:0x017a), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0113 A[ADDED_TO_REGION, LOOP:15: B:73:0x0113->B:101:0x0169, LOOP_START, PHI: r10
      0x0113: PHI (r10v9 androidx.compose.ui.e$c) = (r10v4 androidx.compose.ui.e$c), (r10v10 androidx.compose.ui.e$c) binds: [B:72:0x0111, B:101:0x0169] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0115 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018e, B:116:0x019c, B:117:0x019f, B:119:0x01ae, B:122:0x01bf, B:126:0x01ca, B:129:0x01d0, B:130:0x01d5, B:150:0x0217, B:131:0x01d9, B:133:0x01e0, B:135:0x01e4, B:137:0x01ee, B:139:0x01f5, B:141:0x01f9, B:143:0x01ff, B:145:0x0208, B:146:0x020c, B:147:0x020f, B:151:0x021c, B:152:0x0221, B:154:0x0227, B:156:0x022d, B:159:0x0238, B:161:0x0240, B:168:0x0257, B:169:0x0259, B:170:0x0269, B:172:0x026d, B:174:0x0271, B:201:0x02d0, B:178:0x027d, B:180:0x0286, B:182:0x028c, B:184:0x0295, B:186:0x029c, B:188:0x02a0, B:189:0x02a5, B:191:0x02ab, B:192:0x02b2, B:194:0x02ba, B:195:0x02bf, B:197:0x02c5, B:198:0x02c8, B:202:0x02db, B:206:0x02eb, B:207:0x02fb, B:209:0x02ff, B:211:0x0303, B:238:0x0362, B:215:0x030f, B:217:0x0318, B:219:0x031e, B:221:0x0327, B:223:0x032e, B:225:0x0332, B:226:0x0337, B:228:0x033d, B:229:0x0344, B:231:0x034c, B:232:0x0351, B:234:0x0357, B:235:0x035a, B:240:0x036f, B:242:0x0376, B:247:0x0389, B:248:0x038b, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d9, B:65:0x00dd, B:35:0x007d, B:37:0x0084, B:39:0x0088, B:41:0x0092, B:43:0x0099, B:45:0x009d, B:47:0x00a3, B:49:0x00ac, B:50:0x00b0, B:51:0x00b3, B:54:0x00bb, B:55:0x00c0, B:56:0x00c5, B:58:0x00cb, B:60:0x00d1, B:66:0x00e3, B:68:0x00f3, B:69:0x00f6, B:71:0x0104, B:74:0x0115, B:78:0x0120, B:109:0x0182, B:111:0x0186, B:81:0x0126, B:83:0x012d, B:85:0x0131, B:87:0x013b, B:89:0x0142, B:91:0x0146, B:93:0x014c, B:95:0x0155, B:96:0x0159, B:97:0x015c, B:100:0x0164, B:101:0x0169, B:102:0x016e, B:104:0x0174, B:106:0x017a), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x011c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0120 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018e, B:116:0x019c, B:117:0x019f, B:119:0x01ae, B:122:0x01bf, B:126:0x01ca, B:129:0x01d0, B:130:0x01d5, B:150:0x0217, B:131:0x01d9, B:133:0x01e0, B:135:0x01e4, B:137:0x01ee, B:139:0x01f5, B:141:0x01f9, B:143:0x01ff, B:145:0x0208, B:146:0x020c, B:147:0x020f, B:151:0x021c, B:152:0x0221, B:154:0x0227, B:156:0x022d, B:159:0x0238, B:161:0x0240, B:168:0x0257, B:169:0x0259, B:170:0x0269, B:172:0x026d, B:174:0x0271, B:201:0x02d0, B:178:0x027d, B:180:0x0286, B:182:0x028c, B:184:0x0295, B:186:0x029c, B:188:0x02a0, B:189:0x02a5, B:191:0x02ab, B:192:0x02b2, B:194:0x02ba, B:195:0x02bf, B:197:0x02c5, B:198:0x02c8, B:202:0x02db, B:206:0x02eb, B:207:0x02fb, B:209:0x02ff, B:211:0x0303, B:238:0x0362, B:215:0x030f, B:217:0x0318, B:219:0x031e, B:221:0x0327, B:223:0x032e, B:225:0x0332, B:226:0x0337, B:228:0x033d, B:229:0x0344, B:231:0x034c, B:232:0x0351, B:234:0x0357, B:235:0x035a, B:240:0x036f, B:242:0x0376, B:247:0x0389, B:248:0x038b, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d9, B:65:0x00dd, B:35:0x007d, B:37:0x0084, B:39:0x0088, B:41:0x0092, B:43:0x0099, B:45:0x009d, B:47:0x00a3, B:49:0x00ac, B:50:0x00b0, B:51:0x00b3, B:54:0x00bb, B:55:0x00c0, B:56:0x00c5, B:58:0x00cb, B:60:0x00d1, B:66:0x00e3, B:68:0x00f3, B:69:0x00f6, B:71:0x0104, B:74:0x0115, B:78:0x0120, B:109:0x0182, B:111:0x0186, B:81:0x0126, B:83:0x012d, B:85:0x0131, B:87:0x013b, B:89:0x0142, B:91:0x0146, B:93:0x014c, B:95:0x0155, B:96:0x0159, B:97:0x015c, B:100:0x0164, B:101:0x0169, B:102:0x016e, B:104:0x0174, B:106:0x017a), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0126 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018e, B:116:0x019c, B:117:0x019f, B:119:0x01ae, B:122:0x01bf, B:126:0x01ca, B:129:0x01d0, B:130:0x01d5, B:150:0x0217, B:131:0x01d9, B:133:0x01e0, B:135:0x01e4, B:137:0x01ee, B:139:0x01f5, B:141:0x01f9, B:143:0x01ff, B:145:0x0208, B:146:0x020c, B:147:0x020f, B:151:0x021c, B:152:0x0221, B:154:0x0227, B:156:0x022d, B:159:0x0238, B:161:0x0240, B:168:0x0257, B:169:0x0259, B:170:0x0269, B:172:0x026d, B:174:0x0271, B:201:0x02d0, B:178:0x027d, B:180:0x0286, B:182:0x028c, B:184:0x0295, B:186:0x029c, B:188:0x02a0, B:189:0x02a5, B:191:0x02ab, B:192:0x02b2, B:194:0x02ba, B:195:0x02bf, B:197:0x02c5, B:198:0x02c8, B:202:0x02db, B:206:0x02eb, B:207:0x02fb, B:209:0x02ff, B:211:0x0303, B:238:0x0362, B:215:0x030f, B:217:0x0318, B:219:0x031e, B:221:0x0327, B:223:0x032e, B:225:0x0332, B:226:0x0337, B:228:0x033d, B:229:0x0344, B:231:0x034c, B:232:0x0351, B:234:0x0357, B:235:0x035a, B:240:0x036f, B:242:0x0376, B:247:0x0389, B:248:0x038b, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d9, B:65:0x00dd, B:35:0x007d, B:37:0x0084, B:39:0x0088, B:41:0x0092, B:43:0x0099, B:45:0x009d, B:47:0x00a3, B:49:0x00ac, B:50:0x00b0, B:51:0x00b3, B:54:0x00bb, B:55:0x00c0, B:56:0x00c5, B:58:0x00cb, B:60:0x00d1, B:66:0x00e3, B:68:0x00f3, B:69:0x00f6, B:71:0x0104, B:74:0x0115, B:78:0x0120, B:109:0x0182, B:111:0x0186, B:81:0x0126, B:83:0x012d, B:85:0x0131, B:87:0x013b, B:89:0x0142, B:91:0x0146, B:93:0x014c, B:95:0x0155, B:96:0x0159, B:97:0x015c, B:100:0x0164, B:101:0x0169, B:102:0x016e, B:104:0x0174, B:106:0x017a), top: B:253:0x0009 }] */
    @Override // Y.j
    public boolean c(KeyEvent keyEvent, p012ab.a aVar) {
        k kVar;
        int iA;
        androidx.compose.ui.e.c cVarQ1;
        I iL;
        Object obj;
        p100h0.e eVar;
        androidx.compose.ui.e.c cVarE0;
        C2687b0 c2687b0Q0;
        I.c cVar;
        androidx.compose.ui.e.c cVarH;
        Object obj2;
        C2687b0 c2687b0Q1;
        C2687b0 c2687b0Q2;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.f21741d.b()) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                Trace.endSection();
                return false;
            }
            if (!A(keyEvent)) {
                Trace.endSection();
                return false;
            }
            k kVarW = w();
            if (kVarW == null || (cVarE0 = y(kVarW)) == null) {
                if (kVarW != null) {
                    int iA2 = AbstractC2695f0.a(8192);
                    if (!kVarW.e0().t1()) {
                        p156l0.a.b("visitAncestors called on an unattached node");
                    }
                    androidx.compose.ui.e.c cVarE1 = kVarW.e0();
                    I iL2 = AbstractC2703k.l(kVarW);
                    loop10: while (true) {
                        if (iL2 == null) {
                            obj2 = null;
                            break;
                        }
                        if ((iL2.q0().k().j1() & iA2) != 0) {
                            while (cVarE1 != null) {
                                if ((cVarE1.o1() & iA2) != 0) {
                                    I.c cVar2 = null;
                                    androidx.compose.ui.e.c cVarH2 = cVarE1;
                                    while (cVarH2 != null) {
                                        if (cVarH2 instanceof p100h0.e) {
                                            obj2 = cVarH2;
                                            break loop10;
                                        }
                                        if ((cVarH2.o1() & iA2) != 0 && (cVarH2 instanceof AbstractC2705m)) {
                                            androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH2).N1();
                                            int i10 = 0;
                                            cVarH2 = cVarH2;
                                            cVar2 = cVar2;
                                            while (cVarN1 != null) {
                                                if ((cVarN1.o1() & iA2) != 0) {
                                                    i10++;
                                                    cVar2 = cVar2;
                                                    if (i10 == 1) {
                                                        D d10 = D.f10906a;
                                                        cVarH2 = cVarN1;
                                                    } else {
                                                        if (cVar2 == null) {
                                                            cVar2 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                        }
                                                        if (cVarH2 != null) {
                                                            cVar2.b(cVarH2);
                                                            cVarH2 = null;
                                                        }
                                                        cVar2.b(cVarN1);
                                                    }
                                                }
                                                cVarN1 = cVarN1.k1();
                                                cVarH2 = cVarH2;
                                                cVar2 = cVar2;
                                            }
                                            if (i10 == 1) {
                                            }
                                        }
                                        cVarH2 = AbstractC2703k.h(cVar2);
                                    }
                                }
                                cVarE1 = cVarE1.q1();
                            }
                        }
                        iL2 = iL2.w0();
                        cVarE1 = (iL2 == null || (c2687b0Q1 = iL2.q0()) == null) ? null : c2687b0Q1.o();
                    }
                    p100h0.e eVar2 = (p100h0.e) obj2;
                    if (eVar2 != null) {
                        cVarE0 = eVar2.e0();
                    } else {
                        kVar = this.f21740c;
                        iA = AbstractC2695f0.a(8192);
                        if (!kVar.e0().t1()) {
                            p156l0.a.b("visitAncestors called on an unattached node");
                        }
                        cVarQ1 = kVar.e0().q1();
                        iL = AbstractC2703k.l(kVar);
                        loop14: while (true) {
                            if (iL != null) {
                                obj = null;
                                break;
                            }
                            if ((iL.q0().k().j1() & iA) != 0) {
                                while (cVarQ1 != null) {
                                    if ((cVarQ1.o1() & iA) != 0) {
                                        cVar = null;
                                        cVarH = cVarQ1;
                                        while (cVarH != null) {
                                            if (cVarH instanceof p100h0.e) {
                                                obj = cVarH;
                                                break loop14;
                                            }
                                            if ((cVarH.o1() & iA) == 0 && (cVarH instanceof AbstractC2705m)) {
                                                androidx.compose.ui.e.c cVarN2 = ((AbstractC2705m) cVarH).N1();
                                                int i11 = 0;
                                                cVarH = cVarH;
                                                cVar = cVar;
                                                while (cVarN2 != null) {
                                                    if ((cVarN2.o1() & iA) != 0) {
                                                        i11++;
                                                        cVar = cVar;
                                                        if (i11 == 1) {
                                                            D d11 = D.f10906a;
                                                            cVarH = cVarN2;
                                                        } else {
                                                            if (cVar == null) {
                                                                cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                            }
                                                            if (cVarH != null) {
                                                                cVar.b(cVarH);
                                                                cVarH = null;
                                                            }
                                                            cVar.b(cVarN2);
                                                        }
                                                    }
                                                    cVarN2 = cVarN2.k1();
                                                    cVarH = cVarH;
                                                    cVar = cVar;
                                                }
                                                if (i11 == 1) {
                                                }
                                            }
                                            cVarH = AbstractC2703k.h(cVar);
                                        }
                                    }
                                    cVarQ1 = cVarQ1.q1();
                                }
                            }
                            iL = iL.w0();
                            cVarQ1 = (iL != null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
                        }
                        eVar = (p100h0.e) obj;
                        if (eVar != null) {
                            cVarE0 = eVar.e0();
                        } else {
                            cVarE0 = null;
                        }
                    }
                } else {
                    kVar = this.f21740c;
                    iA = AbstractC2695f0.a(8192);
                    if (!kVar.e0().t1()) {
                        p156l0.a.b("visitAncestors called on an unattached node");
                    }
                    cVarQ1 = kVar.e0().q1();
                    iL = AbstractC2703k.l(kVar);
                    loop14: while (true) {
                        if (iL != null) {
                            obj = null;
                            break;
                        }
                        if ((iL.q0().k().j1() & iA) != 0) {
                            while (cVarQ1 != null) {
                                if ((cVarQ1.o1() & iA) != 0) {
                                    cVar = null;
                                    cVarH = cVarQ1;
                                    while (cVarH != null) {
                                        if (cVarH instanceof p100h0.e) {
                                            obj = cVarH;
                                            break loop14;
                                        }
                                        if ((cVarH.o1() & iA) == 0) {
                                        }
                                        cVarH = AbstractC2703k.h(cVar);
                                    }
                                }
                                cVarQ1 = cVarQ1.q1();
                            }
                        }
                        iL = iL.w0();
                        if (iL != null) {
                        }
                    }
                    eVar = (p100h0.e) obj;
                    if (eVar != null) {
                        cVarE0 = eVar.e0();
                    } else {
                        cVarE0 = null;
                    }
                }
            }
            if (cVarE0 != null) {
                int iA3 = AbstractC2695f0.a(8192);
                if (!cVarE0.e0().t1()) {
                    p156l0.a.b("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.e.c cVarQ2 = cVarE0.e0().q1();
                I iL3 = AbstractC2703k.l(cVarE0);
                ArrayList arrayList = null;
                while (iL3 != null) {
                    if ((iL3.q0().k().j1() & iA3) != 0) {
                        while (cVarQ2 != null) {
                            if ((cVarQ2.o1() & iA3) != 0) {
                                androidx.compose.ui.e.c cVarH3 = cVarQ2;
                                I.c cVar3 = null;
                                while (cVarH3 != null) {
                                    if (cVarH3 instanceof p100h0.e) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(cVarH3);
                                    } else if ((cVarH3.o1() & iA3) != 0 && (cVarH3 instanceof AbstractC2705m)) {
                                        int i12 = 0;
                                        for (androidx.compose.ui.e.c cVarN3 = ((AbstractC2705m) cVarH3).N1(); cVarN3 != null; cVarN3 = cVarN3.k1()) {
                                            if ((cVarN3.o1() & iA3) != 0) {
                                                i12++;
                                                if (i12 == 1) {
                                                    D d12 = D.f10906a;
                                                    cVarH3 = cVarN3;
                                                } else {
                                                    if (cVar3 == null) {
                                                        cVar3 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                    }
                                                    if (cVarH3 != null) {
                                                        cVar3.b(cVarH3);
                                                        cVarH3 = null;
                                                    }
                                                    cVar3.b(cVarN3);
                                                }
                                            }
                                        }
                                        if (i12 == 1) {
                                        }
                                    }
                                    cVarH3 = AbstractC2703k.h(cVar3);
                                }
                            }
                            cVarQ2 = cVarQ2.q1();
                        }
                    }
                    iL3 = iL3.w0();
                    cVarQ2 = (iL3 == null || (c2687b0Q2 = iL3.q0()) == null) ? null : c2687b0Q2.o();
                }
                if (arrayList != null) {
                    int size = arrayList.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i13 = size - 1;
                            if (((p100h0.e) arrayList.get(size)).s0(keyEvent)) {
                                Trace.endSection();
                                return true;
                            }
                            if (i13 < 0) {
                                break;
                            }
                            size = i13;
                        }
                    }
                    D d13 = D.f10906a;
                }
                androidx.compose.ui.e.c cVarE2 = cVarE0.e0();
                p026bb.D d14 = new p026bb.D();
                p026bb.D d15 = new p026bb.D();
                d15.f27317q = cVarE2;
                while (true) {
                    Object obj3 = d15.f27317q;
                    if (obj3 != null) {
                        if (obj3 instanceof p100h0.e) {
                            if (((p100h0.e) obj3).s0(keyEvent)) {
                                Trace.endSection();
                                return true;
                            }
                        } else if ((((androidx.compose.ui.e.c) obj3).o1() & iA3) != 0) {
                            Object obj4 = d15.f27317q;
                            if (obj4 instanceof AbstractC2705m) {
                                int i14 = 0;
                                for (androidx.compose.ui.e.c cVarN4 = ((AbstractC2705m) obj4).N1(); cVarN4 != null; cVarN4 = cVarN4.k1()) {
                                    if ((cVarN4.o1() & iA3) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            d15.f27317q = cVarN4;
                                            D d16 = D.f10906a;
                                        } else {
                                            I.c cVar4 = (I.c) d14.f27317q;
                                            if (cVar4 == null) {
                                                cVar4 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            d14.f27317q = cVar4;
                                            androidx.compose.ui.e.c cVar5 = (androidx.compose.ui.e.c) d15.f27317q;
                                            if (cVar5 != null) {
                                                cVar4.b(cVar5);
                                                d15.f27317q = null;
                                            }
                                            I.c cVar6 = (I.c) d14.f27317q;
                                            if (cVar6 != null) {
                                                cVar6.b(cVarN4);
                                            }
                                        }
                                    }
                                }
                                if (i14 == 1) {
                                }
                            }
                        }
                        d15.f27317q = AbstractC2703k.h((I.c) d14.f27317q);
                    } else {
                        if (((Boolean) aVar.invoke()).booleanValue()) {
                            Trace.endSection();
                            return true;
                        }
                        androidx.compose.ui.e.c cVarE3 = cVarE0.e0();
                        p026bb.D d17 = new p026bb.D();
                        p026bb.D d18 = new p026bb.D();
                        d18.f27317q = cVarE3;
                        while (true) {
                            Object obj5 = d18.f27317q;
                            if (obj5 == null) {
                                if (arrayList != null) {
                                    int size2 = arrayList.size();
                                    for (int i15 = 0; i15 < size2; i15++) {
                                        if (((p100h0.e) arrayList.get(i15)).E0(keyEvent)) {
                                            Trace.endSection();
                                            return true;
                                        }
                                    }
                                    D d19 = D.f10906a;
                                }
                                D d20 = D.f10906a;
                                break;
                            }
                            if (obj5 instanceof p100h0.e) {
                                if (((p100h0.e) obj5).E0(keyEvent)) {
                                    Trace.endSection();
                                    return true;
                                }
                            } else if ((((androidx.compose.ui.e.c) obj5).o1() & iA3) != 0) {
                                Object obj6 = d18.f27317q;
                                if (obj6 instanceof AbstractC2705m) {
                                    int i16 = 0;
                                    for (androidx.compose.ui.e.c cVarN5 = ((AbstractC2705m) obj6).N1(); cVarN5 != null; cVarN5 = cVarN5.k1()) {
                                        if ((cVarN5.o1() & iA3) != 0) {
                                            i16++;
                                            if (i16 == 1) {
                                                d18.f27317q = cVarN5;
                                                D d21 = D.f10906a;
                                            } else {
                                                I.c cVar7 = (I.c) d17.f27317q;
                                                if (cVar7 == null) {
                                                    cVar7 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                }
                                                d17.f27317q = cVar7;
                                                androidx.compose.ui.e.c cVar8 = (androidx.compose.ui.e.c) d18.f27317q;
                                                if (cVar8 != null) {
                                                    cVar7.b(cVar8);
                                                    d18.f27317q = null;
                                                }
                                                I.c cVar9 = (I.c) d17.f27317q;
                                                if (cVar9 != null) {
                                                    cVar9.b(cVarN5);
                                                }
                                            }
                                        }
                                    }
                                    if (i16 == 1) {
                                    }
                                }
                            }
                            d18.f27317q = AbstractC2703k.h((I.c) d17.f27317q);
                        }
                    }
                }
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [I.c] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [I.c] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r4v10, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r4v9, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22, types: [I.c] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // Y.j
    public boolean e(p142k0.b bVar, p012ab.a aVar) {
        p142k0.a aVar2;
        int size;
        C2687b0 c2687b0Q0;
        ?? H10;
        C2687b0 c2687b0Q1;
        if (this.f21741d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        k kVarW = w();
        if (kVarW != null) {
            int iA = AbstractC2695f0.a(16384);
            if (!kVarW.e0().t1()) {
                p156l0.a.b("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.e.c cVarE0 = kVarW.e0();
            I iL = AbstractC2703k.l(kVarW);
            loop0: while (true) {
                if (iL == null) {
                    H10 = 0;
                    break;
                }
                if ((iL.q0().k().j1() & iA) != 0) {
                    while (cVarE0 != null) {
                        if ((cVarE0.o1() & iA) != 0) {
                            ?? cVar = 0;
                            H10 = cVarE0;
                            while (H10 != 0) {
                                if (H10 instanceof p142k0.a) {
                                    break loop0;
                                }
                                if ((H10.o1() & iA) != 0 && (H10 instanceof AbstractC2705m)) {
                                    androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) H10).N1();
                                    int i10 = 0;
                                    H10 = H10;
                                    cVar = cVar;
                                    while (cVarN1 != null) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i10++;
                                            cVar = cVar;
                                            if (i10 == 1) {
                                                H10 = cVarN1;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                }
                                                if (H10 != 0) {
                                                    cVar.b(H10);
                                                    H10 = 0;
                                                }
                                                cVar.b(cVarN1);
                                            }
                                        }
                                        cVarN1 = cVarN1.k1();
                                        H10 = H10;
                                        cVar = cVar;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                H10 = AbstractC2703k.h(cVar);
                            }
                        }
                        cVarE0 = cVarE0.q1();
                    }
                }
                iL = iL.w0();
                cVarE0 = (iL == null || (c2687b0Q1 = iL.q0()) == null) ? null : c2687b0Q1.o();
            }
            aVar2 = (p142k0.a) H10;
        } else {
            aVar2 = null;
        }
        if (aVar2 != null) {
            int iA2 = AbstractC2695f0.a(16384);
            if (!aVar2.e0().t1()) {
                p156l0.a.b("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.e.c cVarQ1 = aVar2.e0().q1();
            I iL2 = AbstractC2703k.l(aVar2);
            ArrayList arrayList = null;
            while (iL2 != null) {
                if ((iL2.q0().k().j1() & iA2) != 0) {
                    while (cVarQ1 != null) {
                        if ((cVarQ1.o1() & iA2) != 0) {
                            androidx.compose.ui.e.c cVarH = cVarQ1;
                            I.c cVar2 = null;
                            while (cVarH != null) {
                                if (cVarH instanceof p142k0.a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarH);
                                } else if ((cVarH.o1() & iA2) != 0 && (cVarH instanceof AbstractC2705m)) {
                                    int i11 = 0;
                                    for (androidx.compose.ui.e.c cVarN2 = ((AbstractC2705m) cVarH).N1(); cVarN2 != null; cVarN2 = cVarN2.k1()) {
                                        if ((cVarN2.o1() & iA2) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarH = cVarN2;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                }
                                                if (cVarH != null) {
                                                    cVar2.b(cVarH);
                                                    cVarH = null;
                                                }
                                                cVar2.b(cVarN2);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarH = AbstractC2703k.h(cVar2);
                            }
                        }
                        cVarQ1 = cVarQ1.q1();
                    }
                }
                iL2 = iL2.w0();
                cVarQ1 = (iL2 == null || (c2687b0Q0 = iL2.q0()) == null) ? null : c2687b0Q0.o();
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i12 = size - 1;
                    if (((p142k0.a) arrayList.get(size)).e1(bVar)) {
                        return true;
                    }
                    if (i12 < 0) {
                        break;
                    }
                    size = i12;
                }
            }
            ?? E10 = aVar2.e0();
            ?? cVar3 = 0;
            while (E10 != 0) {
                if (E10 instanceof p142k0.a) {
                    if (((p142k0.a) E10).e1(bVar)) {
                        return true;
                    }
                } else if ((E10.o1() & iA2) != 0 && (E10 instanceof AbstractC2705m)) {
                    androidx.compose.ui.e.c cVarN3 = ((AbstractC2705m) E10).N1();
                    int i13 = 0;
                    E10 = E10;
                    cVar3 = cVar3;
                    while (cVarN3 != null) {
                        if ((cVarN3.o1() & iA2) != 0) {
                            i13++;
                            cVar3 = cVar3;
                            if (i13 == 1) {
                                E10 = cVarN3;
                            } else {
                                if (cVar3 == 0) {
                                    cVar3 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                }
                                if (E10 != 0) {
                                    cVar3.b(E10);
                                    E10 = 0;
                                }
                                cVar3.b(cVarN3);
                            }
                        }
                        cVarN3 = cVarN3.k1();
                        E10 = E10;
                        cVar3 = cVar3;
                    }
                    if (i13 == 1) {
                    }
                }
                E10 = AbstractC2703k.h(cVar3);
            }
            if (((Boolean) aVar.invoke()).booleanValue()) {
                return true;
            }
            ?? E11 = aVar2.e0();
            ?? cVar4 = 0;
            while (E11 != 0) {
                if (E11 instanceof p142k0.a) {
                    if (((p142k0.a) E11).H(bVar)) {
                        return true;
                    }
                } else if ((E11.o1() & iA2) != 0 && (E11 instanceof AbstractC2705m)) {
                    androidx.compose.ui.e.c cVarN4 = ((AbstractC2705m) E11).N1();
                    int i14 = 0;
                    E11 = E11;
                    cVar4 = cVar4;
                    while (cVarN4 != null) {
                        if ((cVarN4.o1() & iA2) != 0) {
                            i14++;
                            cVar4 = cVar4;
                            if (i14 == 1) {
                                E11 = cVarN4;
                            } else {
                                if (cVar4 == 0) {
                                    cVar4 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                }
                                if (E11 != 0) {
                                    cVar4.b(E11);
                                    E11 = 0;
                                }
                                cVar4.b(cVarN4);
                            }
                        }
                        cVarN4 = cVarN4.k1();
                        E11 = E11;
                        cVar4 = cVar4;
                    }
                    if (i14 == 1) {
                    }
                }
                E11 = AbstractC2703k.h(cVar4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    if (((p142k0.a) arrayList.get(i15)).H(bVar)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // Y.j
    public boolean f(KeyEvent keyEvent) {
        C2687b0 c2687b0Q0;
        if (this.f21741d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        k kVarB = m.b(this.f21740c);
        if (kVarB != null) {
            int iA = AbstractC2695f0.a(131072);
            if (!kVarB.e0().t1()) {
                p156l0.a.b("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.e.c cVarE0 = kVarB.e0();
            I iL = AbstractC2703k.l(kVarB);
            while (iL != null) {
                if ((iL.q0().k().j1() & iA) != 0) {
                    while (cVarE0 != null) {
                        if ((cVarE0.o1() & iA) != 0) {
                            androidx.compose.ui.e.c cVarH = cVarE0;
                            I.c cVar = null;
                            while (cVarH != null) {
                                if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                    int i10 = 0;
                                    for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarH = cVarN1;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                }
                                                if (cVarH != null) {
                                                    cVar.b(cVarH);
                                                    cVarH = null;
                                                }
                                                cVar.b(cVarN1);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarH = AbstractC2703k.h(cVar);
                            }
                        }
                        cVarE0 = cVarE0.q1();
                    }
                }
                iL = iL.w0();
                cVarE0 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
            }
            android.support.v4.media.session.b.a(null);
        }
        return false;
    }

    @Override // Y.j
    public k g() {
        return this.f21745h;
    }

    @Override // Y.j
    public void h(k kVar) {
        this.f21741d.g(kVar);
    }

    @Override // Y.j
    public void i() {
        this.f21741d.e();
    }

    @Override // Y.j
    public androidx.compose.ui.e j() {
        return this.f21742e;
    }

    @Override // Y.j
    public void k(Y.d dVar) {
        this.f21741d.f(dVar);
    }

    @Override // Y.j
    public boolean l() {
        return this.f21746i;
    }

    @Override // Y.j
    public boolean m(boolean z10, boolean z11, boolean z12, int i10) {
        boolean zV;
        if (z10) {
            zV = v(z10, z11);
        } else {
            int i11 = a.f21747a[l.e(this.f21740c, i10).ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                zV = false;
            } else {
                if (i11 != 4) {
                    throw new Ma.n();
                }
                zV = v(z10, z11);
            }
        }
        if (zV && z12) {
            b();
        }
        return zV;
    }

    @Override // Y.j
    public Y.n n() {
        return this.f21740c.N();
    }

    @Override // Y.j
    public Z.g o() {
        k kVarW = w();
        if (kVarW != null) {
            return m.d(kVarW);
        }
        return null;
    }

    @Override // Y.j
    public void p(k kVar) {
        k kVar2 = this.f21745h;
        this.f21745h = kVar;
        if (kVar == null || kVar2 != kVar) {
            z(false);
        }
        if (T.f.f16465c) {
            L lT = t();
            Object[] objArr = lT.f41685a;
            int i10 = lT.f41686b;
            for (int i11 = 0; i11 < i10; i11++) {
                ((Y.g) objArr[i11]).b(kVar2, kVar);
            }
        }
    }

    @Override // Y.j
    public void q() {
        l.b(this.f21740c, true, true);
    }

    @Override // Y.j
    public boolean r(p086g0.c cVar, p012ab.a aVar) {
        C2687b0 c2687b0Q0;
        if (this.f21741d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect touch event while the focus system is invalidated.");
            return false;
        }
        k kVarW = w();
        if (kVarW != null) {
            int iA = AbstractC2695f0.a(2097152);
            if (!kVarW.e0().t1()) {
                p156l0.a.b("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.e.c cVarE0 = kVarW.e0();
            I iL = AbstractC2703k.l(kVarW);
            while (iL != null) {
                if ((iL.q0().k().j1() & iA) != 0) {
                    while (cVarE0 != null) {
                        if ((cVarE0.o1() & iA) != 0) {
                            androidx.compose.ui.e.c cVarH = cVarE0;
                            I.c cVar2 = null;
                            while (cVarH != null) {
                                if ((cVarH.o1() & iA) != 0 && (cVarH instanceof AbstractC2705m)) {
                                    int i10 = 0;
                                    for (androidx.compose.ui.e.c cVarN1 = ((AbstractC2705m) cVarH).N1(); cVarN1 != null; cVarN1 = cVarN1.k1()) {
                                        if ((cVarN1.o1() & iA) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarH = cVarN1;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new I.c(new androidx.compose.ui.e.c[16], 0);
                                                }
                                                if (cVarH != null) {
                                                    cVar2.b(cVarH);
                                                    cVarH = null;
                                                }
                                                cVar2.b(cVarN1);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarH = AbstractC2703k.h(cVar2);
                            }
                        }
                        cVarE0 = cVarE0.q1();
                    }
                }
                iL = iL.w0();
                cVarE0 = (iL == null || (c2687b0Q0 = iL.q0()) == null) ? null : c2687b0Q0.o();
            }
            android.support.v4.media.session.b.a(null);
        }
        return false;
    }

    @Override // Y.j
    public Boolean s(int i10, Z.g gVar, Function1 function1) {
        k kVarW = w();
        if (kVarW != null) {
            h hVarA = m.a(kVarW, i10, this.f21739b.getLayoutDirection());
            h.a aVar = h.f21779b;
            if (p026bb.n.c(hVarA, aVar.a())) {
                return null;
            }
            if (p026bb.n.c(hVarA, aVar.c())) {
                k kVarW2 = w();
                if (kVarW2 != null) {
                    return (Boolean) function1.c(kVarW2);
                }
                return null;
            }
            if (!p026bb.n.c(hVarA, aVar.b())) {
                return Boolean.valueOf(hVarA.d(function1));
            }
        } else {
            kVarW = null;
        }
        return m.e(this.f21740c, i10, this.f21739b.getLayoutDirection(), gVar, new b(kVarW, this, function1));
    }

    @Override // Y.j
    public L t() {
        return this.f21744g;
    }

    @Override // Y.h
    public void u(boolean z10) {
        m(z10, true, true, androidx.compose.ui.focus.b.f21752b.c());
    }

    public final k x() {
        return this.f21740c;
    }

    public void z(boolean z10) {
        if (!((z10 && g() == null) ? false : true)) {
            p156l0.a.a("Cannot capture focus when the active focus target node is unset");
        }
        this.f21746i = z10;
    }
}
