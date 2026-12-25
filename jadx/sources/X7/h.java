package X7;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f18607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f18608b = new Handler(Looper.getMainLooper());

    h(m mVar) {
        this.f18607a = mVar;
    }

    @Override // X7.c
    public final A7.f a() {
        return this.f18607a.a();
    }

    @Override // X7.c
    public final A7.f b(Activity activity, b bVar) {
        if (bVar.b()) {
            return A7.i.b(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", bVar.a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        A7.g gVar = new A7.g();
        intent.putExtra("result_receiver", new g(this, this.f18608b, gVar));
        activity.startActivity(intent);
        return gVar.a();
    }
}
