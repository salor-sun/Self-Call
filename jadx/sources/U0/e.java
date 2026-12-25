package U0;

import android.app.ActivityOptions;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    private static class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ActivityOptions f17053a;

        a(ActivityOptions activityOptions) {
            this.f17053a = activityOptions;
        }

        @Override // U0.e
        public e b(int i10) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34) {
                this.f17053a.setPendingIntentBackgroundActivityStartMode(i10);
                return this;
            }
            if (i11 >= 33) {
                this.f17053a.setPendingIntentBackgroundActivityLaunchAllowed(i10 != 2);
            }
            return this;
        }

        @Override // U0.e
        public Bundle c() {
            return this.f17053a.toBundle();
        }
    }

    protected e() {
    }

    public static e a() {
        return new a(ActivityOptions.makeBasic());
    }

    public abstract e b(int i10);

    public abstract Bundle c();
}
