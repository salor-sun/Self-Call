package R1;

import D1.C0739v;
import D1.J;
import E2.r;
import E2.s;
import G1.AbstractC0879a;
import G1.H;
import G1.M;
import android.text.TextUtils;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC2472p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f14067i = Pattern.compile("LOCAL:([^,]+)");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f14068j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M f14070b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r.a f14072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f14073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p102h2.r f14074f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f14076h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f14071c = new H();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f14075g = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];

    public k(String str, M m10, r.a aVar, boolean z10) {
        this.f14069a = str;
        this.f14070b = m10;
        this.f14072d = aVar;
        this.f14073e = z10;
    }

    private O c(long j10) {
        O oF = this.f14074f.f(0, 3);
        oF.e(new C0739v.b().y0("text/vtt").n0(this.f14069a).C0(j10).P());
        this.f14074f.r();
        return oF;
    }

    private void e() throws J {
        H h10 = new H(this.f14075g);
        N2.h.e(h10);
        long jH = 0;
        long jD = 0;
        for (String strX = h10.x(); !TextUtils.isEmpty(strX); strX = h10.x()) {
            if (strX.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f14067i.matcher(strX);
                if (!matcher.find()) {
                    throw J.a("X-TIMESTAMP-MAP doesn't contain local timestamp: " + strX, null);
                }
                Matcher matcher2 = f14068j.matcher(strX);
                if (!matcher2.find()) {
                    throw J.a("X-TIMESTAMP-MAP doesn't contain media timestamp: " + strX, null);
                }
                jD = N2.h.d((String) AbstractC0879a.e(matcher.group(1)));
                jH = M.h(Long.parseLong((String) AbstractC0879a.e(matcher2.group(1))));
            }
        }
        Matcher matcherA = N2.h.a(h10);
        if (matcherA == null) {
            c(0L);
            return;
        }
        long jD2 = N2.h.d((String) AbstractC0879a.e(matcherA.group(1)));
        long jB = this.f14070b.b(M.l((jH + jD2) - jD));
        O oC = c(jB - jD2);
        this.f14071c.Z(this.f14075g, this.f14076h);
        oC.c(this.f14071c, this.f14076h);
        oC.a(jB, 1, this.f14076h, 0, null);
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        throw new IllegalStateException();
    }

    @Override // p102h2.InterfaceC2472p
    public void d(p102h2.r rVar) {
        if (this.f14073e) {
            rVar = new s(rVar, this.f14072d);
        }
        this.f14074f = rVar;
        rVar.g(new h2.J.b(-9223372036854775807L));
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        interfaceC2473q.c(this.f14075g, 0, 6, false);
        this.f14071c.Z(this.f14075g, 6);
        if (N2.h.b(this.f14071c)) {
            return true;
        }
        interfaceC2473q.c(this.f14075g, 6, 3, false);
        this.f14071c.Z(this.f14075g, 9);
        return N2.h.b(this.f14071c);
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) throws J {
        AbstractC0879a.e(this.f14074f);
        int length = (int) interfaceC2473q.getLength();
        int i11 = this.f14076h;
        byte[] bArr = this.f14075g;
        if (i11 == bArr.length) {
            this.f14075g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f14075g;
        int i12 = this.f14076h;
        int i13 = interfaceC2473q.read(bArr2, i12, bArr2.length - i12);
        if (i13 != -1) {
            int i14 = this.f14076h + i13;
            this.f14076h = i14;
            if (length == -1 || i14 != length) {
                return 0;
            }
        }
        e();
        return -1;
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
