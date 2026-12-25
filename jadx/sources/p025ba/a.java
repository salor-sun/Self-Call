package p025ba;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements j, e, i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final JavaScriptTypedArray f27301q;

    public a(JavaScriptTypedArray javaScriptTypedArray) {
        n.g(javaScriptTypedArray, "rawArray");
        this.f27301q = javaScriptTypedArray;
    }

    @Override // p025ba.i
    public JavaScriptTypedArray a() {
        return this.f27301q;
    }

    @Override // p025ba.j
    public int b() {
        return this.f27301q.b();
    }

    @Override // p025ba.j
    public int getLength() {
        return this.f27301q.getLength();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return e.a.a(this);
    }

    @Override // p025ba.j
    public int n() {
        return this.f27301q.n();
    }

    @Override // p025ba.e
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long get(int i10) {
        if (i10 < 0 || i10 >= getLength()) {
            throw new IndexOutOfBoundsException();
        }
        return Long.valueOf(p(i10 * 8));
    }

    public long p(int i10) {
        return this.f27301q.read8Byte(i10);
    }

    @Override // p025ba.j
    public ByteBuffer toDirectBuffer() {
        return this.f27301q.toDirectBuffer();
    }

    @Override // p025ba.j
    public void write(byte[] bArr, int i10, int i11) {
        n.g(bArr, "buffer");
        this.f27301q.write(bArr, i10, i11);
    }
}
