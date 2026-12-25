.class public final Lexpo/modules/battery/BatteryModule;
.super LW9/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/battery/BatteryModule$BatteryState;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001a\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "Lexpo/modules/battery/BatteryModule;",
        "LW9/c;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "LMa/D;",
        "w",
        "(Landroid/content/Context;)V",
        "u",
        "LW9/e;",
        "d",
        "()LW9/e;",
        "",
        "Landroid/content/BroadcastReceiver;",
        "Ljava/util/List;",
        "broadcastReceivers",
        "s",
        "()Landroid/content/Context;",
        "",
        "t",
        "()Z",
        "isLowPowerModeEnabled",
        "BatteryState",
        "expo-battery_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final d:Ljava/util/List;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LW9/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lexpo/modules/battery/BatteryModule;->d:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic n(Ljava/lang/ref/WeakReference;Ljava/lang/String;Landroid/os/Bundle;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lexpo/modules/battery/BatteryModule;->v(Ljava/lang/ref/WeakReference;Ljava/lang/String;Landroid/os/Bundle;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic o(Lexpo/modules/battery/BatteryModule;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, Lexpo/modules/battery/BatteryModule;->s()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic p(Lexpo/modules/battery/BatteryModule;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lexpo/modules/battery/BatteryModule;->t()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic q(Lexpo/modules/battery/BatteryModule;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lexpo/modules/battery/BatteryModule;->u(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic r(Lexpo/modules/battery/BatteryModule;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lexpo/modules/battery/BatteryModule;->w(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final s()Landroid/content/Context;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW9/c;->a()LL9/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LL9/c;->y()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, LT9/k;

    .line 13
    .line 14
    invoke-direct {v0}, LT9/k;-><init>()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method private final t()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lexpo/modules/battery/BatteryModule;->s()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "power"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v1, v0, Landroid/os/PowerManager;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v0, Landroid/os/PowerManager;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    if-nez v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    return v0

    .line 27
    :cond_1
    invoke-virtual {v0}, Landroid/os/PowerManager;->isPowerSaveMode()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    return v0
.end method

.method private final u(Landroid/content/Context;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lexpo/modules/battery/BatteryModule;->d:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lexpo/modules/battery/BatteryModule;->d:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :cond_0
    :try_start_1
    sget-object v1, LMa/D;->a:LMa/D;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 15
    .line 16
    monitor-exit v0

    .line 17
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, LX8/b;

    .line 23
    .line 24
    invoke-direct {v1, v0}, LX8/b;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Lexpo/modules/battery/a;

    .line 28
    .line 29
    invoke-direct {v0, v1}, Lexpo/modules/battery/a;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 30
    .line 31
    .line 32
    new-instance v2, LX8/c;

    .line 33
    .line 34
    invoke-direct {v2, v1}, LX8/c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 35
    .line 36
    .line 37
    new-instance v3, LX8/a;

    .line 38
    .line 39
    invoke-direct {v3, v1}, LX8/a;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 40
    .line 41
    .line 42
    new-instance v1, Landroid/content/IntentFilter;

    .line 43
    .line 44
    const-string v4, "android.intent.action.BATTERY_CHANGED"

    .line 45
    .line 46
    invoke-direct {v1, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    new-instance v1, Landroid/content/IntentFilter;

    .line 53
    .line 54
    const-string v4, "android.os.action.POWER_SAVE_MODE_CHANGED"

    .line 55
    .line 56
    invoke-direct {v1, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v2, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 60
    .line 61
    .line 62
    new-instance v1, Landroid/content/IntentFilter;

    .line 63
    .line 64
    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v4, "android.intent.action.BATTERY_LOW"

    .line 68
    .line 69
    invoke-virtual {v1, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string v4, "android.intent.action.BATTERY_OKAY"

    .line 73
    .line 74
    invoke-virtual {v1, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v3, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lexpo/modules/battery/BatteryModule;->d:Ljava/util/List;

    .line 81
    .line 82
    monitor-enter p1

    .line 83
    :try_start_2
    iget-object v1, p0, Lexpo/modules/battery/BatteryModule;->d:Ljava/util/List;

    .line 84
    .line 85
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 92
    .line 93
    .line 94
    monitor-exit p1

    .line 95
    return-void

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    monitor-exit p1

    .line 98
    throw v0

    .line 99
    :catchall_1
    move-exception p1

    .line 100
    monitor-exit v0

    .line 101
    throw p1
.end method

.method private static final v(Ljava/lang/ref/WeakReference;Ljava/lang/String;Landroid/os/Bundle;)LMa/D;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "body"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lexpo/modules/battery/BatteryModule;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2}, LW9/c;->i(Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    :catchall_0
    :cond_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 23
    .line 24
    return-object p0
.end method

.method private final w(Landroid/content/Context;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lexpo/modules/battery/BatteryModule;->d:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lexpo/modules/battery/BatteryModule;->d:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Landroid/content/BroadcastReceiver;

    .line 21
    .line 22
    invoke-virtual {p1, v3}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 29
    .line 30
    .line 31
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :goto_1
    monitor-exit v0

    .line 36
    throw p1
.end method


# virtual methods
.method public d()LW9/e;
    .locals 13

    .line 1
    const-class v0, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, ".ModuleDefinition"

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v3, "["

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v3, "ExpoModulesCore"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v3, "] "

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Lb3/a;->c(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :try_start_0
    new-instance v1, LW9/d;

    .line 55
    .line 56
    invoke-direct {v1, p0}, LW9/d;-><init>(LW9/c;)V

    .line 57
    .line 58
    .line 59
    const-string v2, "ExpoBattery"

    .line 60
    .line 61
    invoke-virtual {v1, v2}, LW9/a;->u(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v2, "isSupported"

    .line 65
    .line 66
    new-instance v3, LX9/c;

    .line 67
    .line 68
    invoke-direct {v3, v2}, LX9/c;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    new-instance v4, Lexpo/modules/battery/BatteryModule$e;

    .line 72
    .line 73
    invoke-direct {v4}, Lexpo/modules/battery/BatteryModule$e;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, v4}, LX9/c;->b(Lab/a;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, LX9/g;->o()Ljava/util/Map;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    const-string v2, "Expo.batteryLevelDidChange"

    .line 87
    .line 88
    const-string v3, "Expo.batteryStateDidChange"

    .line 89
    .line 90
    const-string v4, "Expo.powerModeDidChange"

    .line 91
    .line 92
    filled-new-array {v2, v3, v4}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v1, v2}, LX9/g;->g([Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, LW9/a;->y()Ljava/util/Map;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    sget-object v3, LS9/f;->q:LS9/f;

    .line 104
    .line 105
    new-instance v4, LS9/a;

    .line 106
    .line 107
    new-instance v5, Lexpo/modules/battery/BatteryModule$h;

    .line 108
    .line 109
    invoke-direct {v5, p0}, Lexpo/modules/battery/BatteryModule$h;-><init>(Lexpo/modules/battery/BatteryModule;)V

    .line 110
    .line 111
    .line 112
    invoke-direct {v4, v3, v5}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1}, LW9/a;->y()Ljava/util/Map;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    sget-object v3, LS9/f;->r:LS9/f;

    .line 123
    .line 124
    new-instance v4, LS9/a;

    .line 125
    .line 126
    new-instance v5, Lexpo/modules/battery/BatteryModule$i;

    .line 127
    .line 128
    invoke-direct {v5, p0}, Lexpo/modules/battery/BatteryModule$i;-><init>(Lexpo/modules/battery/BatteryModule;)V

    .line 129
    .line 130
    .line 131
    invoke-direct {v4, v3, v5}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1}, LW9/a;->y()Ljava/util/Map;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    sget-object v3, LS9/f;->s:LS9/f;

    .line 142
    .line 143
    new-instance v4, LS9/a;

    .line 144
    .line 145
    new-instance v5, Lexpo/modules/battery/BatteryModule$g;

    .line 146
    .line 147
    invoke-direct {v5, p0}, Lexpo/modules/battery/BatteryModule$g;-><init>(Lexpo/modules/battery/BatteryModule;)V

    .line 148
    .line 149
    .line 150
    invoke-direct {v4, v3, v5}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 151
    .line 152
    .line 153
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1}, LW9/a;->y()Ljava/util/Map;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    sget-object v3, LS9/f;->t:LS9/f;

    .line 161
    .line 162
    new-instance v4, LS9/a;

    .line 163
    .line 164
    new-instance v5, Lexpo/modules/battery/BatteryModule$f;

    .line 165
    .line 166
    invoke-direct {v5, p0}, Lexpo/modules/battery/BatteryModule$f;-><init>(Lexpo/modules/battery/BatteryModule;)V

    .line 167
    .line 168
    .line 169
    invoke-direct {v4, v3, v5}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 170
    .line 171
    .line 172
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    const-string v2, "getBatteryLevelAsync"

    .line 176
    .line 177
    const/4 v3, 0x0

    .line 178
    new-array v4, v3, [Lca/b;

    .line 179
    .line 180
    new-instance v5, Lexpo/modules/battery/BatteryModule$a;

    .line 181
    .line 182
    invoke-direct {v5, p0}, Lexpo/modules/battery/BatteryModule$a;-><init>(Lexpo/modules/battery/BatteryModule;)V

    .line 183
    .line 184
    .line 185
    const-class v6, Ljava/lang/Float;

    .line 186
    .line 187
    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 188
    .line 189
    invoke-static {v6, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 193
    const-class v9, Ljava/lang/String;

    .line 194
    .line 195
    sget-object v10, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 196
    .line 197
    sget-object v11, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 198
    .line 199
    sget-object v12, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 200
    .line 201
    if-eqz v8, :cond_0

    .line 202
    .line 203
    :try_start_1
    new-instance v6, LU9/l;

    .line 204
    .line 205
    invoke-direct {v6, v2, v4, v5}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 206
    .line 207
    .line 208
    goto :goto_0

    .line 209
    :catchall_0
    move-exception v0

    .line 210
    goto/16 :goto_4

    .line 211
    .line 212
    :cond_0
    invoke-static {v6, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v8

    .line 216
    if-eqz v8, :cond_1

    .line 217
    .line 218
    new-instance v6, LU9/h;

    .line 219
    .line 220
    invoke-direct {v6, v2, v4, v5}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 221
    .line 222
    .line 223
    goto :goto_0

    .line 224
    :cond_1
    invoke-static {v6, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v8

    .line 228
    if-eqz v8, :cond_2

    .line 229
    .line 230
    new-instance v6, LU9/i;

    .line 231
    .line 232
    invoke-direct {v6, v2, v4, v5}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 233
    .line 234
    .line 235
    goto :goto_0

    .line 236
    :cond_2
    invoke-static {v6, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v8

    .line 240
    if-eqz v8, :cond_3

    .line 241
    .line 242
    new-instance v6, LU9/j;

    .line 243
    .line 244
    invoke-direct {v6, v2, v4, v5}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 245
    .line 246
    .line 247
    goto :goto_0

    .line 248
    :cond_3
    invoke-static {v6, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v6

    .line 252
    if-eqz v6, :cond_4

    .line 253
    .line 254
    new-instance v6, LU9/n;

    .line 255
    .line 256
    invoke-direct {v6, v2, v4, v5}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 257
    .line 258
    .line 259
    goto :goto_0

    .line 260
    :cond_4
    new-instance v6, LU9/s;

    .line 261
    .line 262
    invoke-direct {v6, v2, v4, v5}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 263
    .line 264
    .line 265
    :goto_0
    invoke-virtual {v1}, LX9/g;->n()Ljava/util/Map;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-interface {v4, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    const-string v2, "getBatteryStateAsync"

    .line 273
    .line 274
    new-array v4, v3, [Lca/b;

    .line 275
    .line 276
    new-instance v5, Lexpo/modules/battery/BatteryModule$b;

    .line 277
    .line 278
    invoke-direct {v5, p0}, Lexpo/modules/battery/BatteryModule$b;-><init>(Lexpo/modules/battery/BatteryModule;)V

    .line 279
    .line 280
    .line 281
    const-class v6, Ljava/lang/Integer;

    .line 282
    .line 283
    invoke-static {v6, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v8

    .line 287
    if-eqz v8, :cond_5

    .line 288
    .line 289
    new-instance v6, LU9/l;

    .line 290
    .line 291
    invoke-direct {v6, v2, v4, v5}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 292
    .line 293
    .line 294
    goto :goto_1

    .line 295
    :cond_5
    invoke-static {v6, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v8

    .line 299
    if-eqz v8, :cond_6

    .line 300
    .line 301
    new-instance v6, LU9/h;

    .line 302
    .line 303
    invoke-direct {v6, v2, v4, v5}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 304
    .line 305
    .line 306
    goto :goto_1

    .line 307
    :cond_6
    invoke-static {v6, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v8

    .line 311
    if-eqz v8, :cond_7

    .line 312
    .line 313
    new-instance v6, LU9/i;

    .line 314
    .line 315
    invoke-direct {v6, v2, v4, v5}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 316
    .line 317
    .line 318
    goto :goto_1

    .line 319
    :cond_7
    invoke-static {v6, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v8

    .line 323
    if-eqz v8, :cond_8

    .line 324
    .line 325
    new-instance v6, LU9/j;

    .line 326
    .line 327
    invoke-direct {v6, v2, v4, v5}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 328
    .line 329
    .line 330
    goto :goto_1

    .line 331
    :cond_8
    invoke-static {v6, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v6

    .line 335
    if-eqz v6, :cond_9

    .line 336
    .line 337
    new-instance v6, LU9/n;

    .line 338
    .line 339
    invoke-direct {v6, v2, v4, v5}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 340
    .line 341
    .line 342
    goto :goto_1

    .line 343
    :cond_9
    new-instance v6, LU9/s;

    .line 344
    .line 345
    invoke-direct {v6, v2, v4, v5}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 346
    .line 347
    .line 348
    :goto_1
    invoke-virtual {v1}, LX9/g;->n()Ljava/util/Map;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    invoke-interface {v4, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    const-string v2, "isLowPowerModeEnabledAsync"

    .line 356
    .line 357
    new-array v4, v3, [Lca/b;

    .line 358
    .line 359
    new-instance v5, Lexpo/modules/battery/BatteryModule$c;

    .line 360
    .line 361
    invoke-direct {v5, p0}, Lexpo/modules/battery/BatteryModule$c;-><init>(Lexpo/modules/battery/BatteryModule;)V

    .line 362
    .line 363
    .line 364
    invoke-static {v0, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v6

    .line 368
    if-eqz v6, :cond_a

    .line 369
    .line 370
    new-instance v6, LU9/l;

    .line 371
    .line 372
    invoke-direct {v6, v2, v4, v5}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 373
    .line 374
    .line 375
    goto :goto_2

    .line 376
    :cond_a
    invoke-static {v0, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v6

    .line 380
    if-eqz v6, :cond_b

    .line 381
    .line 382
    new-instance v6, LU9/h;

    .line 383
    .line 384
    invoke-direct {v6, v2, v4, v5}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 385
    .line 386
    .line 387
    goto :goto_2

    .line 388
    :cond_b
    invoke-static {v0, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v6

    .line 392
    if-eqz v6, :cond_c

    .line 393
    .line 394
    new-instance v6, LU9/i;

    .line 395
    .line 396
    invoke-direct {v6, v2, v4, v5}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 397
    .line 398
    .line 399
    goto :goto_2

    .line 400
    :cond_c
    invoke-static {v0, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v6

    .line 404
    if-eqz v6, :cond_d

    .line 405
    .line 406
    new-instance v6, LU9/j;

    .line 407
    .line 408
    invoke-direct {v6, v2, v4, v5}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 409
    .line 410
    .line 411
    goto :goto_2

    .line 412
    :cond_d
    invoke-static {v0, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v6

    .line 416
    if-eqz v6, :cond_e

    .line 417
    .line 418
    new-instance v6, LU9/n;

    .line 419
    .line 420
    invoke-direct {v6, v2, v4, v5}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 421
    .line 422
    .line 423
    goto :goto_2

    .line 424
    :cond_e
    new-instance v6, LU9/s;

    .line 425
    .line 426
    invoke-direct {v6, v2, v4, v5}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 427
    .line 428
    .line 429
    :goto_2
    invoke-virtual {v1}, LX9/g;->n()Ljava/util/Map;

    .line 430
    .line 431
    .line 432
    move-result-object v4

    .line 433
    invoke-interface {v4, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    const-string v2, "isBatteryOptimizationEnabledAsync"

    .line 437
    .line 438
    new-array v3, v3, [Lca/b;

    .line 439
    .line 440
    new-instance v4, Lexpo/modules/battery/BatteryModule$d;

    .line 441
    .line 442
    invoke-direct {v4, p0}, Lexpo/modules/battery/BatteryModule$d;-><init>(Lexpo/modules/battery/BatteryModule;)V

    .line 443
    .line 444
    .line 445
    invoke-static {v0, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v5

    .line 449
    if-eqz v5, :cond_f

    .line 450
    .line 451
    new-instance v0, LU9/l;

    .line 452
    .line 453
    invoke-direct {v0, v2, v3, v4}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 454
    .line 455
    .line 456
    goto :goto_3

    .line 457
    :cond_f
    invoke-static {v0, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    move-result v5

    .line 461
    if-eqz v5, :cond_10

    .line 462
    .line 463
    new-instance v0, LU9/h;

    .line 464
    .line 465
    invoke-direct {v0, v2, v3, v4}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 466
    .line 467
    .line 468
    goto :goto_3

    .line 469
    :cond_10
    invoke-static {v0, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result v5

    .line 473
    if-eqz v5, :cond_11

    .line 474
    .line 475
    new-instance v0, LU9/i;

    .line 476
    .line 477
    invoke-direct {v0, v2, v3, v4}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 478
    .line 479
    .line 480
    goto :goto_3

    .line 481
    :cond_11
    invoke-static {v0, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    move-result v5

    .line 485
    if-eqz v5, :cond_12

    .line 486
    .line 487
    new-instance v0, LU9/j;

    .line 488
    .line 489
    invoke-direct {v0, v2, v3, v4}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 490
    .line 491
    .line 492
    goto :goto_3

    .line 493
    :cond_12
    invoke-static {v0, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    if-eqz v0, :cond_13

    .line 498
    .line 499
    new-instance v0, LU9/n;

    .line 500
    .line 501
    invoke-direct {v0, v2, v3, v4}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 502
    .line 503
    .line 504
    goto :goto_3

    .line 505
    :cond_13
    new-instance v0, LU9/s;

    .line 506
    .line 507
    invoke-direct {v0, v2, v3, v4}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 508
    .line 509
    .line 510
    :goto_3
    invoke-virtual {v1}, LX9/g;->n()Ljava/util/Map;

    .line 511
    .line 512
    .line 513
    move-result-object v3

    .line 514
    invoke-interface {v3, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    invoke-virtual {v1}, LW9/a;->w()LW9/e;

    .line 518
    .line 519
    .line 520
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 521
    invoke-static {}, Lb3/a;->f()V

    .line 522
    .line 523
    .line 524
    return-object v0

    .line 525
    :goto_4
    invoke-static {}, Lb3/a;->f()V

    .line 526
    .line 527
    .line 528
    throw v0
.end method
