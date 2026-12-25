package p136j8;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p094g8.b;
import p094g8.c;
import p094g8.d;
import p094g8.e;

/* JADX INFO: loaded from: classes2.dex */
final class f implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f38375f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f38376g = c.a("key").b(p136j8.a.b().c(1).a()).a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f38377h = c.a("value").b(p136j8.a.b().c(2).a()).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d f38378i = new d() { // from class: j8.e
        @Override // p094g8.d
        public final void a(Object obj, Object obj2) {
            f.b((Map.Entry) obj, (p094g8.e) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f38379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f38380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f38381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f38382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f38383e = new i(this);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f38384a;

        static {
            int[] iArr = new int[d.a.values().length];
            f38384a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38384a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38384a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f(OutputStream outputStream, Map map, Map map2, d dVar) {
        this.f38379a = outputStream;
        this.f38380b = map;
        this.f38381c = map2;
        this.f38382d = dVar;
    }

    public static /* synthetic */ void b(Map.Entry entry, e eVar) {
        eVar.c(f38376g, entry.getKey());
        eVar.c(f38377h, entry.getValue());
    }

    private static ByteBuffer l(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    private long m(d dVar, Object obj) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.f38379a;
            this.f38379a = bVar;
            try {
                dVar.a(obj, this);
                this.f38379a = outputStream;
                long jA = bVar.a();
                bVar.close();
                return jA;
            } catch (Throwable th) {
                this.f38379a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private f n(d dVar, c cVar, Object obj, boolean z10) throws IOException {
        long jM = m(dVar, obj);
        if (z10 && jM == 0) {
            return this;
        }
        s((r(cVar) << 3) | 2);
        t(jM);
        dVar.a(obj, this);
        return this;
    }

    private f o(p094g8.f fVar, c cVar, Object obj, boolean z10) {
        this.f38383e.c(cVar, z10);
        fVar.a(obj, this.f38383e);
        return this;
    }

    private static d q(c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new b("Field has no @Protobuf config");
    }

    private static int r(c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new b("Field has no @Protobuf config");
    }

    private void s(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f38379a.write((i10 & 127) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            i10 >>>= 7;
        }
        this.f38379a.write(i10 & 127);
    }

    private void t(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f38379a.write((((int) j10) & 127) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            j10 >>>= 7;
        }
        this.f38379a.write(((int) j10) & 127);
    }

    @Override // p094g8.e
    public e c(c cVar, Object obj) {
        return f(cVar, obj, true);
    }

    e d(c cVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return this;
        }
        s((r(cVar) << 3) | 1);
        this.f38379a.write(l(8).putDouble(d10).array());
        return this;
    }

    e e(c cVar, float f10, boolean z10) throws IOException {
        if (z10 && f10 == 0.0f) {
            return this;
        }
        s((r(cVar) << 3) | 5);
        this.f38379a.write(l(4).putFloat(f10).array());
        return this;
    }

    e f(c cVar, Object obj, boolean z10) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z10 || charSequence.length() != 0) {
                    s((r(cVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f38375f);
                    s(bytes.length);
                    this.f38379a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(cVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    n(f38378i, cVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return d(cVar, ((Double) obj).doubleValue(), z10);
                }
                if (obj instanceof Float) {
                    return e(cVar, ((Float) obj).floatValue(), z10);
                }
                if (obj instanceof Number) {
                    return j(cVar, ((Number) obj).longValue(), z10);
                }
                if (obj instanceof Boolean) {
                    return k(cVar, ((Boolean) obj).booleanValue(), z10);
                }
                if (!(obj instanceof byte[])) {
                    d dVar = (d) this.f38380b.get(obj.getClass());
                    if (dVar != null) {
                        return n(dVar, cVar, obj, z10);
                    }
                    p094g8.f fVar = (p094g8.f) this.f38381c.get(obj.getClass());
                    if (fVar != null) {
                        return o(fVar, cVar, obj, z10);
                    }
                    if (obj instanceof c) {
                        return g(cVar, ((c) obj).b());
                    }
                    return obj instanceof Enum ? g(cVar, ((Enum) obj).ordinal()) : n(this.f38382d, cVar, obj, z10);
                }
                byte[] bArr = (byte[]) obj;
                if (!z10 || bArr.length != 0) {
                    s((r(cVar) << 3) | 2);
                    s(bArr.length);
                    this.f38379a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public f g(c cVar, int i10) {
        return h(cVar, i10, true);
    }

    f h(c cVar, int i10, boolean z10) throws IOException {
        if (!z10 || i10 != 0) {
            d dVarQ = q(cVar);
            int i11 = a.f38384a[dVarQ.intEncoding().ordinal()];
            if (i11 == 1) {
                s(dVarQ.tag() << 3);
                s(i10);
                return this;
            }
            if (i11 == 2) {
                s(dVarQ.tag() << 3);
                s((i10 << 1) ^ (i10 >> 31));
                return this;
            }
            if (i11 == 3) {
                s((dVarQ.tag() << 3) | 5);
                this.f38379a.write(l(4).putInt(i10).array());
                return this;
            }
        }
        return this;
    }

    @Override // p094g8.e
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public f a(c cVar, long j10) {
        return j(cVar, j10, true);
    }

    f j(c cVar, long j10, boolean z10) throws IOException {
        if (!z10 || j10 != 0) {
            d dVarQ = q(cVar);
            int i10 = a.f38384a[dVarQ.intEncoding().ordinal()];
            if (i10 == 1) {
                s(dVarQ.tag() << 3);
                t(j10);
                return this;
            }
            if (i10 == 2) {
                s(dVarQ.tag() << 3);
                t((j10 >> 63) ^ (j10 << 1));
                return this;
            }
            if (i10 == 3) {
                s((dVarQ.tag() << 3) | 1);
                this.f38379a.write(l(8).putLong(j10).array());
                return this;
            }
        }
        return this;
    }

    f k(c cVar, boolean z10, boolean z11) {
        return h(cVar, z10 ? 1 : 0, z11);
    }

    f p(Object obj) {
        if (obj == null) {
            return this;
        }
        d dVar = (d) this.f38380b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new b("No encoder for " + obj.getClass());
    }
}
