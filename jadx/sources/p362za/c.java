package p362za;

import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import Qa.e;
import Ra.b;
import Sa.m;
import android.content.ContentResolver;
import android.database.Cursor;
import expo.modules.medialibrary.next.records.SortDescriptor;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p250ra.h;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements p362za.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f46091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f46092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f46093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f46094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f46095e;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f46096u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ ContentResolver f46098w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String[] f46099x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ContentResolver contentResolver, String[] strArr, e eVar) {
            super(2, eVar);
            this.f46098w = contentResolver;
            this.f46099x = strArr;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return c.this.new a(this.f46098w, this.f46099x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws h {
            b.e();
            if (this.f46096u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            String strJ = c.this.j();
            String strK = c.this.k();
            Cursor cursorQuery = this.f46098w.query(p278ta.a.a(), this.f46099x, strJ, (String[]) c.this.f46092b.toArray(new String[0]), strK);
            if (cursorQuery != null) {
                return cursorQuery;
            }
            throw new h("Cursor is null", null, 2, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public c(List list, List list2, List list3, Integer num, Integer num2) {
        n.g(list, "clauses");
        n.g(list2, "args");
        n.g(list3, "sortDescriptors");
        this.f46091a = list;
        this.f46092b = list2;
        this.f46093c = list3;
        this.f46094d = num;
        this.f46095e = num2;
    }

    private final String f(String str) {
        if (this.f46094d != null) {
            return l(str) + " LIMIT " + this.f46094d;
        }
        if (this.f46095e == null) {
            return str == null ? "" : str;
        }
        return l(str) + " LIMIT -1";
    }

    private final String g(String str) {
        Integer num = this.f46095e;
        if (num == null) {
            return str;
        }
        return str + " OFFSET " + num;
    }

    private final String h() {
        if (this.f46093c.isEmpty()) {
            return null;
        }
        return AbstractC1199u.t0(this.f46093c, ", ", null, null, 0, null, new Function1() { // from class: za.b
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return c.i((SortDescriptor) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i(SortDescriptor sortDescriptor) {
        n.g(sortDescriptor, "it");
        return sortDescriptor.toMediaStoreQueryString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String j() {
        return AbstractC1199u.t0(this.f46091a, " AND ", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String k() {
        return g(f(h()));
    }

    private final String l(String str) {
        return str == null ? "_id" : str;
    }

    @Override // p362za.a
    public Object a(String[] strArr, ContentResolver contentResolver, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(contentResolver, strArr, null), eVar);
    }
}
