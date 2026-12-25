package p067e9;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public interface i {
    default boolean e() {
        return false;
    }

    default boolean onNewIntent(Intent intent) {
        return false;
    }

    default void b(Activity activity) {
    }

    default void c(Activity activity) {
    }

    default void d(Activity activity) {
    }

    default void f(Activity activity) {
    }

    default void onUserLeaveHint(Activity activity) {
    }

    default void a(Activity activity, Bundle bundle) {
    }
}
