package p234q8;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import p150k8.d;
import p150k8.l;
import p150k8.q;
import p150k8.r;
import p262s8.b;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
final class a extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final r f42030b = new C0558a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f42031a;

    /* JADX INFO: renamed from: q8.a$a, reason: collision with other inner class name */
    class C0558a implements r {
        C0558a() {
        }

        @Override // p150k8.r
        public q c(d dVar, p248r8.a aVar) {
            C0558a c0558a = null;
            if (aVar.c() == Date.class) {
                return new a(c0558a);
            }
            return null;
        }
    }

    /* synthetic */ a(C0558a c0558a) {
        this();
    }

    @Override // p150k8.q
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Date b(p262s8.a aVar) throws IOException {
        java.util.Date date;
        if (aVar.x0() == b.NULL) {
            aVar.o0();
            return null;
        }
        String strR0 = aVar.r0();
        try {
            synchronized (this) {
                date = this.f42031a.parse(strR0);
            }
            return new Date(date.getTime());
        } catch (ParseException e10) {
            throw new l("Failed parsing '" + strR0 + "' as SQL Date; at path " + aVar.E(), e10);
        }
    }

    @Override // p150k8.q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.P();
            return;
        }
        synchronized (this) {
            str = this.f42031a.format((java.util.Date) date);
        }
        cVar.G0(str);
    }

    private a() {
        this.f42031a = new SimpleDateFormat("MMM d, yyyy");
    }
}
