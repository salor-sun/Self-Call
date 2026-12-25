package p362za;

import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import Qa.e;
import Ra.b;
import Sa.m;
import android.content.ContentResolver;
import android.database.Cursor;
import android.os.Bundle;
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
public final class f implements p362za.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f46100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f46101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f46102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f46103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f46104e;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f46105u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ ContentResolver f46107w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String[] f46108x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ContentResolver contentResolver, String[] strArr, e eVar) {
            super(2, eVar);
            this.f46107w = contentResolver;
            this.f46108x = strArr;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return f.this.new a(this.f46107w, this.f46108x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws h {
            b.e();
            if (this.f46105u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            Cursor cursorQuery = this.f46107w.query(p278ta.a.a(), this.f46108x, f.this.d(), null);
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

    public f(List list, List list2, List list3, Integer num, Integer num2) {
        n.g(list, "clauses");
        n.g(list2, "args");
        n.g(list3, "sortDescriptors");
        this.f46100a = list;
        this.f46101b = list2;
        this.f46102c = list3;
        this.f46103d = num;
        this.f46104e = num2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle d() {
        String strE = e();
        String[] strArr = (String[]) this.f46101b.toArray(new String[0]);
        String strF = f();
        Bundle bundle = new Bundle();
        Integer num = this.f46103d;
        if (num != null) {
            bundle.putInt("android:query-arg-limit", num.intValue());
        }
        Integer num2 = this.f46104e;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            if (this.f46103d == null) {
                bundle.putInt("android:query-arg-limit", -1);
            }
            bundle.putInt("android:query-arg-offset", iIntValue);
        }
        if (strE != null) {
            bundle.putString("android:query-arg-sql-selection", strE);
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
        }
        if (strF != null) {
            bundle.putString("android:query-arg-sql-sort-order", strF);
        }
        return bundle;
    }

    private final String e() {
        if (this.f46100a.isEmpty()) {
            return null;
        }
        return AbstractC1199u.t0(this.f46100a, " AND ", null, null, 0, null, null, 62, null);
    }

    private final String f() {
        if (this.f46102c.isEmpty()) {
            return null;
        }
        return AbstractC1199u.t0(this.f46102c, ", ", null, null, 0, null, new Function1() { // from class: za.d
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return f.g((SortDescriptor) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence g(SortDescriptor sortDescriptor) {
        n.g(sortDescriptor, "it");
        return sortDescriptor.toMediaStoreQueryString();
    }

    @Override // p362za.a
    public Object a(String[] strArr, ContentResolver contentResolver, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(contentResolver, strArr, null), eVar);
    }
}
