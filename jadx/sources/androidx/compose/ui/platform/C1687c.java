package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.compose.ui.platform.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1687c extends AbstractC1685b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f22377d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f22378e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static C1687c f22379f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BreakIterator f22380c;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1687c a(Locale locale) {
            if (C1687c.f22379f == null) {
                C1687c.f22379f = new C1687c(locale, null);
            }
            C1687c c1687c = C1687c.f22379f;
            p026bb.n.e(c1687c, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
            return c1687c;
        }

        private a() {
        }
    }

    public /* synthetic */ C1687c(Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(locale);
    }

    private final void i(Locale locale) {
        this.f22380c = BreakIterator.getCharacterInstance(locale);
    }

    @Override // androidx.compose.ui.platform.InterfaceC1695g
    public int[] a(int i10) {
        int length = d().length();
        if (length <= 0 || i10 >= length) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        do {
            BreakIterator breakIterator = this.f22380c;
            if (breakIterator == null) {
                p026bb.n.t("impl");
                breakIterator = null;
            }
            if (breakIterator.isBoundary(i10)) {
                BreakIterator breakIterator2 = this.f22380c;
                if (breakIterator2 == null) {
                    p026bb.n.t("impl");
                    breakIterator2 = null;
                }
                int iFollowing = breakIterator2.following(i10);
                if (iFollowing == -1) {
                    return null;
                }
                return c(i10, iFollowing);
            }
            BreakIterator breakIterator3 = this.f22380c;
            if (breakIterator3 == null) {
                p026bb.n.t("impl");
                breakIterator3 = null;
            }
            i10 = breakIterator3.following(i10);
        } while (i10 != -1);
        return null;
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
        do {
            BreakIterator breakIterator = this.f22380c;
            if (breakIterator == null) {
                p026bb.n.t("impl");
                breakIterator = null;
            }
            if (breakIterator.isBoundary(i10)) {
                BreakIterator breakIterator2 = this.f22380c;
                if (breakIterator2 == null) {
                    p026bb.n.t("impl");
                    breakIterator2 = null;
                }
                int iPreceding = breakIterator2.preceding(i10);
                if (iPreceding == -1) {
                    return null;
                }
                return c(iPreceding, i10);
            }
            BreakIterator breakIterator3 = this.f22380c;
            if (breakIterator3 == null) {
                p026bb.n.t("impl");
                breakIterator3 = null;
            }
            i10 = breakIterator3.preceding(i10);
        } while (i10 != -1);
        return null;
    }

    @Override // androidx.compose.ui.platform.AbstractC1685b
    public void e(String str) {
        super.e(str);
        BreakIterator breakIterator = this.f22380c;
        if (breakIterator == null) {
            p026bb.n.t("impl");
            breakIterator = null;
        }
        breakIterator.setText(str);
    }

    private C1687c(Locale locale) {
        i(locale);
    }
}
