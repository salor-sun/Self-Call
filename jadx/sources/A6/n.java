package A6;

import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f172d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f175c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public n(int i10, int i11, i iVar) {
        p026bb.n.g(iVar, "what");
        this.f173a = i10;
        this.f174b = i11;
        this.f175c = iVar;
    }

    public final void a(SpannableStringBuilder spannableStringBuilder, int i10) {
        p026bb.n.g(spannableStringBuilder, "builder");
        if (i10 < 0) {
            throw new IllegalStateException("Check failed.");
        }
        int i11 = this.f173a == 0 ? 18 : 34;
        int i12 = 255 - i10;
        if (i12 < 0) {
            p146k4.a.I("SetSpanOperation", "Text tree size exceeded the limit, styling may become unpredictable");
        }
        spannableStringBuilder.setSpan(this.f175c, this.f173a, this.f174b, ((Math.max(i12, 0) << 16) & 16711680) | (i11 & (-16711681)));
    }
}
