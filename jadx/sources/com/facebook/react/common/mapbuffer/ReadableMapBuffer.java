package com.facebook.react.common.mapbuffer;

import Ma.B;
import Na.F;
import com.facebook.jni.HybridClassBase;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p111hb.f;
import p308vc.C3086d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0002JKB\u0019\b\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0011J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010\u000bJ\u0017\u0010-\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010\u0011J\u0017\u0010.\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010'J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0011J\u0017\u00100\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010 J\u0017\u00101\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u0010*J\u0017\u00102\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u0010'J\u0017\u00103\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010\u000bJ\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u00020%2\b\u00107\u001a\u0004\u0018\u000106H\u0096\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020(H\u0016¢\u0006\u0004\b:\u0010;J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<H\u0096\u0002¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0014R$\u0010F\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00058\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bD\u0010\u0014\u001a\u0004\bE\u00105R\u0014\u0010H\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u00105¨\u0006L"}, d2 = {"Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "Lcom/facebook/jni/HybridClassBase;", "Lcom/facebook/react/common/mapbuffer/a;", "Ljava/nio/ByteBuffer;", "buffer", "", "offsetToMapBuffer", "<init>", "(Ljava/nio/ByteBuffer;I)V", "offset", "z", "(I)Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "LMa/D;", "L", "()V", "intKey", "B", "(I)I", "bucketIndex", "Lcom/facebook/react/common/mapbuffer/a$b;", "I", "(I)Lcom/facebook/react/common/mapbuffer/a$b;", "key", "expected", "G", "(ILcom/facebook/react/common/mapbuffer/a$b;)I", "bufferPosition", "LMa/B;", "Q", "(I)S", "", "J", "(I)D", "M", "", "N", "(I)J", "", "H", "(I)Z", "", "P", "(I)Ljava/lang/String;", "position", "O", "C", "e", "getInt", "getDouble", "getString", "getBoolean", "E", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "Lcom/facebook/react/common/mapbuffer/a$c;", "iterator", "()Ljava/util/Iterator;", "q", "Ljava/nio/ByteBuffer;", "r", "value", "s", "getCount", "count", "F", "offsetForDynamicData", "t", "b", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class ReadableMapBuffer extends HybridClassBase implements a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final a.b[] f29293u = a.b.values();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ByteBuffer buffer;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int offsetToMapBuffer;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int count;

    private final class b implements a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f29297a;

        public b(int i10) {
            this.f29297a = i10;
        }

        private final void g(a.b bVar) {
            a.b type = getType();
            if (bVar == type) {
                return;
            }
            throw new IllegalStateException(("Expected " + bVar + " for key: " + getKey() + " found " + type + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.a.c
        public double a() {
            g(a.b.DOUBLE);
            return ReadableMapBuffer.this.J(this.f29297a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.a.c
        public long b() {
            g(a.b.LONG);
            return ReadableMapBuffer.this.N(this.f29297a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.a.c
        public String c() {
            g(a.b.STRING);
            return ReadableMapBuffer.this.P(this.f29297a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.a.c
        public int d() {
            g(a.b.INT);
            return ReadableMapBuffer.this.M(this.f29297a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.a.c
        public a e() {
            g(a.b.MAP);
            return ReadableMapBuffer.this.O(this.f29297a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.a.c
        public boolean f() {
            g(a.b.BOOL);
            return ReadableMapBuffer.this.H(this.f29297a + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.a.c
        public int getKey() {
            return ReadableMapBuffer.this.Q(this.f29297a) & 65535;
        }

        @Override // com.facebook.react.common.mapbuffer.a.c
        public a.b getType() {
            return Q5.b.e() ? ReadableMapBuffer.f29293u[65535 & ReadableMapBuffer.this.Q(this.f29297a + 2)] : a.b.values()[65535 & ReadableMapBuffer.this.Q(this.f29297a + 2)];
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29299a;

        static {
            int[] iArr = new int[a.b.values().length];
            try {
                iArr[a.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.b.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.b.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.b.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.b.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[a.b.MAP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f29299a = iArr;
        }
    }

    public static final class d implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f29300q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f29301r;

        d() {
            this.f29301r = ReadableMapBuffer.this.getCount() - 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a.c next() {
            ReadableMapBuffer readableMapBuffer = ReadableMapBuffer.this;
            int i10 = this.f29300q;
            this.f29300q = i10 + 1;
            return readableMapBuffer.new b(readableMapBuffer.C(i10));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29300q <= this.f29301r;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private ReadableMapBuffer(ByteBuffer byteBuffer, int i10) {
        this.buffer = byteBuffer;
        this.offsetToMapBuffer = i10;
        L();
    }

    private final int B(int intKey) {
        f fVarA = a.f29310i.a();
        int iN = fVarA.n();
        if (intKey <= fVarA.o() && iN <= intKey) {
            short sF = B.f((short) intKey);
            int count = getCount() - 1;
            int i10 = 0;
            while (i10 <= count) {
                int i11 = (i10 + count) >>> 1;
                int iQ = Q(C(i11)) & 65535;
                int i12 = 65535 & sF;
                if (n.h(iQ, i12) < 0) {
                    i10 = i11 + 1;
                } else {
                    if (n.h(iQ, i12) <= 0) {
                        return i11;
                    }
                    count = i11 - 1;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int C(int bucketIndex) {
        return this.offsetToMapBuffer + 8 + (bucketIndex * 12);
    }

    private final int F() {
        return C(getCount());
    }

    private final int G(int key, a.b expected) {
        int iB = B(key);
        if (iB == -1) {
            throw new IllegalArgumentException(("Key not found: " + key).toString());
        }
        a.b bVarI = I(iB);
        if (bVarI == expected) {
            return C(iB) + 4;
        }
        throw new IllegalStateException(("Expected " + expected + " for key: " + key + ", found " + bVarI + " instead.").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H(int bufferPosition) {
        return M(bufferPosition) == 1;
    }

    private final a.b I(int bucketIndex) {
        int iQ = Q(C(bucketIndex) + 2) & 65535;
        return Q5.b.e() ? f29293u[iQ] : a.b.values()[iQ];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double J(int bufferPosition) {
        return this.buffer.getDouble(bufferPosition);
    }

    private final void L() {
        if (this.buffer.getShort() != 254) {
            this.buffer.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.count = Q(this.buffer.position()) & 65535;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int M(int bufferPosition) {
        return this.buffer.getInt(bufferPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long N(int bufferPosition) {
        return this.buffer.getLong(bufferPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReadableMapBuffer O(int position) {
        return z(F() + this.buffer.getInt(position) + 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String P(int bufferPosition) {
        int iF = F() + this.buffer.getInt(bufferPosition);
        int i10 = this.buffer.getInt(iF);
        byte[] bArr = new byte[i10];
        this.buffer.position(iF + 4);
        this.buffer.get(bArr, 0, i10);
        return new String(bArr, C3086d.f44783b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final short Q(int bufferPosition) {
        return B.f(this.buffer.getShort(bufferPosition));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence R(a.c cVar) {
        n.g(cVar, "entry");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cVar.getKey());
        sb2.append('=');
        switch (c.f29299a[cVar.getType().ordinal()]) {
            case 1:
                sb2.append(cVar.f());
                return sb2;
            case 2:
                sb2.append(cVar.d());
                return sb2;
            case 3:
                sb2.append(cVar.b());
                return sb2;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                sb2.append(cVar.a());
                return sb2;
            case 5:
                sb2.append('\"');
                sb2.append(cVar.c());
                sb2.append('\"');
                return sb2;
            case 6:
                sb2.append(cVar.e().toString());
                return sb2;
            default:
                throw new Ma.n();
        }
    }

    private final ReadableMapBuffer z(int offset) {
        ByteBuffer byteBufferDuplicate = this.buffer.duplicate();
        byteBufferDuplicate.position(offset);
        n.f(byteBufferDuplicate, "apply(...)");
        return new ReadableMapBuffer(byteBufferDuplicate, offset);
    }

    @Override // com.facebook.react.common.mapbuffer.a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public ReadableMapBuffer u(int key) {
        return O(G(key, a.b.MAP));
    }

    @Override // com.facebook.react.common.mapbuffer.a
    public boolean e(int key) {
        return B(key) != -1;
    }

    public boolean equals(Object other) {
        if (!(other instanceof ReadableMapBuffer)) {
            return false;
        }
        ByteBuffer byteBuffer = this.buffer;
        ByteBuffer byteBuffer2 = ((ReadableMapBuffer) other).buffer;
        if (byteBuffer == byteBuffer2) {
            return true;
        }
        byteBuffer.rewind();
        byteBuffer2.rewind();
        return n.c(byteBuffer, byteBuffer2);
    }

    @Override // com.facebook.react.common.mapbuffer.a
    public boolean getBoolean(int key) {
        return H(G(key, a.b.BOOL));
    }

    @Override // com.facebook.react.common.mapbuffer.a
    public int getCount() {
        return this.count;
    }

    @Override // com.facebook.react.common.mapbuffer.a
    public double getDouble(int key) {
        return J(G(key, a.b.DOUBLE));
    }

    @Override // com.facebook.react.common.mapbuffer.a
    public int getInt(int key) {
        return M(G(key, a.b.INT));
    }

    @Override // com.facebook.react.common.mapbuffer.a
    public String getString(int key) {
        return P(G(key, a.b.STRING));
    }

    public int hashCode() {
        this.buffer.rewind();
        return this.buffer.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new d();
    }

    public String toString() throws IOException {
        StringBuilder sb2 = new StringBuilder("{");
        F.q0(this, sb2, (124 & 2) != 0 ? ", " : null, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new Function1() { // from class: J5.a
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return ReadableMapBuffer.R((com.facebook.react.common.mapbuffer.a.c) obj);
            }
        });
        sb2.append('}');
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }
}
