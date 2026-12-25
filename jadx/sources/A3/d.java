package A3;

import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f128c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f126a = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f129d = 0;

    private boolean b() {
        return this.f128c.f114b != 0;
    }

    private int d() {
        try {
            return this.f127b.get() & 255;
        } catch (Exception unused) {
            this.f128c.f114b = 1;
            return 0;
        }
    }

    private void e() {
        this.f128c.f116d.f102a = n();
        this.f128c.f116d.f103b = n();
        this.f128c.f116d.f104c = n();
        this.f128c.f116d.f105d = n();
        int iD = d();
        boolean z10 = (iD & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f128c.f116d;
        bVar.f106e = (iD & 64) != 0;
        if (z10) {
            bVar.f112k = g(iPow);
        } else {
            bVar.f112k = null;
        }
        this.f128c.f116d.f111j = this.f127b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f128c;
        cVar.f115c++;
        cVar.f117e.add(cVar.f116d);
    }

    private void f() {
        int iD = d();
        this.f129d = iD;
        if (iD <= 0) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                int i12 = this.f129d;
                if (i10 >= i12) {
                    return;
                }
                i11 = i12 - i10;
                this.f127b.get(this.f126a, i10, i11);
                i10 += i11;
            } catch (Exception e10) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i10 + " count: " + i11 + " blockSize: " + this.f129d, e10);
                }
                this.f128c.f114b = 1;
                return;
            }
        }
    }

    private int[] g(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f127b.get(bArr);
            iArr = new int[IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | (-16777216) | (bArr[i14] & 255);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.f128c.f114b = 1;
            return iArr;
        }
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i10) {
        boolean z10 = false;
        while (!z10 && !b() && this.f128c.f115c <= i10) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f128c.f116d = new b();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb2.append((char) this.f126a[i11]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f128c;
                if (cVar.f116d == null) {
                    cVar.f116d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f128c.f114b = 1;
            } else {
                z10 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f128c.f116d;
        int i10 = (iD & 28) >> 2;
        bVar.f108g = i10;
        if (i10 == 0) {
            bVar.f108g = 1;
        }
        bVar.f107f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f128c.f116d;
        bVar2.f110i = iN * 10;
        bVar2.f109h = d();
        d();
    }

    private void k() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) d());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f128c.f114b = 1;
            return;
        }
        l();
        if (!this.f128c.f120h || b()) {
            return;
        }
        c cVar = this.f128c;
        cVar.f113a = g(cVar.f121i);
        c cVar2 = this.f128c;
        cVar2.f124l = cVar2.f113a[cVar2.f122j];
    }

    private void l() {
        this.f128c.f118f = n();
        this.f128c.f119g = n();
        int iD = d();
        c cVar = this.f128c;
        cVar.f120h = (iD & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
        cVar.f121i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f128c.f122j = d();
        this.f128c.f123k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f126a;
            if (bArr[0] == 1) {
                this.f128c.f125m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f129d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f127b.getShort();
    }

    private void o() {
        this.f127b = null;
        Arrays.fill(this.f126a, (byte) 0);
        this.f128c = new c();
        this.f129d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f127b.position(Math.min(this.f127b.position() + iD, this.f127b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f127b = null;
        this.f128c = null;
    }

    public c c() {
        if (this.f127b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f128c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f128c;
            if (cVar.f115c < 0) {
                cVar.f114b = 1;
            }
        }
        return this.f128c;
    }

    public d p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f127b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f127b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
