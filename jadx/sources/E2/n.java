package E2;

import D1.C0739v;
import D1.J;
import G1.AbstractC0879a;
import G1.H;
import G1.InterfaceC0891m;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p102h2.E;
import p102h2.I;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
public class n implements InterfaceC2472p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f4519a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0739v f4521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f4522d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f4525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f4527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f4528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f4529k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f4520b = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f4524f = Y.f6145f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final H f4523e = new H();

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements Comparable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final long f4530q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final byte[] f4531r;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.f4530q, bVar.f4530q);
        }

        private b(long j10, byte[] bArr) {
            this.f4530q = j10;
            this.f4531r = bArr;
        }
    }

    public n(r rVar, C0739v c0739v) {
        this.f4519a = rVar;
        this.f4521c = c0739v != null ? c0739v.b().y0("application/x-media3-cues").U(c0739v.f3357o).Y(rVar.b()).P() : null;
        this.f4522d = new ArrayList();
        this.f4527i = 0;
        this.f4528j = Y.f6146g;
        this.f4529k = -9223372036854775807L;
    }

    public static /* synthetic */ void c(n nVar, d dVar) {
        nVar.getClass();
        b bVar = new b(dVar.f4510b, nVar.f4520b.a(dVar.f4509a, dVar.f4511c));
        nVar.f4522d.add(bVar);
        long j10 = nVar.f4529k;
        if (j10 == -9223372036854775807L || dVar.f4512d >= j10) {
            nVar.l(bVar);
        }
    }

    private void e() throws J {
        try {
            long j10 = this.f4529k;
            this.f4519a.c(this.f4524f, 0, this.f4526h, j10 != -9223372036854775807L ? r.b.c(j10) : r.b.b(), new InterfaceC0891m() { // from class: E2.m
                @Override // G1.InterfaceC0891m
                public final void accept(Object obj) {
                    n.c(this.f4518a, (d) obj);
                }
            });
            Collections.sort(this.f4522d);
            this.f4528j = new long[this.f4522d.size()];
            for (int i10 = 0; i10 < this.f4522d.size(); i10++) {
                this.f4528j[i10] = ((b) this.f4522d.get(i10)).f4530q;
            }
            this.f4524f = Y.f6145f;
        } catch (RuntimeException e10) {
            throw J.a("SubtitleParser failed.", e10);
        }
    }

    private boolean f(InterfaceC2473q interfaceC2473q) {
        byte[] bArr = this.f4524f;
        if (bArr.length == this.f4526h) {
            this.f4524f = Arrays.copyOf(bArr, bArr.length + IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        }
        byte[] bArr2 = this.f4524f;
        int i10 = this.f4526h;
        int i11 = interfaceC2473q.read(bArr2, i10, bArr2.length - i10);
        if (i11 != -1) {
            this.f4526h += i11;
        }
        long length = interfaceC2473q.getLength();
        return (length != -1 && ((long) this.f4526h) == length) || i11 == -1;
    }

    private boolean i(InterfaceC2473q interfaceC2473q) {
        return interfaceC2473q.a((interfaceC2473q.getLength() > (-1L) ? 1 : (interfaceC2473q.getLength() == (-1L) ? 0 : -1)) != 0 ? p066e8.f.e(interfaceC2473q.getLength()) : IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == -1;
    }

    private void j() {
        long j10 = this.f4529k;
        for (int iK = j10 == -9223372036854775807L ? 0 : Y.k(this.f4528j, j10, true, true); iK < this.f4522d.size(); iK++) {
            l((b) this.f4522d.get(iK));
        }
    }

    private void l(b bVar) {
        AbstractC0879a.i(this.f4525g);
        int length = bVar.f4531r.length;
        this.f4523e.Y(bVar.f4531r);
        this.f4525g.c(this.f4523e, length);
        this.f4525g.a(bVar.f4530q, 1, length, 0, null);
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
        if (this.f4527i == 5) {
            return;
        }
        this.f4519a.reset();
        this.f4527i = 5;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        int i10 = this.f4527i;
        AbstractC0879a.g((i10 == 0 || i10 == 5) ? false : true);
        this.f4529k = j11;
        if (this.f4527i == 2) {
            this.f4527i = 1;
        }
        if (this.f4527i == 4) {
            this.f4527i = 3;
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void d(p102h2.r rVar) {
        AbstractC0879a.g(this.f4527i == 0);
        O oF = rVar.f(0, 3);
        this.f4525g = oF;
        C0739v c0739v = this.f4521c;
        if (c0739v != null) {
            oF.e(c0739v);
            rVar.r();
            rVar.g(new E(new long[]{0}, new long[]{0}, -9223372036854775807L));
        }
        this.f4527i = 1;
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        return true;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, I i10) throws J {
        int i11 = this.f4527i;
        AbstractC0879a.g((i11 == 0 || i11 == 5) ? false : true);
        if (this.f4527i == 1) {
            int iE = interfaceC2473q.getLength() != -1 ? p066e8.f.e(interfaceC2473q.getLength()) : IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            if (iE > this.f4524f.length) {
                this.f4524f = new byte[iE];
            }
            this.f4526h = 0;
            this.f4527i = 2;
        }
        if (this.f4527i == 2 && f(interfaceC2473q)) {
            e();
            this.f4527i = 4;
        }
        if (this.f4527i == 3 && i(interfaceC2473q)) {
            j();
            this.f4527i = 4;
        }
        return this.f4527i == 4 ? -1 : 0;
    }
}
