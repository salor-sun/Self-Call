package p234q8;

import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import p150k8.d;
import p150k8.l;
import p150k8.q;
import p150k8.r;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
final class b extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final r f42032b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f42033a;

    class a implements r {
        a() {
        }

        @Override // p150k8.r
        public q c(d dVar, p248r8.a aVar) {
            a aVar2 = null;
            if (aVar.c() == Time.class) {
                return new b(aVar2);
            }
            return null;
        }
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    @Override // p150k8.q
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Time b(p262s8.a aVar) throws IOException {
        Time time;
        if (aVar.x0() == p262s8.b.NULL) {
            aVar.o0();
            return null;
        }
        String strR0 = aVar.r0();
        try {
            synchronized (this) {
                time = new Time(this.f42033a.parse(strR0).getTime());
            }
            return time;
        } catch (ParseException e10) {
            throw new l("Failed parsing '" + strR0 + "' as SQL Time; at path " + aVar.E(), e10);
        }
    }

    @Override // p150k8.q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, Time time) throws IOException {
        String str;
        if (time == null) {
            cVar.P();
            return;
        }
        synchronized (this) {
            str = this.f42033a.format((Date) time);
        }
        cVar.G0(str);
    }

    private b() {
        this.f42033a = new SimpleDateFormat("hh:mm:ss a");
    }
}
