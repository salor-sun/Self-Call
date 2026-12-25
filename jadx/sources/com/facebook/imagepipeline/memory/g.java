package com.facebook.imagepipeline.memory;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p174m4.k;
import p245r5.v;
import p245r5.x;

/* JADX INFO: loaded from: classes.dex */
public final class g extends k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f28716q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private p188n4.a f28717r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f28718s;

    public static final class a extends RuntimeException {
        public a() {
            super("OutputStream no longer valid");
        }
    }

    public /* synthetic */ g(f fVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, (i11 & 2) != 0 ? fVar.D() : i10);
    }

    private final void b() {
        if (!p188n4.a.U(this.f28717r)) {
            throw new a();
        }
    }

    @Override // p174m4.k, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        p188n4.a.E(this.f28717r);
        this.f28717r = null;
        this.f28718s = -1;
        super.close();
    }

    public final void e(int i10) throws Throwable {
        b();
        p188n4.a aVar = this.f28717r;
        if (aVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        n.d(aVar);
        if (i10 <= ((v) aVar.M()).a()) {
            return;
        }
        Object obj = this.f28716q.get(i10);
        n.f(obj, "get(...)");
        v vVar = (v) obj;
        p188n4.a aVar2 = this.f28717r;
        if (aVar2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        n.d(aVar2);
        ((v) aVar2.M()).j(0, vVar, 0, this.f28718s);
        p188n4.a aVar3 = this.f28717r;
        n.d(aVar3);
        aVar3.close();
        this.f28717r = p188n4.a.a0(vVar, this.f28716q);
    }

    @Override // p174m4.k
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public x a() {
        b();
        p188n4.a aVar = this.f28717r;
        if (aVar != null) {
            return new x(aVar, this.f28718s);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // p174m4.k
    public int size() {
        return this.f28718s;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        write(new byte[]{(byte) i10});
    }

    public g(f fVar, int i10) {
        n.g(fVar, "pool");
        if (i10 > 0) {
            this.f28716q = fVar;
            this.f28718s = 0;
            this.f28717r = p188n4.a.a0(fVar.get(i10), fVar);
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws Throwable {
        n.g(bArr, "buffer");
        if (i10 >= 0 && i11 >= 0 && i10 + i11 <= bArr.length) {
            b();
            e(this.f28718s + i11);
            p188n4.a aVar = this.f28717r;
            if (aVar != null) {
                ((v) aVar.M()).e(this.f28718s, bArr, i10, i11);
                this.f28718s += i11;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i10 + "; regionLength=" + i11);
    }
}
