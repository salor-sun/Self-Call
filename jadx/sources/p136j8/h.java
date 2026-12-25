package p136j8;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import p094g8.d;
import p094g8.e;
import p108h8.b;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f38385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f38386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f38387c;

    public static final class a implements b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final d f38388d = new d() { // from class: j8.g
            @Override // p094g8.d
            public final void a(Object obj, Object obj2) {
                h.a.b(obj, (e) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f38389a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f38390b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f38391c = f38388d;

        public static /* synthetic */ void b(Object obj, e eVar) {
            throw new p094g8.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.f38389a), new HashMap(this.f38390b), this.f38391c);
        }

        public a d(p108h8.a aVar) {
            aVar.a(this);
            return this;
        }

        @Override // p108h8.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a a(Class cls, d dVar) {
            this.f38389a.put(cls, dVar);
            this.f38390b.remove(cls);
            return this;
        }
    }

    h(Map map, Map map2, d dVar) {
        this.f38385a = map;
        this.f38386b = map2;
        this.f38387c = dVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new f(outputStream, this.f38385a, this.f38386b, this.f38387c).p(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
