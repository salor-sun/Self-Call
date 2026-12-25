package U0;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Iterable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList f17160q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Context f17161r;

    public interface a {
        Intent f();
    }

    private y(Context context) {
        this.f17161r = context;
    }

    public static y j(Context context) {
        return new y(context);
    }

    public y a(Intent intent) {
        this.f17160q.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y b(Activity activity) {
        Intent intentF = activity instanceof a ? ((a) activity).f() : null;
        if (intentF == null) {
            intentF = l.a(activity);
        }
        if (intentF != null) {
            ComponentName component = intentF.getComponent();
            if (component == null) {
                component = intentF.resolveActivity(this.f17161r.getPackageManager());
            }
            f(component);
            a(intentF);
        }
        return this;
    }

    public y f(ComponentName componentName) {
        int size = this.f17160q.size();
        try {
            Intent intentB = l.b(this.f17161r, componentName);
            while (intentB != null) {
                this.f17160q.add(size, intentB);
                intentB = l.b(this.f17161r, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f17160q.iterator();
    }

    public void n() {
        o(null);
    }

    public void o(Bundle bundle) {
        if (this.f17160q.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f17160q.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (V0.b.k(this.f17161r, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f17161r.startActivity(intent);
    }
}
