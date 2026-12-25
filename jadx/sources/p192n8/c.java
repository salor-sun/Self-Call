package p192n8;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p150k8.d;
import p150k8.l;
import p150k8.q;
import p150k8.r;
import p178m8.e;
import p178m8.j;
import p262s8.b;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f39727b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f39728a;

    class a implements r {
        a() {
        }

        @Override // p150k8.r
        public q c(d dVar, p248r8.a aVar) {
            if (aVar.c() == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f39728a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (e.d()) {
            arrayList.add(j.c(2, 2));
        }
    }

    private Date e(p262s8.a aVar) throws IOException {
        String strR0 = aVar.r0();
        synchronized (this.f39728a) {
            try {
                Iterator it = this.f39728a.iterator();
                while (it.hasNext()) {
                    try {
                        return ((DateFormat) it.next()).parse(strR0);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return p206o8.a.c(strR0, new ParsePosition(0));
                } catch (ParseException e10) {
                    throw new l("Failed parsing '" + strR0 + "' as Date; at path " + aVar.E(), e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p150k8.q
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date b(p262s8.a aVar) throws IOException {
        if (aVar.x0() != b.NULL) {
            return e(aVar);
        }
        aVar.o0();
        return null;
    }

    @Override // p150k8.q
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(p262s8.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.P();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f39728a.get(0);
        synchronized (this.f39728a) {
            str = dateFormat.format(date);
        }
        cVar.G0(str);
    }
}
