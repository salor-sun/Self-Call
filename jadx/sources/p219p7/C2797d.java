package p219p7;

import android.accounts.Account;
import android.support.v4.media.session.b;
import android.view.View;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p225q.C2857b;

/* JADX INFO: renamed from: p7.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2797d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Account f41269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f41270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f41271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f41272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f41273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f41274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f41275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f41276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p345y7.a f41277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f41278j;

    /* JADX INFO: renamed from: p7.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f41279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C2857b f41280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f41281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f41282d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p345y7.a f41283e = p345y7.a.f45741j;

        public C2797d a() {
            return new C2797d(this.f41279a, this.f41280b, null, 0, null, this.f41281c, this.f41282d, this.f41283e, false);
        }

        public a b(String str) {
            this.f41281c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f41280b == null) {
                this.f41280b = new C2857b();
            }
            this.f41280b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f41279a = account;
            return this;
        }

        public final a e(String str) {
            this.f41282d = str;
            return this;
        }
    }

    public C2797d(Account account, Set set, Map map, int i10, View view, String str, String str2, p345y7.a aVar, boolean z10) {
        this.f41269a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f41270b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f41272d = map;
        this.f41274f = view;
        this.f41273e = i10;
        this.f41275g = str;
        this.f41276h = str2;
        this.f41277i = aVar == null ? p345y7.a.f45741j : aVar;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            b.a(it.next());
            throw null;
        }
        this.f41271c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f41269a;
    }

    public Account b() {
        Account account = this.f41269a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set c() {
        return this.f41271c;
    }

    public String d() {
        return this.f41275g;
    }

    public Set e() {
        return this.f41270b;
    }

    public final p345y7.a f() {
        return this.f41277i;
    }

    public final Integer g() {
        return this.f41278j;
    }

    public final String h() {
        return this.f41276h;
    }

    public final void i(Integer num) {
        this.f41278j = num;
    }
}
