package expo.modules.battery;

import Ma.D;
import T9.k;
import U9.j;
import U9.l;
import U9.s;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.PowerManager;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.battery.BatteryModule;
import expo.modules.kotlin.types.Enumerable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p039ca.C1967b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lexpo/modules/battery/BatteryModule;", "LW9/c;", "<init>", "()V", "Landroid/content/Context;", "context", "LMa/D;", "w", "(Landroid/content/Context;)V", "u", "LW9/e;", "d", "()LW9/e;", "", "Landroid/content/BroadcastReceiver;", "Ljava/util/List;", "broadcastReceivers", "s", "()Landroid/content/Context;", "", "t", "()Z", "isLowPowerModeEnabled", "BatteryState", "expo-battery_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class BatteryModule extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List broadcastReceivers = new ArrayList();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lexpo/modules/battery/BatteryModule$BatteryState;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "UNPLUGGED", "CHARGING", "FULL", "expo-battery_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
    public enum BatteryState implements Enumerable {
        UNKNOWN(0),
        UNPLUGGED(1),
        CHARGING(2),
        FULL(3);

        private static final /* synthetic */ EnumEntries $ENTRIES = Ta.a.a(values());
        private final int value;

        BatteryState(int i10) {
            this.value = i10;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public static final class a implements Function1 {
        public a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Intent intentRegisterReceiver = BatteryModule.this.s().getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            float f10 = -1.0f;
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
                int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
                if (intExtra != -1 && intExtra2 != -1) {
                    f10 = intExtra / intExtra2;
                }
            }
            return Float.valueOf(f10);
        }
    }

    public static final class b implements Function1 {
        public b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            Intent intentRegisterReceiver = BatteryModule.this.s().getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            return Integer.valueOf(intentRegisterReceiver == null ? BatteryState.UNKNOWN.getValue() : expo.modules.battery.b.a(intentRegisterReceiver.getIntExtra("status", -1)).getValue());
        }
    }

    public static final class c implements Function1 {
        public c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            return Boolean.valueOf(BatteryModule.this.t());
        }
    }

    public static final class d implements Function1 {
        public d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            n.g(objArr, "it");
            String packageName = BatteryModule.this.s().getApplicationContext().getPackageName();
            Object systemService = BatteryModule.this.s().getApplicationContext().getSystemService("power");
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            boolean z10 = false;
            if (powerManager != null && !powerManager.isIgnoringBatteryOptimizations(packageName)) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    public static final class e implements p012ab.a {
        @Override // p012ab.a
        public final Object invoke() {
            return Boolean.TRUE;
        }
    }

    public static final class f implements p012ab.a {
        public f() {
        }

        public final void a() {
            BatteryModule batteryModule = BatteryModule.this;
            batteryModule.w(batteryModule.s());
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class g implements p012ab.a {
        public g() {
        }

        public final void a() {
            BatteryModule batteryModule = BatteryModule.this;
            batteryModule.u(batteryModule.s());
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class h implements p012ab.a {
        public h() {
        }

        public final void a() {
            BatteryModule batteryModule = BatteryModule.this;
            batteryModule.u(batteryModule.s());
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class i implements p012ab.a {
        public i() {
        }

        public final void a() {
            BatteryModule batteryModule = BatteryModule.this;
            batteryModule.w(batteryModule.s());
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context s() throws k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean t() {
        Object systemService = s().getApplicationContext().getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        if (powerManager == null) {
            return false;
        }
        return powerManager.isPowerSaveMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(Context context) {
        synchronized (this.broadcastReceivers) {
            if (this.broadcastReceivers.isEmpty()) {
                D d10 = D.f10906a;
                final WeakReference weakReference = new WeakReference(this);
                Function2 function2 = new Function2() { // from class: X8.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object w(Object obj, Object obj2) {
                        return BatteryModule.v(weakReference, (String) obj, (Bundle) obj2);
                    }
                };
                expo.modules.battery.a aVar = new expo.modules.battery.a(function2);
                X8.c cVar = new X8.c(function2);
                X8.a aVar2 = new X8.a(function2);
                context.registerReceiver(aVar, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                context.registerReceiver(cVar, new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"));
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.BATTERY_LOW");
                intentFilter.addAction("android.intent.action.BATTERY_OKAY");
                context.registerReceiver(aVar2, intentFilter);
                synchronized (this.broadcastReceivers) {
                    List list = this.broadcastReceivers;
                    list.add(aVar);
                    list.add(aVar2);
                    list.add(cVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D v(WeakReference weakReference, String str, Bundle bundle) {
        n.g(str, "name");
        n.g(bundle, "body");
        try {
            BatteryModule batteryModule = (BatteryModule) weakReference.get();
            if (batteryModule != null) {
                batteryModule.i(str, bundle);
            }
        } catch (Throwable unused) {
        }
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(Context context) {
        synchronized (this.broadcastReceivers) {
            try {
                List list = this.broadcastReceivers;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    context.unregisterReceiver((BroadcastReceiver) it.next());
                }
                list.clear();
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // W9.c
    public W9.e d() {
        U9.a nVar;
        U9.a nVar2;
        U9.a nVar3;
        U9.a nVar4;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoBattery");
            X9.c cVar = new X9.c("isSupported");
            cVar.b(new e());
            dVar.o().put("isSupported", cVar);
            dVar.g("Expo.batteryLevelDidChange", "Expo.batteryStateDidChange", "Expo.powerModeDidChange");
            Map mapY = dVar.y();
            S9.f fVar = S9.f.MODULE_CREATE;
            mapY.put(fVar, new S9.a(fVar, new h()));
            Map mapY2 = dVar.y();
            S9.f fVar2 = S9.f.MODULE_DESTROY;
            mapY2.put(fVar2, new S9.a(fVar2, new i()));
            Map mapY3 = dVar.y();
            S9.f fVar3 = S9.f.ACTIVITY_ENTERS_FOREGROUND;
            mapY3.put(fVar3, new S9.a(fVar3, new g()));
            Map mapY4 = dVar.y();
            S9.f fVar4 = S9.f.ACTIVITY_ENTERS_BACKGROUND;
            mapY4.put(fVar4, new S9.a(fVar4, new f()));
            C1967b[] c1967bArr = new C1967b[0];
            a aVar = new a();
            Class cls = Integer.TYPE;
            boolean zC = n.c(Float.class, cls);
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zC) {
                nVar = new l("getBatteryLevelAsync", c1967bArr, aVar);
            } else if (n.c(Float.class, cls4)) {
                nVar = new U9.h("getBatteryLevelAsync", c1967bArr, aVar);
            } else if (n.c(Float.class, cls3)) {
                nVar = new U9.i("getBatteryLevelAsync", c1967bArr, aVar);
            } else if (n.c(Float.class, cls2)) {
                nVar = new j("getBatteryLevelAsync", c1967bArr, aVar);
            } else {
                nVar = n.c(Float.class, String.class) ? new U9.n("getBatteryLevelAsync", c1967bArr, aVar) : new s("getBatteryLevelAsync", c1967bArr, aVar);
            }
            dVar.n().put("getBatteryLevelAsync", nVar);
            C1967b[] c1967bArr2 = new C1967b[0];
            b bVar = new b();
            if (n.c(Integer.class, cls)) {
                nVar2 = new l("getBatteryStateAsync", c1967bArr2, bVar);
            } else if (n.c(Integer.class, cls4)) {
                nVar2 = new U9.h("getBatteryStateAsync", c1967bArr2, bVar);
            } else if (n.c(Integer.class, cls3)) {
                nVar2 = new U9.i("getBatteryStateAsync", c1967bArr2, bVar);
            } else if (n.c(Integer.class, cls2)) {
                nVar2 = new j("getBatteryStateAsync", c1967bArr2, bVar);
            } else {
                nVar2 = n.c(Integer.class, String.class) ? new U9.n("getBatteryStateAsync", c1967bArr2, bVar) : new s("getBatteryStateAsync", c1967bArr2, bVar);
            }
            dVar.n().put("getBatteryStateAsync", nVar2);
            C1967b[] c1967bArr3 = new C1967b[0];
            c cVar2 = new c();
            if (n.c(Boolean.class, cls)) {
                nVar3 = new l("isLowPowerModeEnabledAsync", c1967bArr3, cVar2);
            } else if (n.c(Boolean.class, cls4)) {
                nVar3 = new U9.h("isLowPowerModeEnabledAsync", c1967bArr3, cVar2);
            } else if (n.c(Boolean.class, cls3)) {
                nVar3 = new U9.i("isLowPowerModeEnabledAsync", c1967bArr3, cVar2);
            } else if (n.c(Boolean.class, cls2)) {
                nVar3 = new j("isLowPowerModeEnabledAsync", c1967bArr3, cVar2);
            } else {
                nVar3 = n.c(Boolean.class, String.class) ? new U9.n("isLowPowerModeEnabledAsync", c1967bArr3, cVar2) : new s("isLowPowerModeEnabledAsync", c1967bArr3, cVar2);
            }
            dVar.n().put("isLowPowerModeEnabledAsync", nVar3);
            C1967b[] c1967bArr4 = new C1967b[0];
            d dVar2 = new d();
            if (n.c(Boolean.class, cls)) {
                nVar4 = new l("isBatteryOptimizationEnabledAsync", c1967bArr4, dVar2);
            } else if (n.c(Boolean.class, cls4)) {
                nVar4 = new U9.h("isBatteryOptimizationEnabledAsync", c1967bArr4, dVar2);
            } else if (n.c(Boolean.class, cls3)) {
                nVar4 = new U9.i("isBatteryOptimizationEnabledAsync", c1967bArr4, dVar2);
            } else if (n.c(Boolean.class, cls2)) {
                nVar4 = new j("isBatteryOptimizationEnabledAsync", c1967bArr4, dVar2);
            } else {
                nVar4 = n.c(Boolean.class, String.class) ? new U9.n("isBatteryOptimizationEnabledAsync", c1967bArr4, dVar2) : new s("isBatteryOptimizationEnabledAsync", c1967bArr4, dVar2);
            }
            dVar.n().put("isBatteryOptimizationEnabledAsync", nVar4);
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
