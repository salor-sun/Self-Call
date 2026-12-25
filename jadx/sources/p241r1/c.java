package p241r1;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f42294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f42295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f42298e = d.a();

    protected int a(int i10) {
        return i10 + this.f42295b.getInt(i10);
    }

    protected int b(int i10) {
        if (i10 < this.f42297d) {
            return this.f42295b.getShort(this.f42296c + i10);
        }
        return 0;
    }

    protected void c(int i10, ByteBuffer byteBuffer) {
        this.f42295b = byteBuffer;
        if (byteBuffer == null) {
            this.f42294a = 0;
            this.f42296c = 0;
            this.f42297d = 0;
        } else {
            this.f42294a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f42296c = i11;
            this.f42297d = this.f42295b.getShort(i11);
        }
    }

    protected int d(int i10) {
        int i11 = i10 + this.f42294a;
        return i11 + this.f42295b.getInt(i11) + 4;
    }

    protected int e(int i10) {
        int i11 = i10 + this.f42294a;
        return this.f42295b.getInt(i11 + this.f42295b.getInt(i11));
    }
}
