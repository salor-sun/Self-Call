package A6;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.style.ReplacementSpan;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends ReplacementSpan implements i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f180q = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Spannable spannable, TextView textView) {
            p026bb.n.g(spannable, "spannable");
            Object[] spans = spannable.getSpans(0, spannable.length(), p.class);
            p026bb.n.f(spans, "getSpans(...)");
            for (Object obj : spans) {
                p pVar = (p) obj;
                pVar.c();
                pVar.g(textView);
            }
        }

        private a() {
        }
    }

    public abstract Drawable a();

    public abstract int b();

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public abstract void g(TextView textView);
}
