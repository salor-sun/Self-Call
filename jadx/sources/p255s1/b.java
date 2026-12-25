package p255s1;

import android.text.Editable;
import androidx.emoji2.text.o;

/* JADX INFO: loaded from: classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f42781a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f42782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class f42783c;

    private b() {
        try {
            f42783c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f42782b == null) {
            synchronized (f42781a) {
                try {
                    if (f42782b == null) {
                        f42782b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f42782b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f42783c;
        return cls != null ? o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
