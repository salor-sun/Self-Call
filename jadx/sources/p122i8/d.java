package p122i8;

import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import p094g8.e;
import p094g8.f;
import p094g8.g;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements p108h8.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p094g8.d f37714e = new p094g8.d() { // from class: i8.a
        @Override // p094g8.d
        public final void a(Object obj, Object obj2) {
            d.c(obj, (e) obj2);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f37715f = new f() { // from class: i8.b
        @Override // p094g8.f
        public final void a(Object obj, Object obj2) {
            ((g) obj2).b((String) obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f37716g = new f() { // from class: i8.c
        @Override // p094g8.f
        public final void a(Object obj, Object obj2) {
            ((g) obj2).d(((Boolean) obj).booleanValue());
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f37717h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f37718a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f37719b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p094g8.d f37720c = f37714e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f37721d = false;

    class a implements p094g8.a {
        a() {
        }

        @Override // p094g8.a
        public void a(Object obj, Writer writer) {
            e eVar = new e(writer, d.this.f37718a, d.this.f37719b, d.this.f37720c, d.this.f37721d);
            eVar.f(obj, false);
            eVar.m();
        }
    }

    private static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f37723a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f37723a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // p094g8.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, g gVar) {
            gVar.b(f37723a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        m(String.class, f37715f);
        m(Boolean.class, f37716g);
        m(Date.class, f37717h);
    }

    public static /* synthetic */ void c(Object obj, e eVar) {
        throw new p094g8.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public p094g8.a i() {
        return new a();
    }

    public d j(p108h8.a aVar) {
        aVar.a(this);
        return this;
    }

    public d k(boolean z10) {
        this.f37721d = z10;
        return this;
    }

    @Override // p108h8.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public d a(Class cls, p094g8.d dVar) {
        this.f37718a.put(cls, dVar);
        this.f37719b.remove(cls);
        return this;
    }

    public d m(Class cls, f fVar) {
        this.f37719b.put(cls, fVar);
        this.f37718a.remove(cls);
        return this;
    }
}
