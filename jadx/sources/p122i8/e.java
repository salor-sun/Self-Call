package p122i8;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import p094g8.b;
import p094g8.c;
import p094g8.d;
import p094g8.f;
import p094g8.g;

/* JADX INFO: loaded from: classes2.dex */
final class e implements p094g8.e, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f37724a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f37725b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JsonWriter f37726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f37727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f37728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f37729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f37730g;

    e(Writer writer, Map map, Map map2, d dVar, boolean z10) {
        this.f37726c = new JsonWriter(writer);
        this.f37727d = map;
        this.f37728e = map2;
        this.f37729f = dVar;
        this.f37730g = z10;
    }

    private boolean l(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e o(String str, Object obj) throws IOException {
        q();
        this.f37726c.name(str);
        if (obj != null) {
            return f(obj, false);
        }
        this.f37726c.nullValue();
        return this;
    }

    private e p(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        q();
        this.f37726c.name(str);
        return f(obj, false);
    }

    private void q() throws IOException {
        if (!this.f37725b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.f37724a;
        if (eVar != null) {
            eVar.q();
            this.f37724a.f37725b = false;
            this.f37724a = null;
            this.f37726c.endObject();
        }
    }

    @Override // p094g8.e
    public p094g8.e a(c cVar, long j10) {
        return h(cVar.b(), j10);
    }

    @Override // p094g8.e
    public p094g8.e c(c cVar, Object obj) {
        return i(cVar.b(), obj);
    }

    public e e(long j10) throws IOException {
        q();
        this.f37726c.value(j10);
        return this;
    }

    e f(Object obj, boolean z10) {
        if (z10 && l(obj)) {
            throw new b(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f37726c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f37726c.value((Number) obj);
            return this;
        }
        int i10 = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f37726c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(it.next(), false);
                }
                this.f37726c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f37726c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        i((String) key, entry.getValue());
                    } catch (ClassCastException e10) {
                        throw new b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                this.f37726c.endObject();
                return this;
            }
            d dVar = (d) this.f37727d.get(obj.getClass());
            if (dVar != null) {
                return n(dVar, obj, z10);
            }
            f fVar = (f) this.f37728e.get(obj.getClass());
            if (fVar != null) {
                fVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return n(this.f37729f, obj, z10);
            }
            b(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return k((byte[]) obj);
        }
        this.f37726c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i10 < length) {
                this.f37726c.value(iArr[i10]);
                i10++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i10 < length2) {
                e(jArr[i10]);
                i10++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i10 < length3) {
                this.f37726c.value(dArr[i10]);
                i10++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i10 < length4) {
                this.f37726c.value(zArr[i10]);
                i10++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                f(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                f(obj2, false);
            }
        }
        this.f37726c.endArray();
        return this;
    }

    @Override // p094g8.g
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public e b(String str) throws IOException {
        q();
        this.f37726c.value(str);
        return this;
    }

    public e h(String str, long j10) throws IOException {
        q();
        this.f37726c.name(str);
        return e(j10);
    }

    public e i(String str, Object obj) {
        return this.f37730g ? p(str, obj) : o(str, obj);
    }

    @Override // p094g8.g
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public e d(boolean z10) throws IOException {
        q();
        this.f37726c.value(z10);
        return this;
    }

    public e k(byte[] bArr) throws IOException {
        q();
        if (bArr == null) {
            this.f37726c.nullValue();
            return this;
        }
        this.f37726c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    void m() {
        q();
        this.f37726c.flush();
    }

    e n(d dVar, Object obj, boolean z10) throws IOException {
        if (!z10) {
            this.f37726c.beginObject();
        }
        dVar.a(obj, this);
        if (!z10) {
            this.f37726c.endObject();
        }
        return this;
    }
}
