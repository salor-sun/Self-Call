package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.compose.ui.platform.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1697h extends AbstractC1685b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f22417d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f22418e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static C1697h f22419f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BreakIterator f22420c;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1697h a(Locale locale) {
            if (C1697h.f22419f == null) {
                C1697h.f22419f = new C1697h(locale, null);
            }
            C1697h c1697h = C1697h.f22419f;
            p026bb.n.e(c1697h, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
            return c1697h;
        }

        private a() {
        }
    }

    public /* synthetic */ C1697h(Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(locale);
    }

    private final boolean i(int i10) {
        if (i10 <= 0 || !j(i10 - 1)) {
            return false;
        }
        return i10 == d().length() || !j(i10);
    }

    private final boolean j(int i10) {
        if (i10 < 0 || i10 >= d().length()) {
            return false;
        }
        return Character.isLetterOrDigit(d().codePointAt(i10));
    }

    private final boolean k(int i10) {
        if (j(i10)) {
            return i10 == 0 || !j(i10 - 1);
        }
        return false;
    }

    private final void l(Locale locale) {
        this.f22420c = BreakIterator.getWordInstance(locale);
    }

    @Override // androidx.compose.ui.platform.InterfaceC1695g
    public int[] a(int i10) {
        if (d().length() <= 0 || i10 >= d().length()) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        while (!j(i10) && !k(i10)) {
            BreakIterator breakIterator = this.f22420c;
            if (breakIterator == null) {
                p026bb.n.t("impl");
                breakIterator = null;
            }
            i10 = breakIterator.following(i10);
            if (i10 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.f22420c;
        if (breakIterator2 == null) {
            p026bb.n.t("impl");
            breakIterator2 = null;
        }
        int iFollowing = breakIterator2.following(i10);
        if (iFollowing == -1 || !i(iFollowing)) {
            return null;
        }
        return c(i10, iFollowing);
    }

    @Override // androidx.compose.ui.platform.InterfaceC1695g
    public int[] b(int i10) {
        int length = d().length();
        if (length <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > length) {
            i10 = length;
        }
        while (i10 > 0 && !j(i10 - 1) && !i(i10)) {
            BreakIterator breakIterator = this.f22420c;
            if (breakIterator == null) {
                p026bb.n.t("impl");
                breakIterator = null;
            }
            i10 = breakIterator.preceding(i10);
            if (i10 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.f22420c;
        if (breakIterator2 == null) {
            p026bb.n.t("impl");
            breakIterator2 = null;
        }
        int iPreceding = breakIterator2.preceding(i10);
        if (iPreceding == -1 || !k(iPreceding)) {
            return null;
        }
        return c(iPreceding, i10);
    }

    @Override // androidx.compose.ui.platform.AbstractC1685b
    public void e(String str) {
        super.e(str);
        BreakIterator breakIterator = this.f22420c;
        if (breakIterator == null) {
            p026bb.n.t("impl");
            breakIterator = null;
        }
        breakIterator.setText(str);
    }

    private C1697h(Locale locale) {
        l(locale);
    }
}
