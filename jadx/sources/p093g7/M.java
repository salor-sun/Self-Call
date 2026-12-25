package p093g7;

import Y6.h;
import Y6.i;
import Y6.o;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Provider;
import p022b7.e;
import p022b7.f;

/* JADX INFO: loaded from: classes2.dex */
public class M implements InterfaceC2420d, p107h7.b, InterfaceC2419c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final W6.b f35870v = W6.b.b("proto");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final U f35871q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p121i7.a f35872r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p121i7.a f35873s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final AbstractC2421e f35874t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Provider f35875u;

    interface b {
        Object apply(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f35876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f35877b;

        private c(String str, String str2) {
            this.f35876a = str;
            this.f35877b = str2;
        }
    }

    interface d {
        Object a();
    }

    M(p121i7.a aVar, p121i7.a aVar2, AbstractC2421e abstractC2421e, U u10, Provider provider) {
        this.f35871q = u10;
        this.f35872r = aVar;
        this.f35873s = aVar2;
        this.f35874t = abstractC2421e;
        this.f35875u = provider;
    }

    public static /* synthetic */ Object B(M m10, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            m10.a(cursor.getInt(0), b7.c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ p022b7.a B0(final M m10, String str, final Map map, final p022b7.a.C0365a c0365a, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        return (p022b7.a) n1(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: g7.A
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.T(this.f35854a, map, c0365a, (Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Object E(final M m10, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        n1(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: g7.u
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.u(this.f35928a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Long G0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ Boolean J(M m10, o oVar, SQLiteDatabase sQLiteDatabase) {
        Long lB1 = m10.b1(sQLiteDatabase, oVar);
        return lB1 == null ? Boolean.FALSE : (Boolean) n1(m10.W0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB1.toString()}), new b() { // from class: g7.t
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    public static /* synthetic */ Object M(long j10, o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(p135j7.a.a(oVar.d()))}) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(p135j7.a.a(oVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ f M0(final long j10, SQLiteDatabase sQLiteDatabase) {
        return (f) n1(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: g7.D
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.m(j10, (Cursor) obj);
            }
        });
    }

    private b7.c.b N0(int i10) {
        b7.c.b bVar = b7.c.b.REASON_UNKNOWN;
        if (i10 == bVar.b()) {
            return bVar;
        }
        b7.c.b bVar2 = b7.c.b.MESSAGE_TOO_OLD;
        if (i10 == bVar2.b()) {
            return bVar2;
        }
        b7.c.b bVar3 = b7.c.b.CACHE_FULL;
        if (i10 == bVar3.b()) {
            return bVar3;
        }
        b7.c.b bVar4 = b7.c.b.PAYLOAD_TOO_BIG;
        if (i10 == bVar4.b()) {
            return bVar4;
        }
        b7.c.b bVar5 = b7.c.b.MAX_RETRIES_REACHED;
        if (i10 == bVar5.b()) {
            return bVar5;
        }
        b7.c.b bVar6 = b7.c.b.INVALID_PAYLOD;
        if (i10 == bVar6.b()) {
            return bVar6;
        }
        b7.c.b bVar7 = b7.c.b.SERVER_ERROR;
        if (i10 == bVar7.b()) {
            return bVar7;
        }
        p036c7.a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return bVar;
    }

    public static /* synthetic */ byte[] P(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            byte[] bArr2 = (byte[]) arrayList.get(i10);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    private void Q0(final SQLiteDatabase sQLiteDatabase) {
        k1(new d() { // from class: g7.l
            @Override // g7.M.d
            public final Object a() {
                return M.Y(sQLiteDatabase);
            }
        }, new b() { // from class: g7.w
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.b0((Throwable) obj);
            }
        });
    }

    private long R0(SQLiteDatabase sQLiteDatabase, o oVar) {
        Long lB1 = b1(sQLiteDatabase, oVar);
        if (lB1 != null) {
            return lB1.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(p135j7.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public static /* synthetic */ List S(SQLiteDatabase sQLiteDatabase) {
        return (List) n1(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: g7.q
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.s((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ p022b7.a T(M m10, Map map, p022b7.a.C0365a c0365a, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            b7.c.b bVarN0 = m10.N0(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(p022b7.c.c().c(bVarN0).b(j10).a());
        }
        m10.i1(c0365a, map);
        c0365a.e(m10.a1());
        c0365a.d(m10.X0());
        c0365a.c((String) m10.f35875u.get());
        return c0365a.b();
    }

    public static /* synthetic */ Long W(M m10, i iVar, o oVar, SQLiteDatabase sQLiteDatabase) {
        if (m10.d1()) {
            m10.a(1L, b7.c.b.CACHE_FULL, iVar.j());
            return -1L;
        }
        long jR0 = m10.R0(sQLiteDatabase, oVar);
        int iE = m10.f35874t.e();
        byte[] bArrA = iVar.e().a();
        boolean z10 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jR0));
        contentValues.put("transport_name", iVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.k()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z10));
        contentValues.put("payload", z10 ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z10) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i10 = 1; i10 <= iCeil; i10++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i10 - 1) * iE, Math.min(i10 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : iVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    private p022b7.b X0() {
        return p022b7.b.b().b(e.c().b(V0()).c(AbstractC2421e.f35909a.f()).a()).a();
    }

    public static /* synthetic */ Object Y(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    private long Y0() {
        return W0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long Z0() {
        return W0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public static /* synthetic */ Long a0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    private f a1() {
        final long jA = this.f35872r.a();
        return (f) c1(new b() { // from class: g7.C
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.M0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    public static /* synthetic */ Object b0(Throwable th) {
        throw new p107h7.a("Timed out while trying to acquire the lock.", th);
    }

    private Long b1(SQLiteDatabase sQLiteDatabase, o oVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(p135j7.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) n1(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: g7.x
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.a0((Cursor) obj);
            }
        });
    }

    private boolean d1() {
        return Y0() * Z0() >= this.f35874t.f();
    }

    private List e1(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC2427k abstractC2427k = (AbstractC2427k) listIterator.next();
            if (map.containsKey(Long.valueOf(abstractC2427k.c()))) {
                i.a aVarL = abstractC2427k.b().l();
                for (c cVar : (Set) map.get(Long.valueOf(abstractC2427k.c()))) {
                    aVarL.c(cVar.f35876a, cVar.f35877b);
                }
                listIterator.set(AbstractC2427k.a(abstractC2427k.c(), abstractC2427k.d(), aVarL.d()));
            }
        }
        return list;
    }

    private List f1(SQLiteDatabase sQLiteDatabase, final o oVar, int i10) {
        final ArrayList arrayList = new ArrayList();
        Long lB1 = b1(sQLiteDatabase, oVar);
        if (lB1 == null) {
            return arrayList;
        }
        n1(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lB1.toString()}, null, null, null, String.valueOf(i10)), new b() { // from class: g7.v
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.v0(this.f35929a, arrayList, oVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map g1(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(((AbstractC2427k) list.get(i10)).c());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        n1(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new b() { // from class: g7.z
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.p0(map, (Cursor) obj);
            }
        });
        return map;
    }

    private static byte[] h1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void i1(p022b7.a.C0365a c0365a, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c0365a.a(p022b7.d.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }

    private byte[] j1(long j10) {
        return (byte[]) n1(W0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new b() { // from class: g7.B
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.P((Cursor) obj);
            }
        });
    }

    private Object k1(d dVar, b bVar) {
        long jA = this.f35873s.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f35873s.a() >= ((long) this.f35874t.b()) + jA) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static W6.b l1(String str) {
        return str == null ? f35870v : W6.b.b(str);
    }

    public static /* synthetic */ f m(long j10, Cursor cursor) {
        cursor.moveToNext();
        return f.c().c(cursor.getLong(0)).b(j10).a();
    }

    private static String m1(Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(((AbstractC2427k) it.next()).c());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    static Object n1(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ List o(M m10, o oVar, SQLiteDatabase sQLiteDatabase) {
        List listF1 = m10.f1(sQLiteDatabase, oVar, m10.f35874t.d());
        for (W6.d dVar : W6.d.values()) {
            if (dVar != oVar.d()) {
                int iD = m10.f35874t.d() - listF1.size();
                if (iD <= 0) {
                    break;
                }
                listF1.addAll(m10.f1(sQLiteDatabase, oVar.f(dVar), iD));
            }
        }
        return m10.e1(listF1, m10.g1(sQLiteDatabase, listF1));
    }

    public static /* synthetic */ Object o0(String str, b7.c.b bVar, long j10, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) n1(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.b())}), new b() { // from class: g7.y
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.b())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(bVar.b()));
        contentValues.put("events_dropped_count", Long.valueOf(j10));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    public static /* synthetic */ Object p0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j10 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j10));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j10), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ Integer r0(final M m10, long j10, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        String[] strArr = {String.valueOf(j10)};
        n1(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: g7.r
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.B(this.f35923a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ List s(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(o.a().b(cursor.getString(1)).d(p135j7.a.b(cursor.getInt(2))).c(h1(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ Object u(M m10, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            m10.a(cursor.getInt(0), b7.c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object v0(M m10, List list, o oVar, Cursor cursor) {
        m10.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            i.a aVarK = i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            if (z10) {
                aVarK.h(new h(l1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarK.h(new h(l1(cursor.getString(4)), m10.j1(j10)));
            }
            if (!cursor.isNull(6)) {
                aVarK.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(AbstractC2427k.a(j10, oVar, aVarK.d()));
        }
        return null;
    }

    public static /* synthetic */ Object x0(M m10, SQLiteDatabase sQLiteDatabase) {
        m10.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m10.f35872r.a()).execute();
        return null;
    }

    public static /* synthetic */ SQLiteDatabase z(Throwable th) {
        throw new p107h7.a("Timed out while trying to open db.", th);
    }

    @Override // p093g7.InterfaceC2420d
    public Iterable D() {
        return (Iterable) c1(new b() { // from class: g7.H
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.S((SQLiteDatabase) obj);
            }
        });
    }

    @Override // p093g7.InterfaceC2420d
    public boolean O0(final o oVar) {
        return ((Boolean) c1(new b() { // from class: g7.m
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.J(this.f35915a, oVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    long V0() {
        return Y0() * Z0();
    }

    SQLiteDatabase W0() {
        final U u10 = this.f35871q;
        Objects.requireNonNull(u10);
        return (SQLiteDatabase) k1(new d() { // from class: g7.E
            @Override // g7.M.d
            public final Object a() {
                return u10.getWritableDatabase();
            }
        }, new b() { // from class: g7.F
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.z((Throwable) obj);
            }
        });
    }

    @Override // p093g7.InterfaceC2419c
    public void a(final long j10, final b7.c.b bVar, final String str) {
        c1(new b() { // from class: g7.p
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.o0(str, bVar, j10, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p093g7.InterfaceC2419c
    public void b() {
        c1(new b() { // from class: g7.o
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.x0(this.f35919a, (SQLiteDatabase) obj);
            }
        });
    }

    Object c1(b bVar) {
        SQLiteDatabase sQLiteDatabaseW0 = W0();
        sQLiteDatabaseW0.beginTransaction();
        try {
            Object objApply = bVar.apply(sQLiteDatabaseW0);
            sQLiteDatabaseW0.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseW0.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f35871q.close();
    }

    @Override // p093g7.InterfaceC2420d
    public int d() {
        final long jA = this.f35872r.a() - this.f35874t.c();
        return ((Integer) c1(new b() { // from class: g7.G
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.r0(this.f35860a, jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // p107h7.b
    public Object e(h7.b.a aVar) {
        SQLiteDatabase sQLiteDatabaseW0 = W0();
        Q0(sQLiteDatabaseW0);
        try {
            Object objA = aVar.a();
            sQLiteDatabaseW0.setTransactionSuccessful();
            return objA;
        } finally {
            sQLiteDatabaseW0.endTransaction();
        }
    }

    @Override // p093g7.InterfaceC2420d
    public AbstractC2427k e0(final o oVar, final i iVar) {
        p036c7.a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oVar.d(), iVar.j(), oVar.b());
        long jLongValue = ((Long) c1(new b() { // from class: g7.L
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.W(this.f35867a, iVar, oVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC2427k.a(jLongValue, oVar, iVar);
    }

    @Override // p093g7.InterfaceC2420d
    public void f0(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m1(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            c1(new b() { // from class: g7.J
                @Override // g7.M.b
                public final Object apply(Object obj) {
                    return M.E(this.f35862a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // p093g7.InterfaceC2419c
    public p022b7.a j() {
        final p022b7.a.C0365a c0365aE = p022b7.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (p022b7.a) c1(new b() { // from class: g7.s
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.B0(this.f35924a, str, map, c0365aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p093g7.InterfaceC2420d
    public Iterable q0(final o oVar) {
        return (Iterable) c1(new b() { // from class: g7.K
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.o(this.f35865a, oVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p093g7.InterfaceC2420d
    public void t(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            W0().compileStatement("DELETE FROM events WHERE _id in " + m1(iterable)).execute();
        }
    }

    @Override // p093g7.InterfaceC2420d
    public long v(o oVar) {
        return ((Long) n1(W0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(p135j7.a.a(oVar.d()))}), new b() { // from class: g7.I
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.G0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // p093g7.InterfaceC2420d
    public void w(final o oVar, final long j10) {
        c1(new b() { // from class: g7.n
            @Override // g7.M.b
            public final Object apply(Object obj) {
                return M.M(j10, oVar, (SQLiteDatabase) obj);
            }
        });
    }
}
