.class Lcom/android/billingclient/api/b;
.super Lcom/android/billingclient/api/a;
.source "SourceFile"


# instance fields
.field private A:Z

.field private B:Z

.field private C:Z

.field private D:Z

.field private E:Z

.field private F:Z

.field private G:Lcom/android/billingclient/api/h;

.field private H:Z

.field private I:Z

.field private J:Lcom/google/android/gms/internal/play_billing/X;

.field private volatile K:Lx3/i;

.field private L:Ljava/util/concurrent/ExecutorService;

.field private final M:Ljava/lang/Long;

.field private final N:Lcom/google/android/gms/internal/play_billing/G;

.field private final a:Ljava/lang/Object;

.field private volatile b:I

.field private final c:Ljava/lang/String;

.field private final d:Ljava/lang/String;

.field private final e:Landroid/os/Handler;

.field private volatile f:Lcom/android/billingclient/api/y0;

.field private g:Landroid/content/Context;

.field private h:Lcom/android/billingclient/api/Z;

.field private volatile i:Lcom/google/android/gms/internal/play_billing/j;

.field private volatile j:Lcom/android/billingclient/api/I;

.field private k:Z

.field private l:Z

.field private m:I

.field private n:Z

.field private o:Z

.field private p:Z

.field private q:Z

.field private r:Z

.field private s:Z

.field private t:Z

.field private u:Z

.field private v:Z

.field private w:Z

.field private x:Z

.field private y:Z

.field private z:Z


# direct methods
.method constructor <init>(Ljava/lang/String;Landroid/content/Context;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/android/billingclient/api/a;-><init>()V

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    const/4 p1, 0x0

    iput p1, p0, Lcom/android/billingclient/api/b;->b:I

    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p4

    invoke-direct {p3, p4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p3, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    iput p1, p0, Lcom/android/billingclient/api/b;->m:I

    .line 2
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X;->s()Lcom/google/android/gms/internal/play_billing/X;

    move-result-object p3

    iput-object p3, p0, Lcom/android/billingclient/api/b;->J:Lcom/google/android/gms/internal/play_billing/X;

    new-instance p3, Ljava/util/Random;

    .line 3
    invoke-direct {p3}, Ljava/util/Random;-><init>()V

    invoke-virtual {p3}, Ljava/util/Random;->nextLong()J

    move-result-wide p3

    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    iput-object p3, p0, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 4
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/v;->a()Lcom/google/android/gms/internal/play_billing/G;

    move-result-object p4

    iput-object p4, p0, Lcom/android/billingclient/api/b;->N:Lcom/google/android/gms/internal/play_billing/G;

    const-string p4, "9.1.0"

    iput-object p4, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 5
    invoke-static {}, Lcom/android/billingclient/api/b;->J()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 6
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iput-object v1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 7
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/P3;->M()Lcom/google/android/gms/internal/play_billing/N3;

    move-result-object v1

    .line 8
    invoke-virtual {v1, p4}, Lcom/google/android/gms/internal/play_billing/N3;->C(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/play_billing/N3;->D(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    :cond_0
    iget-object p4, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 10
    invoke-virtual {p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {v1, p4}, Lcom/google/android/gms/internal/play_billing/N3;->u(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 11
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide p3

    invoke-virtual {v1, p3, p4}, Lcom/google/android/gms/internal/play_billing/N3;->q(J)Lcom/google/android/gms/internal/play_billing/N3;

    iget-boolean p3, p5, Lcom/android/billingclient/api/a$a;->l:Z

    .line 12
    invoke-virtual {v1, p3}, Lcom/google/android/gms/internal/play_billing/N3;->B(Z)Lcom/google/android/gms/internal/play_billing/N3;

    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    invoke-virtual {v1, p3}, Lcom/google/android/gms/internal/play_billing/N3;->n(I)Lcom/google/android/gms/internal/play_billing/N3;

    const-wide/32 p3, 0x373637b7

    .line 14
    invoke-virtual {v1, p3, p4}, Lcom/google/android/gms/internal/play_billing/N3;->t(J)Lcom/google/android/gms/internal/play_billing/N3;

    .line 15
    invoke-static {v1, p2}, Lcom/android/billingclient/api/b;->e0(Lcom/google/android/gms/internal/play_billing/N3;Landroid/content/Context;)V

    :try_start_0
    iget-object p2, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 16
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p2

    iget-object p3, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 17
    invoke-virtual {p3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p3

    .line 18
    invoke-virtual {p2, p3, p1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p1

    iget p1, p1, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 19
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/play_billing/N3;->o(I)Lcom/google/android/gms/internal/play_billing/N3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 20
    const-string p2, "BillingClient"

    const-string p3, "Error getting app version code."

    .line 21
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    :goto_0
    iget-object p1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 23
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    move-result-object p2

    check-cast p2, Lcom/google/android/gms/internal/play_billing/P3;

    new-instance p3, Lcom/android/billingclient/api/g0;

    .line 24
    invoke-direct {p3, p1, p2}, Lcom/android/billingclient/api/g0;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/P3;)V

    iput-object p3, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    iget-object p1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 25
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    iget-boolean p1, p5, Lcom/android/billingclient/api/a$a;->l:Z

    iput-boolean p1, p0, Lcom/android/billingclient/api/b;->H:Z

    return-void
.end method

.method constructor <init>(Ljava/lang/String;Lcom/android/billingclient/api/h;Landroid/content/Context;Lx3/C;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V
    .locals 7

    .line 53
    invoke-direct {p0}, Lcom/android/billingclient/api/a;-><init>()V

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    const/4 p1, 0x0

    iput p1, p0, Lcom/android/billingclient/api/b;->b:I

    new-instance p5, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p6

    invoke-direct {p5, p6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p5, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    iput p1, p0, Lcom/android/billingclient/api/b;->m:I

    .line 54
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X;->s()Lcom/google/android/gms/internal/play_billing/X;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/b;->J:Lcom/google/android/gms/internal/play_billing/X;

    new-instance p1, Ljava/util/Random;

    .line 55
    invoke-direct {p1}, Ljava/util/Random;-><init>()V

    invoke-virtual {p1}, Ljava/util/Random;->nextLong()J

    move-result-wide p5

    invoke-static {p5, p6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 56
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/v;->a()Lcom/google/android/gms/internal/play_billing/G;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/b;->N:Lcom/google/android/gms/internal/play_billing/G;

    const-string v4, "9.1.0"

    iput-object v4, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 57
    invoke-static {}, Lcom/android/billingclient/api/b;->J()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    const/4 v5, 0x0

    move-object v0, p0

    move-object v3, p2

    move-object v1, p3

    move-object v2, p4

    move-object v6, p7

    .line 58
    invoke-direct/range {v0 .. v6}, Lcom/android/billingclient/api/b;->k(Landroid/content/Context;Lx3/C;Lcom/android/billingclient/api/h;Ljava/lang/String;Lcom/android/billingclient/api/Z;Lcom/android/billingclient/api/a$a;)V

    return-void
.end method

.method constructor <init>(Ljava/lang/String;Lcom/android/billingclient/api/h;Landroid/content/Context;Lx3/C;Lx3/E;Lx3/s;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V
    .locals 9

    .line 59
    invoke-direct {p0}, Lcom/android/billingclient/api/a;-><init>()V

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    const/4 p1, 0x0

    iput p1, p0, Lcom/android/billingclient/api/b;->b:I

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    iput p1, p0, Lcom/android/billingclient/api/b;->m:I

    .line 60
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X;->s()Lcom/google/android/gms/internal/play_billing/X;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/b;->J:Lcom/google/android/gms/internal/play_billing/X;

    new-instance p1, Ljava/util/Random;

    .line 61
    invoke-direct {p1}, Ljava/util/Random;-><init>()V

    invoke-virtual {p1}, Ljava/util/Random;->nextLong()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 62
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/v;->a()Lcom/google/android/gms/internal/play_billing/G;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/b;->N:Lcom/google/android/gms/internal/play_billing/G;

    const-string v6, "9.1.0"

    iput-object v6, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 63
    invoke-static {}, Lcom/android/billingclient/api/b;->J()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    const/4 v7, 0x0

    move-object v0, p0

    move-object v3, p2

    move-object v1, p3

    move-object v2, p4

    move-object v4, p5

    move-object v5, p6

    move-object/from16 v8, p9

    .line 64
    invoke-direct/range {v0 .. v8}, Lcom/android/billingclient/api/b;->l(Landroid/content/Context;Lx3/C;Lcom/android/billingclient/api/h;Lx3/E;Lx3/s;Ljava/lang/String;Lcom/android/billingclient/api/Z;Lcom/android/billingclient/api/a$a;)V

    return-void
.end method

.method constructor <init>(Ljava/lang/String;Lcom/android/billingclient/api/h;Landroid/content/Context;Lx3/Q;Lcom/android/billingclient/api/Z;Ljava/util/concurrent/ExecutorService;Lcom/android/billingclient/api/a$a;)V
    .locals 7

    .line 26
    const-string p1, "BillingClient"

    invoke-direct {p0}, Lcom/android/billingclient/api/a;-><init>()V

    new-instance p4, Ljava/lang/Object;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    const/4 p4, 0x0

    iput p4, p0, Lcom/android/billingclient/api/b;->b:I

    new-instance p5, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p6

    invoke-direct {p5, p6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p5, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    iput p4, p0, Lcom/android/billingclient/api/b;->m:I

    .line 27
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X;->s()Lcom/google/android/gms/internal/play_billing/X;

    move-result-object p5

    iput-object p5, p0, Lcom/android/billingclient/api/b;->J:Lcom/google/android/gms/internal/play_billing/X;

    new-instance p5, Ljava/util/Random;

    .line 28
    invoke-direct {p5}, Ljava/util/Random;-><init>()V

    invoke-virtual {p5}, Ljava/util/Random;->nextLong()J

    move-result-wide p5

    invoke-static {p5, p6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p5

    iput-object p5, p0, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 29
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/v;->a()Lcom/google/android/gms/internal/play_billing/G;

    move-result-object p6

    iput-object p6, p0, Lcom/android/billingclient/api/b;->N:Lcom/google/android/gms/internal/play_billing/G;

    const-string p6, "9.1.0"

    iput-object p6, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 30
    invoke-static {}, Lcom/android/billingclient/api/b;->J()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 31
    invoke-virtual {p3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iput-object v1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 32
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/P3;->M()Lcom/google/android/gms/internal/play_billing/N3;

    move-result-object v1

    .line 33
    invoke-virtual {v1, p6}, Lcom/google/android/gms/internal/play_billing/N3;->C(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    if-eqz v0, :cond_0

    .line 34
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/play_billing/N3;->D(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    :cond_0
    iget-object p6, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 35
    invoke-virtual {p6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p6

    invoke-virtual {v1, p6}, Lcom/google/android/gms/internal/play_billing/N3;->u(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 36
    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    move-result-wide p5

    invoke-virtual {v1, p5, p6}, Lcom/google/android/gms/internal/play_billing/N3;->q(J)Lcom/google/android/gms/internal/play_billing/N3;

    iget-boolean p5, p7, Lcom/android/billingclient/api/a$a;->l:Z

    .line 37
    invoke-virtual {v1, p5}, Lcom/google/android/gms/internal/play_billing/N3;->B(Z)Lcom/google/android/gms/internal/play_billing/N3;

    sget p5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 38
    invoke-virtual {v1, p5}, Lcom/google/android/gms/internal/play_billing/N3;->n(I)Lcom/google/android/gms/internal/play_billing/N3;

    const-wide/32 p5, 0x373637b7

    .line 39
    invoke-virtual {v1, p5, p6}, Lcom/google/android/gms/internal/play_billing/N3;->t(J)Lcom/google/android/gms/internal/play_billing/N3;

    .line 40
    invoke-static {v1, p3}, Lcom/android/billingclient/api/b;->e0(Lcom/google/android/gms/internal/play_billing/N3;Landroid/content/Context;)V

    :try_start_0
    iget-object p3, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 41
    invoke-virtual {p3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p3

    iget-object p5, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 42
    invoke-virtual {p5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p5

    .line 43
    invoke-virtual {p3, p5, p4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p3

    iget p3, p3, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 44
    invoke-virtual {v1, p3}, Lcom/google/android/gms/internal/play_billing/N3;->o(I)Lcom/google/android/gms/internal/play_billing/N3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p3, v0

    .line 45
    const-string p4, "Error getting app version code."

    .line 46
    invoke-static {p1, p4, p3}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 47
    :goto_0
    iget-object p3, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 48
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    move-result-object p4

    check-cast p4, Lcom/google/android/gms/internal/play_billing/P3;

    new-instance p5, Lcom/android/billingclient/api/g0;

    .line 49
    invoke-direct {p5, p3, p4}, Lcom/android/billingclient/api/g0;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/P3;)V

    iput-object p5, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    const-string p3, "Billing client should have a valid listener but the provided is null."

    .line 50
    invoke-static {p1, p3}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    iget-object v6, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    new-instance v0, Lcom/android/billingclient/api/y0;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 51
    invoke-direct/range {v0 .. v6}, Lcom/android/billingclient/api/y0;-><init>(Landroid/content/Context;Lx3/C;Lx3/Q;Lx3/E;Lx3/s;Lcom/android/billingclient/api/Z;)V

    iput-object v0, p0, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    iput-object p2, p0, Lcom/android/billingclient/api/b;->G:Lcom/android/billingclient/api/h;

    iget-object p1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 52
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    iget-boolean p1, p7, Lcom/android/billingclient/api/a$a;->l:Z

    iput-boolean p1, p0, Lcom/android/billingclient/api/b;->H:Z

    return-void
.end method

.method private final synthetic A(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 8

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 5
    .line 6
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    :try_start_2
    sget-object p1, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 10
    .line 11
    sget-object p2, Lcom/google/android/gms/internal/play_billing/B3;->t1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/Q;->d(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;)Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :catch_0
    move-exception v0

    .line 19
    move-object p1, v0

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception v0

    .line 22
    move-object p1, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    const/4 v7, 0x0

    .line 31
    const/4 v3, 0x3

    .line 32
    move-object v5, p1

    .line 33
    move-object v6, p2

    .line 34
    invoke-interface/range {v2 .. v7}, Lcom/google/android/gms/internal/play_billing/j;->x1(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 35
    .line 36
    .line 37
    move-result-object p1
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 38
    return-object p1

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    move-object p1, v0

    .line 41
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 42
    :try_start_4
    throw p1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 43
    :goto_0
    sget-object p2, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 44
    .line 45
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->v:Lcom/google/android/gms/internal/play_billing/B3;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {p2, v0, p1}, Lcom/google/android/gms/internal/play_billing/Q;->e(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;)Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    :goto_1
    sget-object p2, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 57
    .line 58
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->v:Lcom/google/android/gms/internal/play_billing/B3;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {p2, v0, p1}, Lcom/google/android/gms/internal/play_billing/Q;->e(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;)Landroid/os/Bundle;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    return-object p1
.end method

.method private static final A0(I)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    const-string p0, "CLOSED"

    return-object p0

    :cond_0
    const-string p0, "CONNECTED"

    return-object p0

    :cond_1
    const-string p0, "CONNECTING"

    return-object p0

    :cond_2
    const-string p0, "DISCONNECTED"

    return-object p0
.end method

.method private final B()Landroid/os/Handler;
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Landroid/os/Handler;

    .line 11
    .line 12
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method static bridge synthetic B0(Lcom/android/billingclient/api/b;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    return-object p0
.end method

.method private final C(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/L;
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0, p3, p4}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    const/4 p3, 0x7

    .line 7
    invoke-static {p4}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    invoke-direct {p0, p2, p3, p1, p4}, Lcom/android/billingclient/api/b;->j0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance p2, Lcom/android/billingclient/api/L;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance p4, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v0, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-direct {p2, p3, p1, p4, v0}, Lcom/android/billingclient/api/L;-><init>(ILjava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-object p2
.end method

.method public static synthetic C0(Lcom/android/billingclient/api/b;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/android/billingclient/api/b;->A(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p0

    return-object p0
.end method

.method private final D(I)Lcom/android/billingclient/api/e;
    .locals 3

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Service connection is valid. No need to re-initialize."

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/y3;->D()Lcom/google/android/gms/internal/play_billing/w3;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x6

    .line 13
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/w3;->q(I)Lcom/google/android/gms/internal/play_billing/w3;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/x4;->C()Lcom/google/android/gms/internal/play_billing/v4;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/v4;->r(Z)Lcom/google/android/gms/internal/play_billing/v4;

    .line 22
    .line 23
    .line 24
    if-lez p1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    :goto_0
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/v4;->n(Z)Lcom/google/android/gms/internal/play_billing/v4;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/play_billing/v4;->o(I)Lcom/google/android/gms/internal/play_billing/v4;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/w3;->p(Lcom/google/android/gms/internal/play_billing/v4;)Lcom/google/android/gms/internal/play_billing/w3;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/google/android/gms/internal/play_billing/y3;

    .line 42
    .line 43
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/b;->r0(Lcom/google/android/gms/internal/play_billing/y3;)V

    .line 44
    .line 45
    .line 46
    sget-object p1, Lcom/android/billingclient/api/a0;->i:Lcom/android/billingclient/api/e;

    .line 47
    .line 48
    return-object p1
.end method

.method public static synthetic D0(Lcom/android/billingclient/api/b;ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/d;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/android/billingclient/api/b;->z(ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/d;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p0

    return-object p0
.end method

.method private final E()Lcom/android/billingclient/api/e;
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    filled-new-array {v1, v0}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v2, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :goto_0
    const/4 v3, 0x2

    .line 11
    if-ge v1, v3, :cond_1

    .line 12
    .line 13
    :try_start_0
    aget v3, v0, v1

    .line 14
    .line 15
    iget v4, p0, Lcom/android/billingclient/api/b;->b:I

    .line 16
    .line 17
    if-ne v4, v3, :cond_0

    .line 18
    .line 19
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    sget-object v0, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 21
    .line 22
    return-object v0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    sget-object v0, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 30
    .line 31
    return-object v0

    .line 32
    :goto_1
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    throw v0
.end method

.method static bridge synthetic E0(Lcom/android/billingclient/api/b;)Landroid/os/Handler;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->B()Landroid/os/Handler;

    move-result-object p0

    return-object p0
.end method

.method private final F(I)Lcom/google/android/gms/internal/play_billing/O0;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/android/billingclient/api/b;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->z0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Lcom/android/billingclient/api/o;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1}, Lcom/android/billingclient/api/o;-><init>(Lcom/android/billingclient/api/b;I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G4;->a(Lcom/google/android/gms/internal/play_billing/D4;)Lcom/google/android/gms/internal/play_billing/O0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_1
    :goto_0
    const-string p1, "BillingClient"

    .line 23
    .line 24
    const-string v0, "Already connected or not opted into auto reconnection."

    .line 25
    .line 26
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lcom/android/billingclient/api/a0;->i:Lcom/android/billingclient/api/e;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/J0;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/O0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method static bridge synthetic F0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/y0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    return-object p0
.end method

.method private final synthetic G(Lx3/c;Lx3/b;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/android/billingclient/api/f0;->b()J

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    invoke-direct {p0, v1, v2}, Lcom/android/billingclient/api/b;->y0(J)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x3

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    sget-object p2, Lcom/google/android/gms/internal/play_billing/B3;->s:Lcom/google/android/gms/internal/play_billing/B3;

    .line 14
    .line 15
    sget-object v1, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 16
    .line 17
    invoke-direct {p0, p2, v2, v1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, v1}, Lx3/c;->a(Lcom/android/billingclient/api/e;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p2

    .line 25
    goto/16 :goto_1

    .line 26
    .line 27
    :catch_1
    move-exception p2

    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_0
    invoke-virtual {p2}, Lx3/b;->a()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    const-string p2, "BillingClient"

    .line 41
    .line 42
    const-string v1, "Please provide a valid purchase token."

    .line 43
    .line 44
    invoke-static {p2, v1}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sget-object p2, Lcom/google/android/gms/internal/play_billing/B3;->Q:Lcom/google/android/gms/internal/play_billing/B3;

    .line 48
    .line 49
    sget-object v1, Lcom/android/billingclient/api/a0;->g:Lcom/android/billingclient/api/e;

    .line 50
    .line 51
    invoke-direct {p0, p2, v2, v1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1, v1}, Lx3/c;->a(Lcom/android/billingclient/api/e;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-boolean v1, p0, Lcom/android/billingclient/api/b;->p:Z

    .line 59
    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    sget-object p2, Lcom/google/android/gms/internal/play_billing/B3;->R:Lcom/google/android/gms/internal/play_billing/B3;

    .line 63
    .line 64
    sget-object v1, Lcom/android/billingclient/api/a0;->a:Lcom/android/billingclient/api/e;

    .line 65
    .line 66
    invoke-direct {p0, p2, v2, v1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1, v1}, Lx3/c;->a(Lcom/android/billingclient/api/e;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    iget-object v1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 74
    .line 75
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 77
    .line 78
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    if-nez v2, :cond_3

    .line 80
    .line 81
    :try_start_2
    sget-object p2, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 82
    .line 83
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->t1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 84
    .line 85
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/android/billingclient/api/b;->L(Lx3/c;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/Exception;)V

    .line 86
    .line 87
    .line 88
    :goto_0
    return-object v0

    .line 89
    :cond_3
    iget-object v1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 90
    .line 91
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {p2}, Lx3/b;->a()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    iget-object v3, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 100
    .line 101
    iget-object v4, p0, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 102
    .line 103
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 104
    .line 105
    .line 106
    move-result-wide v4

    .line 107
    sget v6, Lcom/google/android/gms/internal/play_billing/Q;->a:I

    .line 108
    .line 109
    const-string v6, "9.1.0"

    .line 110
    .line 111
    new-instance v7, Landroid/os/Bundle;

    .line 112
    .line 113
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-static {v7, v6, v3, v4, v5}, Lcom/google/android/gms/internal/play_billing/Q;->c(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 117
    .line 118
    .line 119
    const/16 v3, 0x9

    .line 120
    .line 121
    invoke-interface {v2, v3, v1, p2, v7}, Lcom/google/android/gms/internal/play_billing/j;->n2(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 122
    .line 123
    .line 124
    move-result-object p2
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 125
    const-string v1, "BillingClient"

    .line 126
    .line 127
    invoke-static {p2, v1}, Lcom/google/android/gms/internal/play_billing/Q;->b(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    const-string v2, "BillingClient"

    .line 132
    .line 133
    invoke-static {p2, v2}, Lcom/google/android/gms/internal/play_billing/Q;->i(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    invoke-static {v1, p2}, Lcom/android/billingclient/api/a0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/e;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    invoke-interface {p1, p2}, Lx3/c;->a(Lcom/android/billingclient/api/e;)V

    .line 142
    .line 143
    .line 144
    return-object v0

    .line 145
    :catchall_0
    move-exception p2

    .line 146
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 147
    :try_start_4
    throw p2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 148
    :goto_1
    sget-object v1, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 149
    .line 150
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->S:Lcom/google/android/gms/internal/play_billing/B3;

    .line 151
    .line 152
    invoke-direct {p0, p1, v1, v2, p2}, Lcom/android/billingclient/api/b;->L(Lx3/c;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/Exception;)V

    .line 153
    .line 154
    .line 155
    return-object v0

    .line 156
    :goto_2
    sget-object v1, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 157
    .line 158
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->S:Lcom/google/android/gms/internal/play_billing/B3;

    .line 159
    .line 160
    invoke-direct {p0, p1, v1, v2, p2}, Lcom/android/billingclient/api/b;->L(Lx3/c;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/Exception;)V

    .line 161
    .line 162
    .line 163
    return-object v0
.end method

.method private final synthetic H(Lx3/j;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/android/billingclient/api/f0;->b()J

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    invoke-direct {p0, v1, v2}, Lcom/android/billingclient/api/b;->y0(J)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/16 v2, 0xd

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    const-string v1, "BillingClient"

    .line 15
    .line 16
    const-string v3, "Service disconnected."

    .line 17
    .line 18
    invoke-static {v1, v3}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->s:Lcom/google/android/gms/internal/play_billing/B3;

    .line 22
    .line 23
    sget-object v3, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 24
    .line 25
    invoke-direct {p0, v1, v2, v3}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, v3, v0}, Lx3/j;->a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/c;)V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :catch_0
    move-exception v1

    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :catch_1
    move-exception v1

    .line 37
    goto/16 :goto_1

    .line 38
    .line 39
    :cond_0
    iget-boolean v1, p0, Lcom/android/billingclient/api/b;->v:Z

    .line 40
    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    const-string v1, "BillingClient"

    .line 44
    .line 45
    const-string v3, "Current client doesn\'t support get billing config."

    .line 46
    .line 47
    invoke-static {v1, v3}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->W:Lcom/google/android/gms/internal/play_billing/B3;

    .line 51
    .line 52
    sget-object v3, Lcom/android/billingclient/api/a0;->z:Lcom/android/billingclient/api/e;

    .line 53
    .line 54
    invoke-direct {p0, v1, v2, v3}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p1, v3, v0}, Lx3/j;->a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/c;)V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_2

    .line 61
    .line 62
    :cond_1
    iget-object v1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 63
    .line 64
    monitor-enter v1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 66
    .line 67
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    if-nez v2, :cond_2

    .line 69
    .line 70
    :try_start_2
    sget-object v1, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 71
    .line 72
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->t1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 73
    .line 74
    invoke-direct {p0, p1, v1, v2, v0}, Lcom/android/billingclient/api/b;->o0(Lx3/j;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/Exception;)V

    .line 75
    .line 76
    .line 77
    goto/16 :goto_2

    .line 78
    .line 79
    :cond_2
    invoke-static {}, Lcom/android/billingclient/api/f0;->j()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    iget-boolean v1, p0, Lcom/android/billingclient/api/b;->B:Z

    .line 86
    .line 87
    if-eqz v1, :cond_4

    .line 88
    .line 89
    iget-object v1, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 90
    .line 91
    iget-object v3, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 92
    .line 93
    sget-object v4, Lcom/android/billingclient/api/c0;->s:Lcom/android/billingclient/api/c0;

    .line 94
    .line 95
    invoke-virtual {v4}, Lcom/android/billingclient/api/c0;->a()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    const/16 v5, 0x18

    .line 100
    .line 101
    invoke-static {v1, v5, v3, v4}, Lcom/android/billingclient/api/d0;->b(Ljava/lang/String;ILandroid/content/Context;Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/i1;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/W2;->C()Lcom/google/android/gms/internal/play_billing/T2;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    const-string v5, "PLAY_BILLING_LIBRARY_VERSION"

    .line 110
    .line 111
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/o3;->C()Lcom/google/android/gms/internal/play_billing/m3;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    invoke-virtual {v6, v1}, Lcom/google/android/gms/internal/play_billing/m3;->n(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/m3;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v6}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Lcom/google/android/gms/internal/play_billing/o3;

    .line 123
    .line 124
    invoke-virtual {v4, v5, v1}, Lcom/google/android/gms/internal/play_billing/T2;->n(Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/o3;)Lcom/google/android/gms/internal/play_billing/T2;

    .line 125
    .line 126
    .line 127
    const-string v1, "CALLING_PACKAGE"

    .line 128
    .line 129
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/o3;->C()Lcom/google/android/gms/internal/play_billing/m3;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    iget-object v6, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 134
    .line 135
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    invoke-virtual {v5, v6}, Lcom/google/android/gms/internal/play_billing/m3;->n(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/m3;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    check-cast v5, Lcom/google/android/gms/internal/play_billing/o3;

    .line 147
    .line 148
    invoke-virtual {v4, v1, v5}, Lcom/google/android/gms/internal/play_billing/T2;->n(Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/o3;)Lcom/google/android/gms/internal/play_billing/T2;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    check-cast v1, Lcom/google/android/gms/internal/play_billing/W2;

    .line 156
    .line 157
    invoke-static {v3, v1}, Lcom/android/billingclient/api/d0;->a(Lcom/google/android/gms/internal/play_billing/i1;Lcom/google/android/gms/internal/play_billing/W2;)Landroid/os/Bundle;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    if-nez v3, :cond_3

    .line 166
    .line 167
    const-string v3, "accountName"

    .line 168
    .line 169
    invoke-virtual {v1, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :cond_3
    new-instance v3, Lcom/android/billingclient/api/i0;

    .line 173
    .line 174
    iget-object v4, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 175
    .line 176
    iget v5, p0, Lcom/android/billingclient/api/b;->m:I

    .line 177
    .line 178
    invoke-direct {v3, p1, v4, v5}, Lcom/android/billingclient/api/i0;-><init>(Lx3/j;Lcom/android/billingclient/api/Z;I)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v2, v1, v3}, Lcom/google/android/gms/internal/play_billing/j;->U(Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/c;)V

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_4
    iget-object v1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 186
    .line 187
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    iget-object v3, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 192
    .line 193
    iget-object v4, p0, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 194
    .line 195
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 196
    .line 197
    .line 198
    move-result-wide v4

    .line 199
    sget v6, Lcom/google/android/gms/internal/play_billing/Q;->a:I

    .line 200
    .line 201
    const-string v6, "9.1.0"

    .line 202
    .line 203
    new-instance v7, Landroid/os/Bundle;

    .line 204
    .line 205
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 206
    .line 207
    .line 208
    invoke-static {v7, v6, v3, v4, v5}, Lcom/google/android/gms/internal/play_billing/Q;->c(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 209
    .line 210
    .line 211
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    if-nez v3, :cond_5

    .line 216
    .line 217
    const-string v3, "accountName"

    .line 218
    .line 219
    invoke-virtual {v7, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    :cond_5
    new-instance v3, Lcom/android/billingclient/api/J;

    .line 223
    .line 224
    iget-object v4, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 225
    .line 226
    iget v5, p0, Lcom/android/billingclient/api/b;->m:I

    .line 227
    .line 228
    invoke-direct {v3, p1, v4, v5, v0}, Lcom/android/billingclient/api/J;-><init>(Lx3/j;Lcom/android/billingclient/api/Z;ILx3/H;)V

    .line 229
    .line 230
    .line 231
    const/16 v4, 0x12

    .line 232
    .line 233
    invoke-interface {v2, v4, v1, v7, v3}, Lcom/google/android/gms/internal/play_billing/j;->P(ILjava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/e;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 234
    .line 235
    .line 236
    goto :goto_2

    .line 237
    :catchall_0
    move-exception v2

    .line 238
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 239
    :try_start_4
    throw v2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 240
    :goto_0
    sget-object v2, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 241
    .line 242
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->A0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 243
    .line 244
    invoke-direct {p0, p1, v2, v3, v1}, Lcom/android/billingclient/api/b;->o0(Lx3/j;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/Exception;)V

    .line 245
    .line 246
    .line 247
    goto :goto_2

    .line 248
    :goto_1
    sget-object v2, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 249
    .line 250
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->A0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 251
    .line 252
    invoke-direct {p0, p1, v2, v3, v1}, Lcom/android/billingclient/api/b;->o0(Lx3/j;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/Exception;)V

    .line 253
    .line 254
    .line 255
    :goto_2
    return-object v0
.end method

.method static bridge synthetic H0(Lcom/android/billingclient/api/b;)Lx3/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->K:Lx3/i;

    .line 2
    .line 3
    return-object p0
.end method

.method private final I(Lcom/android/billingclient/api/j;)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method static bridge synthetic I0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/Z;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    return-object p0
.end method

.method private static J()Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "com.android.billingclient.ktx.BuildConfig"

    .line 3
    .line 4
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "VERSION_NAME"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    return-object v1

    .line 21
    :catch_0
    return-object v0
.end method

.method private final K(Lx3/p;Lx3/q;)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Lx3/p;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    :try_start_0
    const-string p1, "BillingClient"

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "Consuming purchase with token: "

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 28
    .line 29
    monitor-enter p1
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_4

    .line 30
    :try_start_1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 31
    .line 32
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    :try_start_2
    sget-object v4, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 36
    .line 37
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->t1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 38
    .line 39
    const-string v6, "Service has been reset to null."
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 40
    .line 41
    const/4 v7, 0x0

    .line 42
    move-object v1, p0

    .line 43
    move-object v2, p2

    .line 44
    :try_start_3
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->n0(Lx3/q;Ljava/lang/String;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :catch_0
    move-exception v0

    .line 49
    :goto_0
    move-object p1, v0

    .line 50
    move-object v7, p1

    .line 51
    goto/16 :goto_6

    .line 52
    .line 53
    :catch_1
    move-exception v0

    .line 54
    :goto_1
    move-object p1, v0

    .line 55
    move-object v7, p1

    .line 56
    goto/16 :goto_7

    .line 57
    .line 58
    :catch_2
    move-exception v0

    .line 59
    move-object v1, p0

    .line 60
    :goto_2
    move-object v2, p2

    .line 61
    goto :goto_0

    .line 62
    :catch_3
    move-exception v0

    .line 63
    move-object v1, p0

    .line 64
    :goto_3
    move-object v2, p2

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    move-object v1, p0

    .line 67
    move-object v2, p2

    .line 68
    iget-boolean p1, v1, Lcom/android/billingclient/api/b;->p:Z

    .line 69
    .line 70
    if-eqz p1, :cond_2

    .line 71
    .line 72
    iget-object p1, v1, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iget-boolean p2, v1, Lcom/android/billingclient/api/b;->p:Z

    .line 79
    .line 80
    iget-object v4, v1, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 81
    .line 82
    iget-object v5, v1, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 83
    .line 84
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 85
    .line 86
    .line 87
    move-result-wide v5

    .line 88
    const-string v7, "9.1.0"

    .line 89
    .line 90
    new-instance v8, Landroid/os/Bundle;

    .line 91
    .line 92
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 93
    .line 94
    .line 95
    if-eqz p2, :cond_1

    .line 96
    .line 97
    invoke-static {v8, v7, v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/Q;->c(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 98
    .line 99
    .line 100
    :cond_1
    const/16 p2, 0x9

    .line 101
    .line 102
    invoke-interface {v0, p2, p1, v3, v8}, Lcom/google/android/gms/internal/play_billing/j;->g1(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    const-string p2, "RESPONSE_CODE"

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    const-string v0, "BillingClient"

    .line 113
    .line 114
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/Q;->i(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    goto :goto_4

    .line 119
    :cond_2
    iget-object p1, v1, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    const/4 p2, 0x3

    .line 126
    invoke-interface {v0, p2, p1, v3}, Lcom/google/android/gms/internal/play_billing/j;->G(ILjava/lang/String;Ljava/lang/String;)I

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    const-string p1, ""

    .line 131
    .line 132
    :goto_4
    invoke-static {p2, p1}, Lcom/android/billingclient/api/a0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/e;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    if-nez p2, :cond_3

    .line 137
    .line 138
    const-string p1, "BillingClient"

    .line 139
    .line 140
    const-string p2, "Successfully consumed purchase."

    .line 141
    .line 142
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v2, v4, v3}, Lx3/q;->a(Lcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_3
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->N:Lcom/google/android/gms/internal/play_billing/B3;

    .line 150
    .line 151
    const-string p1, "Error consuming purchase with token. Response code: "

    .line 152
    .line 153
    invoke-static {p2, p1}, Lcom/android/billingclient/api/n;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    const/4 v7, 0x0

    .line 158
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->n0(Lx3/q;Ljava/lang/String;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)V
    :try_end_3
    .catch Landroid/os/DeadObjectException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :catchall_0
    move-exception v0

    .line 163
    move-object v2, p2

    .line 164
    :goto_5
    move-object p2, v0

    .line 165
    :try_start_4
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 166
    :try_start_5
    throw p2
    :try_end_5
    .catch Landroid/os/DeadObjectException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 167
    :catchall_1
    move-exception v0

    .line 168
    goto :goto_5

    .line 169
    :catch_4
    move-exception v0

    .line 170
    goto :goto_2

    .line 171
    :catch_5
    move-exception v0

    .line 172
    goto :goto_3

    .line 173
    :goto_6
    sget-object v4, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 174
    .line 175
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->T:Lcom/google/android/gms/internal/play_billing/B3;

    .line 176
    .line 177
    const-string v6, "Error consuming purchase!"

    .line 178
    .line 179
    move-object v1, p0

    .line 180
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->n0(Lx3/q;Ljava/lang/String;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :goto_7
    sget-object v4, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 185
    .line 186
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->T:Lcom/google/android/gms/internal/play_billing/B3;

    .line 187
    .line 188
    const-string v6, "Error consuming purchase!"

    .line 189
    .line 190
    move-object v1, p0

    .line 191
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->n0(Lx3/q;Ljava/lang/String;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 192
    .line 193
    .line 194
    return-void
.end method

.method static bridge synthetic K0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/e;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->E()Lcom/android/billingclient/api/e;

    move-result-object p0

    return-object p0
.end method

.method private final L(Lx3/c;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/Exception;)V
    .locals 2

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Error in acknowledge purchase!"

    .line 4
    .line 5
    invoke-static {v0, v1, p4}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x3

    .line 9
    invoke-static {p4}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    invoke-direct {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/b;->j0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, p2}, Lx3/c;->a(Lcom/android/billingclient/api/e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method static bridge synthetic L0(Ljava/lang/Exception;)Lcom/android/billingclient/api/e;
    .locals 0

    .line 1
    instance-of p0, p0, Landroid/os/DeadObjectException;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object p0, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 9
    .line 10
    return-object p0
.end method

.method public static synthetic M(Lcom/android/billingclient/api/b;Lx3/z;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->O:Lcom/google/android/gms/internal/play_billing/B3;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/a0;->k:Lcom/android/billingclient/api/e;

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    invoke-direct {p0, v0, v2, v1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 7
    .line 8
    .line 9
    new-instance p0, Lcom/android/billingclient/api/k;

    .line 10
    .line 11
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-direct {p0, v0, v2}, Lcom/android/billingclient/api/k;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v1, p0}, Lx3/z;->a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static synthetic N(Lcom/android/billingclient/api/b;Lcom/android/billingclient/api/e;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/android/billingclient/api/y0;->d()Lx3/C;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/android/billingclient/api/y0;->d()Lx3/C;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-interface {p0, p1, v0}, Lx3/C;->n(Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const-string p0, "BillingClient"

    .line 21
    .line 22
    const-string p1, "No valid listener is set in BroadcastManager"

    .line 23
    .line 24
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method static bridge synthetic N0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->G:Lcom/android/billingclient/api/h;

    return-object p0
.end method

.method static bridge synthetic O(Lcom/android/billingclient/api/b;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/android/billingclient/api/b;->m:I

    return-void
.end method

.method static bridge synthetic O0(Lcom/android/billingclient/api/b;)Lcom/google/android/gms/internal/play_billing/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    return-object p0
.end method

.method static bridge synthetic P(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    return-void
.end method

.method static bridge synthetic P0(Lcom/android/billingclient/api/b;)Lcom/google/android/gms/internal/play_billing/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->N:Lcom/google/android/gms/internal/play_billing/G;

    return-object p0
.end method

.method static bridge synthetic Q(Lcom/android/billingclient/api/b;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/android/billingclient/api/b;->l:Z

    return-void
.end method

.method static bridge synthetic Q0(Lcom/android/billingclient/api/b;)Lcom/google/android/gms/internal/play_billing/X;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->J:Lcom/google/android/gms/internal/play_billing/X;

    return-object p0
.end method

.method static bridge synthetic R(Lcom/android/billingclient/api/b;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/android/billingclient/api/b;->k:Z

    return-void
.end method

.method static bridge synthetic R0(Lcom/android/billingclient/api/b;)Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    return-object p0
.end method

.method static bridge synthetic S(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/X;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/b;->J:Lcom/google/android/gms/internal/play_billing/X;

    return-void
.end method

.method public static synthetic S0(Lcom/android/billingclient/api/b;ILcom/google/android/gms/internal/play_billing/B4;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lcom/android/billingclient/api/F;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/android/billingclient/api/F;-><init>(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/B4;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0, p1}, Lcom/android/billingclient/api/b;->v0(Lx3/i;I)V

    .line 7
    .line 8
    .line 9
    const-string p0, "reconnectIfNeeded"

    .line 10
    .line 11
    return-object p0
.end method

.method static bridge synthetic T(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/u3;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/b;->p0(Lcom/google/android/gms/internal/play_billing/u3;)V

    return-void
.end method

.method public static synthetic T0(Lcom/android/billingclient/api/b;Lx3/q;Lx3/p;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lcom/android/billingclient/api/f0;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1}, Lcom/android/billingclient/api/b;->y0(J)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->s:Lcom/google/android/gms/internal/play_billing/B3;

    .line 12
    .line 13
    sget-object v1, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 14
    .line 15
    const/4 v2, 0x4

    .line 16
    invoke-direct {p0, v0, v2, v1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Lx3/p;->a()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p1, v1, p0}, Lx3/q;->a(Lcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-direct {p0, p2, p1}, Lcom/android/billingclient/api/b;->K(Lx3/p;Lx3/q;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    const/4 p0, 0x0

    .line 31
    return-object p0
.end method

.method static bridge synthetic U(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/y3;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/b;->r0(Lcom/google/android/gms/internal/play_billing/y3;)V

    return-void
.end method

.method public static synthetic U0(Lcom/android/billingclient/api/b;Lx3/z;Lcom/android/billingclient/api/j;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {}, Lcom/android/billingclient/api/f0;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1}, Lcom/android/billingclient/api/b;->y0(J)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x7

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object p2, Lcom/google/android/gms/internal/play_billing/B3;->s:Lcom/google/android/gms/internal/play_billing/B3;

    .line 13
    .line 14
    sget-object v0, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 15
    .line 16
    invoke-direct {p0, p2, v1, v0}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 17
    .line 18
    .line 19
    new-instance p0, Lcom/android/billingclient/api/k;

    .line 20
    .line 21
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {p0, p2, v1}, Lcom/android/billingclient/api/k;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p1, v0, p0}, Lx3/z;->a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-boolean v0, p0, Lcom/android/billingclient/api/b;->u:Z

    .line 37
    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    const-string p2, "BillingClient"

    .line 41
    .line 42
    const-string v0, "Querying product details is not supported."

    .line 43
    .line 44
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sget-object p2, Lcom/google/android/gms/internal/play_billing/B3;->K:Lcom/google/android/gms/internal/play_billing/B3;

    .line 48
    .line 49
    sget-object v0, Lcom/android/billingclient/api/a0;->s:Lcom/android/billingclient/api/e;

    .line 50
    .line 51
    invoke-direct {p0, p2, v1, v0}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 52
    .line 53
    .line 54
    new-instance p0, Lcom/android/billingclient/api/k;

    .line 55
    .line 56
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-direct {p0, p2, v1}, Lcom/android/billingclient/api/k;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, v0, p0}, Lx3/z;->a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-virtual {p0, p2}, Lcom/android/billingclient/api/b;->G0(Lcom/android/billingclient/api/j;)Lcom/android/billingclient/api/L;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {p0}, Lcom/android/billingclient/api/L;->a()I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    invoke-virtual {p0}, Lcom/android/billingclient/api/L;->b()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {p2, v0}, Lcom/android/billingclient/api/a0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/e;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    new-instance v0, Lcom/android/billingclient/api/k;

    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/android/billingclient/api/L;->c()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {p0}, Lcom/android/billingclient/api/L;->d()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-direct {v0, v1, p0}, Lcom/android/billingclient/api/k;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {p1, p2, v0}, Lx3/z;->a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V

    .line 101
    .line 102
    .line 103
    :goto_0
    const/4 p0, 0x0

    .line 104
    return-object p0
.end method

.method static bridge synthetic V(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/B3;Lcom/android/billingclient/api/e;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/android/billingclient/api/b;->s0(Lcom/google/android/gms/internal/play_billing/B3;Lcom/android/billingclient/api/e;I)V

    return-void
.end method

.method public static synthetic V0(Lcom/android/billingclient/api/b;Lx3/c;Lx3/b;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/android/billingclient/api/b;->G(Lx3/c;Lx3/b;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
.end method

.method static bridge synthetic W(Lcom/android/billingclient/api/b;I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/android/billingclient/api/b;->m:I

    const/16 v0, 0x1d

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-lt p1, v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->F:Z

    const/16 v0, 0x1c

    if-lt p1, v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->E:Z

    const/16 v0, 0x1b

    if-lt p1, v0, :cond_2

    move v0, v2

    goto :goto_2

    :cond_2
    move v0, v1

    :goto_2
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->D:Z

    const/16 v0, 0x1a

    if-lt p1, v0, :cond_3

    move v0, v2

    goto :goto_3

    :cond_3
    move v0, v1

    :goto_3
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->C:Z

    const/16 v0, 0x18

    if-lt p1, v0, :cond_4

    move v0, v2

    goto :goto_4

    :cond_4
    move v0, v1

    :goto_4
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->B:Z

    const/16 v0, 0x17

    if-lt p1, v0, :cond_5

    move v0, v2

    goto :goto_5

    :cond_5
    move v0, v1

    :goto_5
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->A:Z

    const/16 v0, 0x16

    if-lt p1, v0, :cond_6

    move v0, v2

    goto :goto_6

    :cond_6
    move v0, v1

    :goto_6
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->z:Z

    const/16 v0, 0x15

    if-lt p1, v0, :cond_7

    move v0, v2

    goto :goto_7

    :cond_7
    move v0, v1

    :goto_7
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->y:Z

    const/16 v0, 0x14

    if-lt p1, v0, :cond_8

    move v0, v2

    goto :goto_8

    :cond_8
    move v0, v1

    :goto_8
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->x:Z

    const/16 v0, 0x13

    if-lt p1, v0, :cond_9

    move v0, v2

    goto :goto_9

    :cond_9
    move v0, v1

    :goto_9
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->w:Z

    const/16 v0, 0x12

    if-lt p1, v0, :cond_a

    move v0, v2

    goto :goto_a

    :cond_a
    move v0, v1

    :goto_a
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->v:Z

    const/16 v0, 0x11

    if-lt p1, v0, :cond_b

    move v0, v2

    goto :goto_b

    :cond_b
    move v0, v1

    :goto_b
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->u:Z

    const/16 v0, 0x10

    if-lt p1, v0, :cond_c

    move v0, v2

    goto :goto_c

    :cond_c
    move v0, v1

    :goto_c
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->t:Z

    const/16 v0, 0xf

    if-lt p1, v0, :cond_d

    move v0, v2

    goto :goto_d

    :cond_d
    move v0, v1

    :goto_d
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->s:Z

    const/16 v0, 0xe

    if-lt p1, v0, :cond_e

    move v0, v2

    goto :goto_e

    :cond_e
    move v0, v1

    :goto_e
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->r:Z

    const/16 v0, 0xc

    if-lt p1, v0, :cond_f

    move v0, v2

    goto :goto_f

    :cond_f
    move v0, v1

    :goto_f
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->q:Z

    const/16 v0, 0x9

    if-lt p1, v0, :cond_10

    move v0, v2

    goto :goto_10

    :cond_10
    move v0, v1

    :goto_10
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->p:Z

    const/16 v0, 0x8

    if-lt p1, v0, :cond_11

    move v0, v2

    goto :goto_11

    :cond_11
    move v0, v1

    :goto_11
    iput-boolean v0, p0, Lcom/android/billingclient/api/b;->o:Z

    const/4 v0, 0x6

    if-lt p1, v0, :cond_12

    move v1, v2

    :cond_12
    iput-boolean v1, p0, Lcom/android/billingclient/api/b;->n:Z

    return-void
.end method

.method static bridge synthetic X(Lcom/android/billingclient/api/b;I)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lcom/android/billingclient/api/b;->t0(I)V

    return-void
.end method

.method static bridge synthetic Y(Lcom/android/billingclient/api/b;I)V
    .locals 2

    .line 1
    if-nez p1, :cond_3

    .line 2
    .line 3
    iget-object p1, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget v0, p0, Lcom/android/billingclient/api/b;->b:I

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    monitor-exit p1

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v0, 0x2

    .line 16
    invoke-direct {p0, v0}, Lcom/android/billingclient/api/b;->t0(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-boolean p0, p0, Lcom/android/billingclient/api/b;->y:Z

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Lcom/android/billingclient/api/y0;->h(Z)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void

    .line 36
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw p0

    .line 38
    :cond_3
    const/4 p1, 0x0

    .line 39
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/b;->t0(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method static bridge synthetic Z(Lcom/android/billingclient/api/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->w0()V

    return-void
.end method

.method static bridge synthetic b0(Lcom/android/billingclient/api/b;J)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/android/billingclient/api/b;->y0(J)Z

    move-result p0

    return p0
.end method

.method static bridge synthetic c0(Lcom/android/billingclient/api/b;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget p0, p0, Lcom/android/billingclient/api/b;->b:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne p0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    monitor-exit v0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw p0
.end method

.method static bridge synthetic d0(Lcom/android/billingclient/api/b;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/android/billingclient/api/b;->m:I

    return p0
.end method

.method private static final e0(Lcom/google/android/gms/internal/play_billing/N3;Landroid/content/Context;)V
    .locals 4

    .line 1
    :try_start_0
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/app/ActivityManager;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance v0, Landroid/app/ActivityManager$MemoryInfo;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    .line 17
    .line 18
    .line 19
    iget-wide v0, v0, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    .line 20
    .line 21
    const-wide/32 v2, 0x100000

    .line 22
    .line 23
    .line 24
    div-long/2addr v0, v2

    .line 25
    long-to-int p1, v0

    .line 26
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/N3;->A(I)Lcom/google/android/gms/internal/play_billing/N3;

    .line 27
    .line 28
    .line 29
    sget-object p1, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/N3;->v(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 32
    .line 33
    .line 34
    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/N3;->y(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 37
    .line 38
    .line 39
    sget-object p1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/N3;->x(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 42
    .line 43
    .line 44
    sget-object p1, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/N3;->w(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void

    .line 50
    :catch_0
    move-exception p0

    .line 51
    const-string p1, "BillingClient"

    .line 52
    .line 53
    const-string v0, "Runtime error while populating device info."

    .line 54
    .line 55
    invoke-static {p1, v0, p0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method private final f0(ILcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lx3/U;
    .locals 1

    .line 1
    const/16 p1, 0x9

    .line 2
    .line 3
    invoke-static {p5}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, p3, p1, p2, v0}, Lcom/android/billingclient/api/b;->j0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "BillingClient"

    .line 11
    .line 12
    invoke-static {p1, p4, p5}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Lx3/U;

    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-direct {p1, p2, p3}, Lx3/U;-><init>(Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method private final g0(Ljava/lang/String;ZI)Lx3/U;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "Querying owned items, item type: "

    .line 4
    .line 5
    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "BillingClient"

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-boolean v2, v1, Lcom/android/billingclient/api/b;->p:Z

    .line 24
    .line 25
    iget-boolean v3, v1, Lcom/android/billingclient/api/b;->w:Z

    .line 26
    .line 27
    iget-object v4, v1, Lcom/android/billingclient/api/b;->G:Lcom/android/billingclient/api/h;

    .line 28
    .line 29
    invoke-virtual {v4}, Lcom/android/billingclient/api/h;->a()Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    iget-object v5, v1, Lcom/android/billingclient/api/b;->G:Lcom/android/billingclient/api/h;

    .line 34
    .line 35
    invoke-virtual {v5}, Lcom/android/billingclient/api/h;->b()Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    iget-object v6, v1, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 40
    .line 41
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 42
    .line 43
    .line 44
    move-result-wide v6

    .line 45
    new-instance v13, Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-direct {v13}, Landroid/os/Bundle;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v8, "9.1.0"

    .line 51
    .line 52
    iget-object v9, v1, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {v13, v8, v9, v6, v7}, Lcom/google/android/gms/internal/play_billing/Q;->c(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 55
    .line 56
    .line 57
    const/4 v6, 0x1

    .line 58
    if-eqz v2, :cond_0

    .line 59
    .line 60
    if-eqz v4, :cond_0

    .line 61
    .line 62
    const-string v2, "enablePendingPurchases"

    .line 63
    .line 64
    invoke-virtual {v13, v2, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 65
    .line 66
    .line 67
    :cond_0
    if-eqz v3, :cond_1

    .line 68
    .line 69
    if-eqz v5, :cond_1

    .line 70
    .line 71
    const-string v2, "enablePendingPurchaseForSubscriptions"

    .line 72
    .line 73
    invoke-virtual {v13, v2, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 74
    .line 75
    .line 76
    :cond_1
    const/4 v2, 0x0

    .line 77
    if-eqz p2, :cond_2

    .line 78
    .line 79
    const-string v3, "includeSuspendedSubscriptions"

    .line 80
    .line 81
    invoke-virtual {v13, v3, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 82
    .line 83
    .line 84
    :cond_2
    move-object v12, v2

    .line 85
    :goto_0
    :try_start_0
    iget-object v2, v1, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 86
    .line 87
    monitor-enter v2
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    :try_start_1
    iget-object v8, v1, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 89
    .line 90
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    if-nez v8, :cond_3

    .line 92
    .line 93
    :try_start_2
    sget-object v3, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 94
    .line 95
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->t1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 96
    .line 97
    const-string v5, "Service has been reset to null"

    .line 98
    .line 99
    const/4 v6, 0x0

    .line 100
    const/16 v2, 0x9

    .line 101
    .line 102
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/b;->f0(ILcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lx3/U;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    return-object v0

    .line 107
    :catch_0
    move-exception v0

    .line 108
    move-object v6, v0

    .line 109
    goto/16 :goto_8

    .line 110
    .line 111
    :catch_1
    move-exception v0

    .line 112
    move-object v6, v0

    .line 113
    goto/16 :goto_9

    .line 114
    .line 115
    :cond_3
    if-eqz p2, :cond_4

    .line 116
    .line 117
    iget-boolean v2, v1, Lcom/android/billingclient/api/b;->C:Z

    .line 118
    .line 119
    if-nez v2, :cond_4

    .line 120
    .line 121
    sget-object v3, Lcom/android/billingclient/api/a0;->x:Lcom/android/billingclient/api/e;

    .line 122
    .line 123
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->Y1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 124
    .line 125
    const-string v5, "Include suspended subscriptions is not supported"

    .line 126
    .line 127
    const/4 v6, 0x0

    .line 128
    const/16 v2, 0x9

    .line 129
    .line 130
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/b;->f0(ILcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lx3/U;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    return-object v0

    .line 135
    :cond_4
    iget-boolean v2, v1, Lcom/android/billingclient/api/b;->p:Z

    .line 136
    .line 137
    const/16 v3, 0x9

    .line 138
    .line 139
    if-nez v2, :cond_5

    .line 140
    .line 141
    iget-object v2, v1, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 142
    .line 143
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    const/4 v4, 0x3

    .line 148
    move-object/from16 v11, p1

    .line 149
    .line 150
    invoke-interface {v8, v4, v2, v11, v12}, Lcom/google/android/gms/internal/play_billing/j;->m0(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    goto :goto_3

    .line 155
    :cond_5
    move-object/from16 v11, p1

    .line 156
    .line 157
    iget-boolean v2, v1, Lcom/android/billingclient/api/b;->C:Z

    .line 158
    .line 159
    if-eqz v2, :cond_6

    .line 160
    .line 161
    const/16 v2, 0x1a

    .line 162
    .line 163
    :goto_1
    move v9, v2

    .line 164
    goto :goto_2

    .line 165
    :cond_6
    iget-boolean v2, v1, Lcom/android/billingclient/api/b;->B:Z

    .line 166
    .line 167
    if-eqz v2, :cond_7

    .line 168
    .line 169
    const/16 v2, 0x18

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_7
    iget-boolean v2, v1, Lcom/android/billingclient/api/b;->w:Z

    .line 173
    .line 174
    if-eqz v2, :cond_8

    .line 175
    .line 176
    const/16 v2, 0x13

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_8
    move v9, v3

    .line 180
    :goto_2
    iget-object v2, v1, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 181
    .line 182
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v10

    .line 186
    invoke-interface/range {v8 .. v13}, Lcom/google/android/gms/internal/play_billing/j;->L0(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 187
    .line 188
    .line 189
    move-result-object v2
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 190
    :goto_3
    sget-object v4, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 191
    .line 192
    const-string v5, "getPurchase()"

    .line 193
    .line 194
    const-string v7, "BillingClient"

    .line 195
    .line 196
    if-nez v2, :cond_9

    .line 197
    .line 198
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    const-string v8, "%s got null owned items list"

    .line 203
    .line 204
    invoke-static {v8, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    invoke-static {v7, v5}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->s0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 212
    .line 213
    :goto_4
    move-object v9, v4

    .line 214
    goto/16 :goto_6

    .line 215
    .line 216
    :cond_9
    invoke-static {v2, v7}, Lcom/google/android/gms/internal/play_billing/Q;->b(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 217
    .line 218
    .line 219
    move-result v8

    .line 220
    invoke-static {v2, v7}, Lcom/google/android/gms/internal/play_billing/Q;->i(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    invoke-static {}, Lcom/android/billingclient/api/e;->d()Lcom/android/billingclient/api/e$a;

    .line 225
    .line 226
    .line 227
    move-result-object v10

    .line 228
    invoke-virtual {v10, v8}, Lcom/android/billingclient/api/e$a;->d(I)Lcom/android/billingclient/api/e$a;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v10, v9}, Lcom/android/billingclient/api/e$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/e$a;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v10}, Lcom/android/billingclient/api/e$a;->a()Lcom/android/billingclient/api/e;

    .line 235
    .line 236
    .line 237
    move-result-object v9

    .line 238
    if-eqz v8, :cond_a

    .line 239
    .line 240
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    .line 242
    .line 243
    move-result-object v8

    .line 244
    filled-new-array {v5, v8}, [Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    const-string v8, "%s failed. Response code: %s"

    .line 249
    .line 250
    invoke-static {v8, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    invoke-static {v7, v5}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->N:Lcom/google/android/gms/internal/play_billing/B3;

    .line 258
    .line 259
    goto/16 :goto_6

    .line 260
    .line 261
    :cond_a
    const-string v8, "INAPP_PURCHASE_ITEM_LIST"

    .line 262
    .line 263
    invoke-virtual {v2, v8}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 264
    .line 265
    .line 266
    move-result v8

    .line 267
    if-eqz v8, :cond_f

    .line 268
    .line 269
    const-string v8, "INAPP_PURCHASE_DATA_LIST"

    .line 270
    .line 271
    invoke-virtual {v2, v8}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 272
    .line 273
    .line 274
    move-result v8

    .line 275
    if-eqz v8, :cond_f

    .line 276
    .line 277
    const-string v8, "INAPP_DATA_SIGNATURE_LIST"

    .line 278
    .line 279
    invoke-virtual {v2, v8}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 280
    .line 281
    .line 282
    move-result v8

    .line 283
    if-nez v8, :cond_b

    .line 284
    .line 285
    goto :goto_5

    .line 286
    :cond_b
    const-string v8, "INAPP_PURCHASE_ITEM_LIST"

    .line 287
    .line 288
    invoke-virtual {v2, v8}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 289
    .line 290
    .line 291
    move-result-object v8

    .line 292
    const-string v9, "INAPP_PURCHASE_DATA_LIST"

    .line 293
    .line 294
    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 295
    .line 296
    .line 297
    move-result-object v9

    .line 298
    const-string v10, "INAPP_DATA_SIGNATURE_LIST"

    .line 299
    .line 300
    invoke-virtual {v2, v10}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 301
    .line 302
    .line 303
    move-result-object v10

    .line 304
    if-nez v8, :cond_c

    .line 305
    .line 306
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    const-string v8, "Bundle returned from %s contains null SKUs list."

    .line 311
    .line 312
    invoke-static {v8, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    invoke-static {v7, v5}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->u0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 320
    .line 321
    goto :goto_4

    .line 322
    :cond_c
    if-nez v9, :cond_d

    .line 323
    .line 324
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v5

    .line 328
    const-string v8, "Bundle returned from %s contains null purchases list."

    .line 329
    .line 330
    invoke-static {v8, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v5

    .line 334
    invoke-static {v7, v5}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->v0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 338
    .line 339
    goto :goto_4

    .line 340
    :cond_d
    if-nez v10, :cond_e

    .line 341
    .line 342
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    const-string v8, "Bundle returned from %s contains null signatures list."

    .line 347
    .line 348
    invoke-static {v8, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v5

    .line 352
    invoke-static {v7, v5}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->w0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 356
    .line 357
    goto/16 :goto_4

    .line 358
    .line 359
    :cond_e
    sget-object v9, Lcom/android/billingclient/api/a0;->i:Lcom/android/billingclient/api/e;

    .line 360
    .line 361
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->r:Lcom/google/android/gms/internal/play_billing/B3;

    .line 362
    .line 363
    goto :goto_6

    .line 364
    :cond_f
    :goto_5
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v5

    .line 368
    const-string v8, "Bundle returned from %s doesn\'t contain required fields."

    .line 369
    .line 370
    invoke-static {v8, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v5

    .line 374
    invoke-static {v7, v5}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    sget-object v5, Lcom/google/android/gms/internal/play_billing/B3;->t0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 378
    .line 379
    goto/16 :goto_4

    .line 380
    .line 381
    :goto_6
    sget-object v7, Lcom/android/billingclient/api/a0;->i:Lcom/android/billingclient/api/e;

    .line 382
    .line 383
    if-eq v9, v7, :cond_10

    .line 384
    .line 385
    move-object v4, v5

    .line 386
    const-string v5, "Purchase bundle invalid"

    .line 387
    .line 388
    const/4 v6, 0x0

    .line 389
    const/16 v2, 0x9

    .line 390
    .line 391
    move-object v3, v9

    .line 392
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/b;->f0(ILcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lx3/U;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    return-object v0

    .line 397
    :cond_10
    move-object v5, v4

    .line 398
    const-string v4, "INAPP_PURCHASE_ITEM_LIST"

    .line 399
    .line 400
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 401
    .line 402
    .line 403
    move-result-object v4

    .line 404
    const-string v7, "INAPP_PURCHASE_DATA_LIST"

    .line 405
    .line 406
    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 407
    .line 408
    .line 409
    move-result-object v7

    .line 410
    const-string v8, "INAPP_DATA_SIGNATURE_LIST"

    .line 411
    .line 412
    invoke-virtual {v2, v8}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 413
    .line 414
    .line 415
    move-result-object v8

    .line 416
    const/4 v9, 0x0

    .line 417
    move v10, v9

    .line 418
    :goto_7
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 419
    .line 420
    .line 421
    move-result v11

    .line 422
    if-ge v9, v11, :cond_12

    .line 423
    .line 424
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v11

    .line 428
    check-cast v11, Ljava/lang/String;

    .line 429
    .line 430
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v12

    .line 434
    check-cast v12, Ljava/lang/String;

    .line 435
    .line 436
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v14

    .line 440
    check-cast v14, Ljava/lang/String;

    .line 441
    .line 442
    invoke-static {v14}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v14

    .line 446
    const-string v15, "Sku is owned: "

    .line 447
    .line 448
    const-string v6, "BillingClient"

    .line 449
    .line 450
    invoke-virtual {v15, v14}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v14

    .line 454
    invoke-static {v6, v14}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    :try_start_3
    new-instance v6, Lx3/A;

    .line 458
    .line 459
    invoke-direct {v6, v11, v12}, Lx3/A;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    iget-object v11, v1, Lcom/android/billingclient/api/b;->J:Lcom/google/android/gms/internal/play_billing/X;

    .line 463
    .line 464
    invoke-virtual {v11}, Ljava/util/AbstractCollection;->isEmpty()Z
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 465
    .line 466
    .line 467
    invoke-virtual {v6}, Lx3/A;->j()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v11

    .line 471
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 472
    .line 473
    .line 474
    move-result v11

    .line 475
    if-eqz v11, :cond_11

    .line 476
    .line 477
    const-string v10, "BillingClient"

    .line 478
    .line 479
    const-string v11, "BUG: empty/null token!"

    .line 480
    .line 481
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    const/4 v10, 0x1

    .line 485
    :cond_11
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    add-int/lit8 v9, v9, 0x1

    .line 489
    .line 490
    const/4 v6, 0x1

    .line 491
    goto :goto_7

    .line 492
    :catch_2
    move-exception v0

    .line 493
    move-object v6, v0

    .line 494
    sget-object v3, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 495
    .line 496
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->p0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 497
    .line 498
    const-string v5, "Got an exception trying to decode the purchase!"

    .line 499
    .line 500
    const/16 v2, 0x9

    .line 501
    .line 502
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/b;->f0(ILcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lx3/U;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    return-object v0

    .line 507
    :cond_12
    if-eqz v10, :cond_13

    .line 508
    .line 509
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->Q:Lcom/google/android/gms/internal/play_billing/B3;

    .line 510
    .line 511
    invoke-direct {v1, v4, v3, v5}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 512
    .line 513
    .line 514
    :cond_13
    const-string v3, "INAPP_CONTINUATION_TOKEN"

    .line 515
    .line 516
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v12

    .line 520
    invoke-static {v12}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v2

    .line 524
    const-string v3, "Continuation token: "

    .line 525
    .line 526
    const-string v4, "BillingClient"

    .line 527
    .line 528
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 536
    .line 537
    .line 538
    move-result v2

    .line 539
    if-eqz v2, :cond_14

    .line 540
    .line 541
    new-instance v2, Lx3/U;

    .line 542
    .line 543
    sget-object v3, Lcom/android/billingclient/api/a0;->i:Lcom/android/billingclient/api/e;

    .line 544
    .line 545
    invoke-direct {v2, v3, v0}, Lx3/U;-><init>(Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 546
    .line 547
    .line 548
    return-object v2

    .line 549
    :cond_14
    const/4 v6, 0x1

    .line 550
    goto/16 :goto_0

    .line 551
    .line 552
    :catchall_0
    move-exception v0

    .line 553
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 554
    :try_start_5
    throw v0
    :try_end_5
    .catch Landroid/os/DeadObjectException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 555
    :goto_8
    sget-object v3, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 556
    .line 557
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->q0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 558
    .line 559
    const-string v5, "Got exception trying to get purchases try to reconnect"

    .line 560
    .line 561
    const/16 v2, 0x9

    .line 562
    .line 563
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/b;->f0(ILcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lx3/U;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    return-object v0

    .line 568
    :goto_9
    sget-object v3, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 569
    .line 570
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->q0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 571
    .line 572
    const-string v5, "Got exception trying to get purchases try to reconnect"

    .line 573
    .line 574
    const/16 v2, 0x9

    .line 575
    .line 576
    move-object/from16 v1, p0

    .line 577
    .line 578
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/b;->f0(ILcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lx3/U;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    return-object v0
.end method

.method private h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V
    .locals 2

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/Y;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/I3;->r:Lcom/google/android/gms/internal/play_billing/I3;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p1, p2, p3, v1, v0}, Lcom/android/billingclient/api/Y;->b(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/I3;)Lcom/google/android/gms/internal/play_billing/u3;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/b;->p0(Lcom/google/android/gms/internal/play_billing/u3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    const-string p2, "BillingClient"

    .line 16
    .line 17
    const-string p3, "Unable to log."

    .line 18
    .line 19
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private final i0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;J)V
    .locals 4

    .line 1
    const-string p2, "Unable to log."

    .line 2
    .line 3
    const-string v0, "BillingClient"

    .line 4
    .line 5
    :try_start_0
    sget v1, Lcom/android/billingclient/api/Y;->a:I

    .line 6
    .line 7
    sget-object v1, Lcom/google/android/gms/internal/play_billing/I3;->r:Lcom/google/android/gms/internal/play_billing/I3;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {p1, v2, p3, v3, v1}, Lcom/android/billingclient/api/Y;->b(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/I3;)Lcom/google/android/gms/internal/play_billing/u3;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    :try_start_1
    iget-object p3, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 16
    .line 17
    iget v1, p0, Lcom/android/billingclient/api/b;->m:I

    .line 18
    .line 19
    invoke-interface {p3, p1, v1, p4, p5}, Lcom/android/billingclient/api/Z;->i(Lcom/google/android/gms/internal/play_billing/u3;IJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_2
    invoke-static {v0, p2, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catchall_1
    move-exception p1

    .line 29
    invoke-static {v0, p2, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private final j0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/Y;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/I3;->r:Lcom/google/android/gms/internal/play_billing/I3;

    .line 4
    .line 5
    invoke-static {p1, p2, p3, p4, v0}, Lcom/android/billingclient/api/Y;->b(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/I3;)Lcom/google/android/gms/internal/play_billing/u3;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/b;->p0(Lcom/google/android/gms/internal/play_billing/u3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    const-string p2, "BillingClient"

    .line 15
    .line 16
    const-string p3, "Unable to log."

    .line 17
    .line 18
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private k(Landroid/content/Context;Lx3/C;Lcom/android/billingclient/api/h;Ljava/lang/String;Lcom/android/billingclient/api/Z;Lcom/android/billingclient/api/a$a;)V
    .locals 9

    .line 1
    const-string v1, "BillingClient"

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/P3;->M()Lcom/google/android/gms/internal/play_billing/N3;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2, p4}, Lcom/google/android/gms/internal/play_billing/N3;->C(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 14
    .line 15
    .line 16
    iget-object p4, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz p4, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2, p4}, Lcom/google/android/gms/internal/play_billing/N3;->D(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p4, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p4

    .line 29
    invoke-virtual {v2, p4}, Lcom/google/android/gms/internal/play_billing/N3;->u(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 30
    .line 31
    .line 32
    iget-object p4, p0, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 33
    .line 34
    invoke-virtual {p4}, Ljava/lang/Long;->longValue()J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    invoke-virtual {v2, v3, v4}, Lcom/google/android/gms/internal/play_billing/N3;->q(J)Lcom/google/android/gms/internal/play_billing/N3;

    .line 39
    .line 40
    .line 41
    iget-boolean p4, p6, Lcom/android/billingclient/api/a$a;->l:Z

    .line 42
    .line 43
    invoke-virtual {v2, p4}, Lcom/google/android/gms/internal/play_billing/N3;->B(Z)Lcom/google/android/gms/internal/play_billing/N3;

    .line 44
    .line 45
    .line 46
    sget p4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 47
    .line 48
    invoke-virtual {v2, p4}, Lcom/google/android/gms/internal/play_billing/N3;->n(I)Lcom/google/android/gms/internal/play_billing/N3;

    .line 49
    .line 50
    .line 51
    const-wide/32 v3, 0x373637b7

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v3, v4}, Lcom/google/android/gms/internal/play_billing/N3;->t(J)Lcom/google/android/gms/internal/play_billing/N3;

    .line 55
    .line 56
    .line 57
    invoke-static {v2, p1}, Lcom/android/billingclient/api/b;->e0(Lcom/google/android/gms/internal/play_billing/N3;Landroid/content/Context;)V

    .line 58
    .line 59
    .line 60
    :try_start_0
    iget-object p1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iget-object p4, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 67
    .line 68
    invoke-virtual {p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p4

    .line 72
    const/4 v0, 0x0

    .line 73
    invoke-virtual {p1, p4, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iget p1, p1, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 78
    .line 79
    invoke-virtual {v2, p1}, Lcom/google/android/gms/internal/play_billing/N3;->o(I)Lcom/google/android/gms/internal/play_billing/N3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :catchall_0
    move-exception v0

    .line 84
    move-object p1, v0

    .line 85
    const-string p4, "Error getting app version code."

    .line 86
    .line 87
    invoke-static {v1, p4, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :goto_0
    if-eqz p5, :cond_1

    .line 91
    .line 92
    iput-object p5, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_1
    iget-object p1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 96
    .line 97
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 98
    .line 99
    .line 100
    move-result-object p4

    .line 101
    check-cast p4, Lcom/google/android/gms/internal/play_billing/P3;

    .line 102
    .line 103
    new-instance p5, Lcom/android/billingclient/api/g0;

    .line 104
    .line 105
    invoke-direct {p5, p1, p4}, Lcom/android/billingclient/api/g0;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/P3;)V

    .line 106
    .line 107
    .line 108
    iput-object p5, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 109
    .line 110
    :goto_1
    if-nez p2, :cond_2

    .line 111
    .line 112
    const-string p1, "Billing client should have a valid listener but the provided is null."

    .line 113
    .line 114
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_2
    iget-object v3, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 118
    .line 119
    iget-object v8, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 120
    .line 121
    new-instance v2, Lcom/android/billingclient/api/y0;

    .line 122
    .line 123
    const/4 v6, 0x0

    .line 124
    const/4 v7, 0x0

    .line 125
    const/4 v5, 0x0

    .line 126
    move-object v4, p2

    .line 127
    invoke-direct/range {v2 .. v8}, Lcom/android/billingclient/api/y0;-><init>(Landroid/content/Context;Lx3/C;Lx3/Q;Lx3/E;Lx3/s;Lcom/android/billingclient/api/Z;)V

    .line 128
    .line 129
    .line 130
    iput-object v2, p0, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    .line 131
    .line 132
    iput-object p3, p0, Lcom/android/billingclient/api/b;->G:Lcom/android/billingclient/api/h;

    .line 133
    .line 134
    iget-object p1, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 135
    .line 136
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    iget-boolean p1, p6, Lcom/android/billingclient/api/a$a;->l:Z

    .line 140
    .line 141
    iput-boolean p1, p0, Lcom/android/billingclient/api/b;->H:Z

    .line 142
    .line 143
    return-void
.end method

.method private final k0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;JZ)V
    .locals 2

    .line 1
    :try_start_0
    sget p2, Lcom/android/billingclient/api/Y;->a:I

    .line 2
    .line 3
    sget-object p2, Lcom/google/android/gms/internal/play_billing/I3;->r:Lcom/google/android/gms/internal/play_billing/I3;

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {p1, v0, p3, v1, p2}, Lcom/android/billingclient/api/Y;->b(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/I3;)Lcom/google/android/gms/internal/play_billing/u3;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1, p4, p5, p6}, Lcom/android/billingclient/api/b;->q0(Lcom/google/android/gms/internal/play_billing/u3;JZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    const-string p2, "BillingClient"

    .line 17
    .line 18
    const-string p3, "Unable to log."

    .line 19
    .line 20
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private l(Landroid/content/Context;Lx3/C;Lcom/android/billingclient/api/h;Lx3/E;Lx3/s;Ljava/lang/String;Lcom/android/billingclient/api/Z;Lcom/android/billingclient/api/a$a;)V
    .locals 11

    .line 1
    move-object/from16 v1, p7

    .line 2
    .line 3
    move-object/from16 v2, p8

    .line 4
    .line 5
    const-string v3, "BillingClient"

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/P3;->M()Lcom/google/android/gms/internal/play_billing/N3;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    move-object/from16 v0, p6

    .line 18
    .line 19
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/play_billing/N3;->C(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/play_billing/N3;->D(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/play_billing/N3;->u(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/N3;

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 41
    .line 42
    .line 43
    move-result-wide v5

    .line 44
    invoke-virtual {v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/N3;->q(J)Lcom/google/android/gms/internal/play_billing/N3;

    .line 45
    .line 46
    .line 47
    iget-boolean v0, v2, Lcom/android/billingclient/api/a$a;->l:Z

    .line 48
    .line 49
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/play_billing/N3;->B(Z)Lcom/google/android/gms/internal/play_billing/N3;

    .line 50
    .line 51
    .line 52
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 53
    .line 54
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/play_billing/N3;->n(I)Lcom/google/android/gms/internal/play_billing/N3;

    .line 55
    .line 56
    .line 57
    const-wide/32 v5, 0x373637b7

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v5, v6}, Lcom/google/android/gms/internal/play_billing/N3;->t(J)Lcom/google/android/gms/internal/play_billing/N3;

    .line 61
    .line 62
    .line 63
    invoke-static {v4, p1}, Lcom/android/billingclient/api/b;->e0(Lcom/google/android/gms/internal/play_billing/N3;Landroid/content/Context;)V

    .line 64
    .line 65
    .line 66
    const/4 p1, 0x0

    .line 67
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-object v5, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 74
    .line 75
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-virtual {v0, v5, p1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iget v0, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 84
    .line 85
    invoke-virtual {v4, v0}, Lcom/google/android/gms/internal/play_billing/N3;->o(I)Lcom/google/android/gms/internal/play_billing/N3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catchall_0
    move-exception v0

    .line 90
    const-string v5, "Error getting app version code."

    .line 91
    .line 92
    invoke-static {v3, v5, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    :goto_0
    if-eqz v1, :cond_1

    .line 96
    .line 97
    iput-object v1, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 101
    .line 102
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Lcom/google/android/gms/internal/play_billing/P3;

    .line 107
    .line 108
    new-instance v4, Lcom/android/billingclient/api/g0;

    .line 109
    .line 110
    invoke-direct {v4, v0, v1}, Lcom/android/billingclient/api/g0;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/P3;)V

    .line 111
    .line 112
    .line 113
    iput-object v4, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 114
    .line 115
    :goto_1
    if-nez p2, :cond_2

    .line 116
    .line 117
    const-string v0, "Billing client should have a valid listener but the provided is null."

    .line 118
    .line 119
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    :cond_2
    new-instance v4, Lcom/android/billingclient/api/y0;

    .line 123
    .line 124
    iget-object v5, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 125
    .line 126
    const/4 v7, 0x0

    .line 127
    iget-object v10, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 128
    .line 129
    move-object v6, p2

    .line 130
    move-object v8, p4

    .line 131
    move-object/from16 v9, p5

    .line 132
    .line 133
    invoke-direct/range {v4 .. v10}, Lcom/android/billingclient/api/y0;-><init>(Landroid/content/Context;Lx3/C;Lx3/Q;Lx3/E;Lx3/s;Lcom/android/billingclient/api/Z;)V

    .line 134
    .line 135
    .line 136
    iput-object v4, p0, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    .line 137
    .line 138
    iput-object p3, p0, Lcom/android/billingclient/api/b;->G:Lcom/android/billingclient/api/h;

    .line 139
    .line 140
    if-eqz p4, :cond_3

    .line 141
    .line 142
    const/4 p1, 0x1

    .line 143
    :cond_3
    iput-boolean p1, p0, Lcom/android/billingclient/api/b;->I:Z

    .line 144
    .line 145
    iget-boolean p1, v2, Lcom/android/billingclient/api/a$a;->l:Z

    .line 146
    .line 147
    iput-boolean p1, p0, Lcom/android/billingclient/api/b;->H:Z

    .line 148
    .line 149
    return-void
.end method

.method private final l0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;JZ)V
    .locals 1

    .line 1
    :try_start_0
    sget p2, Lcom/android/billingclient/api/Y;->a:I

    .line 2
    .line 3
    sget-object p2, Lcom/google/android/gms/internal/play_billing/I3;->r:Lcom/google/android/gms/internal/play_billing/I3;

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    invoke-static {p1, v0, p3, p4, p2}, Lcom/android/billingclient/api/Y;->b(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/I3;)Lcom/google/android/gms/internal/play_billing/u3;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-direct {p0, p1, p5, p6, p7}, Lcom/android/billingclient/api/b;->q0(Lcom/google/android/gms/internal/play_billing/u3;JZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    const-string p2, "BillingClient"

    .line 16
    .line 17
    const-string p3, "Unable to log."

    .line 18
    .line 19
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static synthetic m(Lcom/android/billingclient/api/b;Lx3/j;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/b;->H(Lx3/j;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
.end method

.method private m0(I)V
    .locals 2

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/Y;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/I3;->r:Lcom/google/android/gms/internal/play_billing/I3;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/android/billingclient/api/Y;->c(ILcom/google/android/gms/internal/play_billing/I3;)Lcom/google/android/gms/internal/play_billing/y3;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/b;->r0(Lcom/google/android/gms/internal/play_billing/y3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    const-string v0, "BillingClient"

    .line 15
    .line 16
    const-string v1, "Unable to log."

    .line 17
    .line 18
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method static bridge synthetic n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    return-object p0
.end method

.method private final n0(Lx3/q;Ljava/lang/String;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0, p5, p6}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    const/4 p5, 0x4

    .line 7
    invoke-static {p6}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p6

    .line 11
    invoke-direct {p0, p4, p5, p3, p6}, Lcom/android/billingclient/api/b;->j0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p3, p2}, Lx3/q;->a(Lcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method static bridge synthetic o(Lcom/android/billingclient/api/b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    return-object p0
.end method

.method private final o0(Lx3/j;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/Exception;)V
    .locals 2

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "getBillingConfig got an exception."

    .line 4
    .line 5
    invoke-static {v0, v1, p4}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0xd

    .line 9
    .line 10
    invoke-static {p4}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    invoke-direct {p0, p3, v0, p2, p4}, Lcom/android/billingclient/api/b;->j0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-interface {p1, p2, p3}, Lx3/j;->a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/c;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method static bridge synthetic p(Lcom/android/billingclient/api/b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    return-object p0
.end method

.method private final p0(Lcom/google/android/gms/internal/play_billing/u3;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 2
    .line 3
    iget v1, p0, Lcom/android/billingclient/api/b;->m:I

    .line 4
    .line 5
    invoke-interface {v0, p1, v1}, Lcom/android/billingclient/api/Z;->l(Lcom/google/android/gms/internal/play_billing/u3;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    const-string v0, "BillingClient"

    .line 11
    .line 12
    const-string v1, "Unable to log."

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private final q0(Lcom/google/android/gms/internal/play_billing/u3;JZ)V
    .locals 6

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 2
    .line 3
    iget v2, p0, Lcom/android/billingclient/api/b;->m:I

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    move-wide v3, p2

    .line 7
    move v5, p4

    .line 8
    invoke-interface/range {v0 .. v5}, Lcom/android/billingclient/api/Z;->f(Lcom/google/android/gms/internal/play_billing/u3;IJZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    move-object p1, v0

    .line 14
    const-string p2, "BillingClient"

    .line 15
    .line 16
    const-string p3, "Unable to log."

    .line 17
    .line 18
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method static r(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;
    .locals 2

    .line 1
    :try_start_0
    invoke-interface {p5, p0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    long-to-double p1, p1

    .line 6
    new-instance p5, Lx3/G;

    .line 7
    .line 8
    invoke-direct {p5, p0, p3}, Lx3/G;-><init>(Ljava/util/concurrent/Future;Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    const-wide v0, 0x3fee666666666666L    # 0.95

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    mul-double/2addr p1, v0

    .line 17
    double-to-long p1, p1

    .line 18
    invoke-virtual {p4, p5, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    const-string p1, "BillingClient"

    .line 24
    .line 25
    const-string p2, "Async task throws exception!"

    .line 26
    .line 27
    invoke-static {p1, p2, p0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    return-object p0
.end method

.method private final r0(Lcom/google/android/gms/internal/play_billing/y3;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    .line 2
    .line 3
    iget v1, p0, Lcom/android/billingclient/api/b;->m:I

    .line 4
    .line 5
    invoke-interface {v0, p1, v1}, Lcom/android/billingclient/api/Z;->g(Lcom/google/android/gms/internal/play_billing/y3;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    const-string v0, "BillingClient"

    .line 11
    .line 12
    const-string v1, "Unable to log."

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic s(Lcom/android/billingclient/api/b;Lx3/q;Lx3/p;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->O:Lcom/google/android/gms/internal/play_billing/B3;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/a0;->k:Lcom/android/billingclient/api/e;

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    invoke-direct {p0, v0, v2, v1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2}, Lx3/p;->a()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p1, v1, p0}, Lx3/q;->a(Lcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private final s0(Lcom/google/android/gms/internal/play_billing/B3;Lcom/android/billingclient/api/e;I)V
    .locals 3

    .line 1
    :try_start_0
    sget v0, Lcom/android/billingclient/api/Y;->a:I

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/play_billing/I3;->r:Lcom/google/android/gms/internal/play_billing/I3;

    .line 4
    .line 5
    const/4 v1, 0x6

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {p1, v1, p2, v2, v0}, Lcom/android/billingclient/api/Y;->b(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/I3;)Lcom/google/android/gms/internal/play_billing/u3;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/c2;->s()Lcom/google/android/gms/internal/play_billing/a2;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/google/android/gms/internal/play_billing/s3;

    .line 16
    .line 17
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/x4;->C()Lcom/google/android/gms/internal/play_billing/v4;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-lez p3, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/play_billing/v4;->n(Z)Lcom/google/android/gms/internal/play_billing/v4;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/v4;->o(I)Lcom/google/android/gms/internal/play_billing/v4;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/play_billing/s3;->q(Lcom/google/android/gms/internal/play_billing/v4;)Lcom/google/android/gms/internal/play_billing/s3;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/google/android/gms/internal/play_billing/u3;

    .line 40
    .line 41
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/b;->p0(Lcom/google/android/gms/internal/play_billing/u3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    const-string p2, "BillingClient"

    .line 47
    .line 48
    const-string p3, "Unable to log."

    .line 49
    .line 50
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public static synthetic t(Lcom/android/billingclient/api/b;Lx3/B;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->O:Lcom/google/android/gms/internal/play_billing/B3;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/a0;->k:Lcom/android/billingclient/api/e;

    .line 4
    .line 5
    const/16 v2, 0x9

    .line 6
    .line 7
    invoke-direct {p0, v0, v2, v1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p1, v1, p0}, Lx3/B;->a(Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private final t0(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/android/billingclient/api/b;->b:I

    .line 5
    .line 6
    const/4 v2, 0x3

    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v1, "BillingClient"

    .line 14
    .line 15
    iget v2, p0, Lcom/android/billingclient/api/b;->b:I

    .line 16
    .line 17
    invoke-static {v2}, Lcom/android/billingclient/api/b;->A0(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {p1}, Lcom/android/billingclient/api/b;->A0(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    new-instance v4, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v5, "Setting clientState from "

    .line 31
    .line 32
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, " to "

    .line 39
    .line 40
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iput p1, p0, Lcom/android/billingclient/api/b;->b:I

    .line 54
    .line 55
    monitor-exit v0

    .line 56
    return-void

    .line 57
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    throw p1
.end method

.method public static synthetic u(Lcom/android/billingclient/api/b;Lx3/j;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->O:Lcom/google/android/gms/internal/play_billing/B3;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/a0;->k:Lcom/android/billingclient/api/e;

    .line 4
    .line 5
    const/16 v2, 0xd

    .line 6
    .line 7
    invoke-direct {p0, v0, v2, v1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    invoke-interface {p1, v1, p0}, Lx3/j;->a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/c;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private final declared-synchronized u0()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->L:Ljava/util/concurrent/ExecutorService;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/android/billingclient/api/b;->L:Ljava/util/concurrent/ExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw v0
.end method

.method public static synthetic v(Lcom/android/billingclient/api/b;Lx3/c;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->O:Lcom/google/android/gms/internal/play_billing/B3;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/a0;->k:Lcom/android/billingclient/api/e;

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    invoke-direct {p0, v0, v2, v1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v1}, Lx3/c;->a(Lcom/android/billingclient/api/e;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private final v0(Lx3/i;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->z0()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-direct {p0, p2}, Lcom/android/billingclient/api/b;->D(I)Lcom/android/billingclient/api/e;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    monitor-exit v0

    .line 15
    goto/16 :goto_4

    .line 16
    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto/16 :goto_5

    .line 19
    .line 20
    :cond_0
    iget v1, p0, Lcom/android/billingclient/api/b;->b:I

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    const-string v1, "BillingClient"

    .line 26
    .line 27
    const-string v2, "Client is already in the process of connecting to billing service."

    .line 28
    .line 29
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->b0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 33
    .line 34
    sget-object v2, Lcom/android/billingclient/api/a0;->d:Lcom/android/billingclient/api/e;

    .line 35
    .line 36
    invoke-direct {p0, v1, v2, p2}, Lcom/android/billingclient/api/b;->s0(Lcom/google/android/gms/internal/play_billing/B3;Lcom/android/billingclient/api/e;I)V

    .line 37
    .line 38
    .line 39
    monitor-exit v0

    .line 40
    :goto_0
    move-object p2, v2

    .line 41
    goto/16 :goto_4

    .line 42
    .line 43
    :cond_1
    iget v1, p0, Lcom/android/billingclient/api/b;->b:I

    .line 44
    .line 45
    const/4 v3, 0x3

    .line 46
    if-ne v1, v3, :cond_2

    .line 47
    .line 48
    const-string v1, "BillingClient"

    .line 49
    .line 50
    const-string v2, "Client was already closed and can\'t be reused. Please create another instance."

    .line 51
    .line 52
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->c0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 56
    .line 57
    sget-object v2, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 58
    .line 59
    invoke-direct {p0, v1, v2, p2}, Lcom/android/billingclient/api/b;->s0(Lcom/google/android/gms/internal/play_billing/B3;Lcom/android/billingclient/api/e;I)V

    .line 60
    .line 61
    .line 62
    monitor-exit v0

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    invoke-direct {p0, v2}, Lcom/android/billingclient/api/b;->t0(I)V

    .line 65
    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    if-nez p2, :cond_3

    .line 69
    .line 70
    iput-object p1, p0, Lcom/android/billingclient/api/b;->K:Lx3/i;

    .line 71
    .line 72
    move p2, v1

    .line 73
    :cond_3
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->w0()V

    .line 74
    .line 75
    .line 76
    const-string v3, "BillingClient"

    .line 77
    .line 78
    const-string v4, "Starting in-app billing setup."

    .line 79
    .line 80
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v3, Lcom/android/billingclient/api/I;

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    invoke-direct {v3, p0, p1, p2, v4}, Lcom/android/billingclient/api/I;-><init>(Lcom/android/billingclient/api/b;Lx3/i;ILx3/H;)V

    .line 87
    .line 88
    .line 89
    iput-object v3, p0, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;

    .line 90
    .line 91
    iget-object v3, p0, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;

    .line 92
    .line 93
    invoke-virtual {v3}, Lcom/android/billingclient/api/I;->f()V

    .line 94
    .line 95
    .line 96
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    new-instance v0, Landroid/content/Intent;

    .line 98
    .line 99
    const-string v3, "com.android.vending.billing.InAppBillingService.BIND"

    .line 100
    .line 101
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    const-string v3, "com.android.vending"

    .line 105
    .line 106
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 107
    .line 108
    .line 109
    iget-object v3, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 110
    .line 111
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v3, v0, v1}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    if-eqz v3, :cond_a

    .line 120
    .line 121
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-nez v5, :cond_a

    .line 126
    .line 127
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    check-cast v3, Landroid/content/pm/ResolveInfo;

    .line 132
    .line 133
    iget-object v3, v3, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 134
    .line 135
    if-eqz v3, :cond_9

    .line 136
    .line 137
    iget-object v5, v3, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v3, v3, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 140
    .line 141
    const-string v6, "com.android.vending"

    .line 142
    .line 143
    invoke-static {v5, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    if-eqz v6, :cond_8

    .line 148
    .line 149
    if-eqz v3, :cond_8

    .line 150
    .line 151
    new-instance v6, Landroid/content/ComponentName;

    .line 152
    .line 153
    invoke-direct {v6, v5, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    new-instance v3, Landroid/content/Intent;

    .line 157
    .line 158
    invoke-direct {v3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3, v6}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 165
    .line 166
    const-string v5, "playBillingLibraryVersion"

    .line 167
    .line 168
    invoke-virtual {v3, v5, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 169
    .line 170
    .line 171
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 172
    .line 173
    monitor-enter v0

    .line 174
    :try_start_1
    iget v5, p0, Lcom/android/billingclient/api/b;->b:I

    .line 175
    .line 176
    const/4 v6, 0x2

    .line 177
    if-ne v5, v6, :cond_4

    .line 178
    .line 179
    invoke-direct {p0, p2}, Lcom/android/billingclient/api/b;->D(I)Lcom/android/billingclient/api/e;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    monitor-exit v0

    .line 184
    goto/16 :goto_4

    .line 185
    .line 186
    :catchall_1
    move-exception p1

    .line 187
    goto :goto_2

    .line 188
    :cond_4
    iget v5, p0, Lcom/android/billingclient/api/b;->b:I

    .line 189
    .line 190
    if-eq v5, v2, :cond_5

    .line 191
    .line 192
    const-string v1, "BillingClient"

    .line 193
    .line 194
    const-string v2, "Client state no longer CONNECTING, returning service disconnected."

    .line 195
    .line 196
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->r1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 200
    .line 201
    sget-object v2, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 202
    .line 203
    invoke-direct {p0, v1, v2, p2}, Lcom/android/billingclient/api/b;->s0(Lcom/google/android/gms/internal/play_billing/B3;Lcom/android/billingclient/api/e;I)V

    .line 204
    .line 205
    .line 206
    monitor-exit v0

    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :cond_5
    iget-object v5, p0, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;

    .line 210
    .line 211
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 212
    if-lez p2, :cond_6

    .line 213
    .line 214
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 215
    .line 216
    const/16 v6, 0x1d

    .line 217
    .line 218
    if-lt v0, v6, :cond_6

    .line 219
    .line 220
    iget-object v0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->q()Ljava/util/concurrent/ExecutorService;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    invoke-static {v0, v3, v2, v6, v5}, Lx3/h;->a(Landroid/content/Context;Landroid/content/Intent;ILjava/util/concurrent/Executor;Landroid/content/ServiceConnection;)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    goto :goto_1

    .line 231
    :cond_6
    iget-object v0, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 232
    .line 233
    invoke-virtual {v0, v3, v5, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    :goto_1
    if-eqz v0, :cond_7

    .line 238
    .line 239
    const-string p2, "BillingClient"

    .line 240
    .line 241
    const-string v0, "Service was bonded successfully."

    .line 242
    .line 243
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    move-object p2, v4

    .line 247
    goto :goto_4

    .line 248
    :cond_7
    const-string v0, "BillingClient"

    .line 249
    .line 250
    const-string v2, "Connection to Billing service is blocked."

    .line 251
    .line 252
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->d0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 253
    .line 254
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    goto :goto_3

    .line 258
    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 259
    throw p1

    .line 260
    :cond_8
    const-string v0, "BillingClient"

    .line 261
    .line 262
    const-string v2, "The device doesn\'t have valid Play Store."

    .line 263
    .line 264
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->e0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 265
    .line 266
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    goto :goto_3

    .line 270
    :cond_9
    const-string v0, "BillingClient"

    .line 271
    .line 272
    const-string v2, "The device doesn\'t have valid Play Store."

    .line 273
    .line 274
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->e0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 275
    .line 276
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_a
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->f0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 281
    .line 282
    :goto_3
    invoke-direct {p0, v1}, Lcom/android/billingclient/api/b;->t0(I)V

    .line 283
    .line 284
    .line 285
    const-string v0, "BillingClient"

    .line 286
    .line 287
    const-string v1, "Billing service unavailable on device."

    .line 288
    .line 289
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    sget-object v0, Lcom/android/billingclient/api/a0;->b:Lcom/android/billingclient/api/e;

    .line 293
    .line 294
    invoke-direct {p0, v3, v0, p2}, Lcom/android/billingclient/api/b;->s0(Lcom/google/android/gms/internal/play_billing/B3;Lcom/android/billingclient/api/e;I)V

    .line 295
    .line 296
    .line 297
    move-object p2, v0

    .line 298
    :goto_4
    if-eqz p2, :cond_b

    .line 299
    .line 300
    invoke-interface {p1, p2}, Lx3/i;->a(Lcom/android/billingclient/api/e;)V

    .line 301
    .line 302
    .line 303
    :cond_b
    return-void

    .line 304
    :goto_5
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 305
    throw p1
.end method

.method static bridge synthetic w(Lcom/android/billingclient/api/b;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/android/billingclient/api/b;->b:I

    return p0
.end method

.method private final w0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_1
    iget-object v2, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 14
    .line 15
    .line 16
    :try_start_2
    iput-object v1, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 17
    .line 18
    iput-object v1, p0, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :catchall_1
    move-exception v2

    .line 24
    :try_start_3
    const-string v3, "BillingClient"

    .line 25
    .line 26
    const-string v4, "There was an exception while unbinding service!"

    .line 27
    .line 28
    invoke-static {v3, v4, v2}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 29
    .line 30
    .line 31
    :try_start_4
    iput-object v1, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 32
    .line 33
    iput-object v1, p0, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_2
    move-exception v2

    .line 37
    iput-object v1, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 38
    .line 39
    iput-object v1, p0, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;

    .line 40
    .line 41
    throw v2

    .line 42
    :cond_0
    :goto_0
    monitor-exit v0

    .line 43
    return-void

    .line 44
    :goto_1
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 45
    throw v1
.end method

.method static bridge synthetic x(Lcom/android/billingclient/api/b;Ljava/lang/String;ZI)Lx3/U;
    .locals 0

    .line 1
    const/16 p3, 0x9

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/android/billingclient/api/b;->g0(Ljava/lang/String;ZI)Lx3/U;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final x0(J)Z
    .locals 3

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    :try_start_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v2, 0x1d

    .line 6
    .line 7
    if-ge v1, v2, :cond_0

    .line 8
    .line 9
    const-wide/16 p1, 0x0

    .line 10
    .line 11
    :cond_0
    const/4 v1, 0x1

    .line 12
    invoke-direct {p0, v1}, Lcom/android/billingclient/api/b;->F(I)Lcom/google/android/gms/internal/play_billing/O0;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 17
    .line 18
    invoke-interface {v1, p1, p2, v2}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/android/billingclient/api/e;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-nez p2, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    new-instance p2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v1, "Reconnection succeeded with result: "

    .line 40
    .line 41
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :catch_0
    move-exception p1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    new-instance p2, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v1, "Reconnection failed with result: "

    .line 67
    .line 68
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :goto_0
    instance-of p2, p1, Ljava/lang/InterruptedException;

    .line 83
    .line 84
    if-eqz p2, :cond_2

    .line 85
    .line 86
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p2}, Ljava/lang/Thread;->interrupt()V

    .line 91
    .line 92
    .line 93
    :cond_2
    const-string p2, "Error during reconnection attempt: "

    .line 94
    .line 95
    invoke-static {v0, p2, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    :goto_1
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->z0()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    return p1
.end method

.method static bridge synthetic y(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    return-void
.end method

.method private final y0(J)Z
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->N:Lcom/google/android/gms/internal/play_billing/G;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/D;->b(Lcom/google/android/gms/internal/play_billing/G;)Lcom/google/android/gms/internal/play_billing/D;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {}, Lcom/android/billingclient/api/f0;->a()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v0, 0x1

    .line 12
    move-wide v4, p1

    .line 13
    move v3, v0

    .line 14
    :goto_0
    const-string v6, "BillingClient"

    .line 15
    .line 16
    if-gt v3, v2, :cond_5

    .line 17
    .line 18
    const-wide/16 v7, 0x0

    .line 19
    .line 20
    :try_start_0
    invoke-static {v7, v8, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 21
    .line 22
    .line 23
    move-result-wide v4

    .line 24
    cmp-long v0, v4, v7

    .line 25
    .line 26
    if-gtz v0, :cond_0

    .line 27
    .line 28
    const-string v0, "No time remaining for reconnection attempt."

    .line 29
    .line 30
    invoke-static {v6, v0}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->z0()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1

    .line 38
    :catch_0
    move-exception v0

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    invoke-direct {p0, v3}, Lcom/android/billingclient/api/b;->F(I)Lcom/google/android/gms/internal/play_billing/O0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget-object v9, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 45
    .line 46
    invoke-interface {v0, v4, v5, v9}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/android/billingclient/api/e;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->c()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-nez v4, :cond_1

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->c()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    new-instance v4, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v5, "Reconnection succeeded with result: "

    .line 68
    .line 69
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-static {v6, v0}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->z0()Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    return p1

    .line 87
    :cond_1
    invoke-virtual {v0}, Lcom/android/billingclient/api/e;->c()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    new-instance v4, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v5, "Reconnection failed with result: "

    .line 97
    .line 98
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v6, v0}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :goto_1
    instance-of v4, v0, Ljava/lang/InterruptedException;

    .line 113
    .line 114
    if-eqz v4, :cond_2

    .line 115
    .line 116
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-virtual {v4}, Ljava/lang/Thread;->interrupt()V

    .line 121
    .line 122
    .line 123
    :cond_2
    const-string v4, "Error during reconnection attempt: "

    .line 124
    .line 125
    invoke-static {v6, v4, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 126
    .line 127
    .line 128
    :goto_2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 129
    .line 130
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/play_billing/D;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 131
    .line 132
    .line 133
    move-result-wide v4

    .line 134
    sub-long v4, p1, v4

    .line 135
    .line 136
    add-int/lit8 v9, v3, -0x1

    .line 137
    .line 138
    int-to-double v9, v9

    .line 139
    const-wide/high16 v11, 0x4000000000000000L    # 2.0

    .line 140
    .line 141
    invoke-static {v11, v12, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 142
    .line 143
    .line 144
    move-result-wide v9

    .line 145
    double-to-long v9, v9

    .line 146
    const-wide/16 v11, 0x3e8

    .line 147
    .line 148
    mul-long/2addr v9, v11

    .line 149
    cmp-long v11, v4, v9

    .line 150
    .line 151
    if-gez v11, :cond_3

    .line 152
    .line 153
    const-string p1, "Reconnection failed due to timeout limit reached."

    .line 154
    .line 155
    invoke-static {v6, p1}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->z0()Z

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    return p1

    .line 163
    :cond_3
    if-ge v3, v2, :cond_4

    .line 164
    .line 165
    cmp-long v7, v9, v7

    .line 166
    .line 167
    if-lez v7, :cond_4

    .line 168
    .line 169
    :try_start_1
    invoke-static {v9, v10}, Ljava/lang/Thread;->sleep(J)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/play_billing/D;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 173
    .line 174
    .line 175
    move-result-wide v4
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 176
    sub-long v4, p1, v4

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :catch_1
    move-exception v0

    .line 180
    move-object p1, v0

    .line 181
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    invoke-virtual {p2}, Ljava/lang/Thread;->interrupt()V

    .line 186
    .line 187
    .line 188
    const-string p2, "Error sleeping during reconnection attempt: "

    .line 189
    .line 190
    invoke-static {v6, p2, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 191
    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_4
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 195
    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :cond_5
    :goto_4
    const-string p1, "Max retries reached."

    .line 199
    .line 200
    invoke-static {v6, p1}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->z0()Z

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    return p1
.end method

.method private final synthetic z(ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/d;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 7

    .line 1
    :try_start_0
    iget-object p4, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter p4
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 5
    .line 6
    monitor-exit p4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    :try_start_2
    sget-object p1, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 10
    .line 11
    sget-object p2, Lcom/google/android/gms/internal/play_billing/B3;->t1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/Q;->d(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;)Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :catch_0
    move-exception v0

    .line 19
    move-object p1, v0

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception v0

    .line 22
    move-object p1, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object p4, p0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 25
    .line 26
    invoke-virtual {p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const/4 v5, 0x0

    .line 31
    move v1, p1

    .line 32
    move-object v3, p2

    .line 33
    move-object v4, p3

    .line 34
    move-object v6, p5

    .line 35
    invoke-interface/range {v0 .. v6}, Lcom/google/android/gms/internal/play_billing/j;->D0(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 36
    .line 37
    .line 38
    move-result-object p1
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 39
    return-object p1

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    move-object p1, v0

    .line 42
    :try_start_3
    monitor-exit p4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 43
    :try_start_4
    throw p1
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 44
    :goto_0
    sget-object p2, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 45
    .line 46
    sget-object p3, Lcom/google/android/gms/internal/play_billing/B3;->v:Lcom/google/android/gms/internal/play_billing/B3;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/Q;->e(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;)Landroid/os/Bundle;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :goto_1
    sget-object p2, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 58
    .line 59
    sget-object p3, Lcom/google/android/gms/internal/play_billing/B3;->v:Lcom/google/android/gms/internal/play_billing/B3;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/Q;->e(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;)Landroid/os/Bundle;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    return-object p1
.end method

.method private final z0()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lcom/android/billingclient/api/b;->b:I

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    return v3

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1
.end method


# virtual methods
.method final G0(Lcom/android/billingclient/api/j;)Lcom/android/billingclient/api/L;
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/j;->c()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    invoke-virtual/range {p1 .. p1}, Lcom/android/billingclient/api/j;->b()Lcom/google/android/gms/internal/play_billing/S;

    .line 18
    .line 19
    .line 20
    move-result-object v9

    .line 21
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v10

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    if-ge v3, v10, :cond_e

    .line 27
    .line 28
    add-int/lit8 v12, v3, 0x14

    .line 29
    .line 30
    if-le v12, v10, :cond_0

    .line 31
    .line 32
    move v4, v10

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    move v4, v12

    .line 35
    :goto_1
    new-instance v15, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-interface {v9, v3, v4}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-direct {v15, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    const/4 v5, 0x0

    .line 54
    :goto_2
    if-ge v5, v4, :cond_1

    .line 55
    .line 56
    invoke-interface {v15, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    check-cast v7, Lcom/android/billingclient/api/j$b;

    .line 61
    .line 62
    invoke-virtual {v7}, Lcom/android/billingclient/api/j$b;->c()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    add-int/lit8 v5, v5, 0x1

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_1
    new-instance v7, Landroid/os/Bundle;

    .line 73
    .line 74
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v4, "ITEM_ID_LIST"

    .line 78
    .line 79
    invoke-virtual {v7, v4, v3}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 80
    .line 81
    .line 82
    iget-object v13, v1, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 83
    .line 84
    const-string v3, "playBillingLibraryVersion"

    .line 85
    .line 86
    invoke-virtual {v7, v3, v13}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :try_start_0
    iget-object v3, v1, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 90
    .line 91
    monitor-enter v3
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    move-object v4, v3

    .line 93
    :try_start_1
    iget-object v3, v1, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/j;

    .line 94
    .line 95
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 96
    const/4 v4, 0x0

    .line 97
    if-nez v3, :cond_2

    .line 98
    .line 99
    :try_start_2
    sget-object v0, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 100
    .line 101
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->t1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 102
    .line 103
    const-string v3, "Service has been reset to null."

    .line 104
    .line 105
    invoke-direct {v1, v0, v2, v3, v4}, Lcom/android/billingclient/api/b;->C(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/L;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    return-object v0

    .line 110
    :catch_0
    move-exception v0

    .line 111
    goto/16 :goto_9

    .line 112
    .line 113
    :catch_1
    move-exception v0

    .line 114
    goto/16 :goto_a

    .line 115
    .line 116
    :cond_2
    iget-boolean v5, v1, Lcom/android/billingclient/api/b;->w:Z

    .line 117
    .line 118
    const/4 v8, 0x1

    .line 119
    if-eqz v5, :cond_3

    .line 120
    .line 121
    iget-object v5, v1, Lcom/android/billingclient/api/b;->G:Lcom/android/billingclient/api/h;

    .line 122
    .line 123
    invoke-virtual {v5}, Lcom/android/billingclient/api/h;->b()Z

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    if-eqz v5, :cond_3

    .line 128
    .line 129
    move/from16 v16, v8

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_3
    const/16 v16, 0x0

    .line 133
    .line 134
    :goto_3
    invoke-direct/range {p0 .. p1}, Lcom/android/billingclient/api/b;->I(Lcom/android/billingclient/api/j;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    invoke-direct/range {p0 .. p1}, Lcom/android/billingclient/api/b;->I(Lcom/android/billingclient/api/j;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    invoke-direct/range {p0 .. p1}, Lcom/android/billingclient/api/b;->I(Lcom/android/billingclient/api/j;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    invoke-direct/range {p0 .. p1}, Lcom/android/billingclient/api/b;->I(Lcom/android/billingclient/api/j;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    const/16 v20, 0x0

    .line 147
    .line 148
    const/16 v21, 0x1

    .line 149
    .line 150
    const/16 v17, 0x1

    .line 151
    .line 152
    const/16 v18, 0x1

    .line 153
    .line 154
    const/16 v19, 0x1

    .line 155
    .line 156
    invoke-static/range {v16 .. v21}, Lcom/google/android/gms/internal/play_billing/a;->a(ZZZZZZ)Lcom/google/android/gms/internal/play_billing/a;

    .line 157
    .line 158
    .line 159
    move-result-object v18

    .line 160
    iget-boolean v5, v1, Lcom/android/billingclient/api/b;->x:Z

    .line 161
    .line 162
    if-eq v8, v5, :cond_4

    .line 163
    .line 164
    const/16 v5, 0x11

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_4
    const/16 v5, 0x14

    .line 168
    .line 169
    :goto_4
    iget-object v8, v1, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 170
    .line 171
    invoke-virtual {v8}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    iget-object v14, v1, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 176
    .line 177
    iget-object v4, v1, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 178
    .line 179
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 180
    .line 181
    .line 182
    move-result-wide v19

    .line 183
    const/16 v16, 0x0

    .line 184
    .line 185
    const/16 v17, 0x0

    .line 186
    .line 187
    invoke-static/range {v13 .. v20}, Lcom/google/android/gms/internal/play_billing/Q;->g(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/a;J)Landroid/os/Bundle;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    move-object v13, v8

    .line 192
    move-object v8, v4

    .line 193
    move v4, v5

    .line 194
    move-object v5, v13

    .line 195
    const/4 v13, 0x0

    .line 196
    invoke-interface/range {v3 .. v8}, Lcom/google/android/gms/internal/play_billing/j;->g2(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 197
    .line 198
    .line 199
    move-result-object v3
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 200
    if-nez v3, :cond_5

    .line 201
    .line 202
    sget-object v0, Lcom/android/billingclient/api/a0;->B:Lcom/android/billingclient/api/e;

    .line 203
    .line 204
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->i0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 205
    .line 206
    const-string v3, "queryProductDetailsAsync got empty product details response."

    .line 207
    .line 208
    invoke-direct {v1, v0, v2, v3, v13}, Lcom/android/billingclient/api/b;->C(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/L;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    return-object v0

    .line 213
    :cond_5
    const-string v4, "DETAILS_LIST"

    .line 214
    .line 215
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    const/4 v5, 0x6

    .line 220
    if-nez v4, :cond_7

    .line 221
    .line 222
    const-string v0, "BillingClient"

    .line 223
    .line 224
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/play_billing/Q;->b(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    const-string v2, "BillingClient"

    .line 229
    .line 230
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/Q;->i(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    if-eqz v0, :cond_6

    .line 235
    .line 236
    invoke-static {v0, v2}, Lcom/android/billingclient/api/a0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/e;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    const-string v3, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "

    .line 241
    .line 242
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->N:Lcom/google/android/gms/internal/play_billing/B3;

    .line 243
    .line 244
    invoke-static {v0, v3}, Lcom/android/billingclient/api/n;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-direct {v1, v2, v4, v0, v13}, Lcom/android/billingclient/api/b;->C(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/L;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    return-object v0

    .line 253
    :cond_6
    invoke-static {v5, v2}, Lcom/android/billingclient/api/a0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/e;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->j0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 258
    .line 259
    const-string v3, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync."

    .line 260
    .line 261
    invoke-direct {v1, v0, v2, v3, v13}, Lcom/android/billingclient/api/b;->C(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/L;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    return-object v0

    .line 266
    :cond_7
    const-string v4, "DETAILS_LIST"

    .line 267
    .line 268
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    if-nez v4, :cond_8

    .line 273
    .line 274
    sget-object v0, Lcom/android/billingclient/api/a0;->B:Lcom/android/billingclient/api/e;

    .line 275
    .line 276
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->k0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 277
    .line 278
    const-string v3, "queryProductDetailsAsync got null response list"

    .line 279
    .line 280
    invoke-direct {v1, v0, v2, v3, v13}, Lcom/android/billingclient/api/b;->C(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/L;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    return-object v0

    .line 285
    :cond_8
    new-instance v7, Ljava/util/ArrayList;

    .line 286
    .line 287
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 291
    .line 292
    .line 293
    move-result v8

    .line 294
    const/4 v13, 0x0

    .line 295
    :goto_5
    if-ge v13, v8, :cond_9

    .line 296
    .line 297
    invoke-interface {v4, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v14

    .line 301
    check-cast v14, Ljava/lang/String;

    .line 302
    .line 303
    :try_start_3
    new-instance v11, Lcom/android/billingclient/api/i;

    .line 304
    .line 305
    invoke-direct {v11, v14}, Lcom/android/billingclient/api/i;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 306
    .line 307
    .line 308
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v14

    .line 312
    const-string v5, "Got product details: "

    .line 313
    .line 314
    invoke-virtual {v5, v14}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v5

    .line 318
    const-string v14, "BillingClient"

    .line 319
    .line 320
    invoke-static {v14, v5}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    add-int/lit8 v13, v13, 0x1

    .line 327
    .line 328
    const/4 v5, 0x6

    .line 329
    goto :goto_5

    .line 330
    :catch_2
    move-exception v0

    .line 331
    const-string v2, "Error trying to decode SkuDetails."

    .line 332
    .line 333
    const/4 v3, 0x6

    .line 334
    invoke-static {v3, v2}, Lcom/android/billingclient/api/a0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/e;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->l0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 339
    .line 340
    const-string v4, "Got a JSON exception trying to decode ProductDetails. \n Exception: "

    .line 341
    .line 342
    invoke-direct {v1, v2, v3, v4, v0}, Lcom/android/billingclient/api/b;->C(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/L;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    return-object v0

    .line 347
    :cond_9
    const-string v4, "UNFETCHED_PRODUCT_LIST"

    .line 348
    .line 349
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    new-instance v4, Ljava/util/ArrayList;

    .line 354
    .line 355
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 356
    .line 357
    .line 358
    :try_start_4
    new-instance v4, Ljava/util/ArrayList;

    .line 359
    .line 360
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 361
    .line 362
    .line 363
    if-eqz v3, :cond_a

    .line 364
    .line 365
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 370
    .line 371
    .line 372
    move-result v5

    .line 373
    if-eqz v5, :cond_d

    .line 374
    .line 375
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v5

    .line 379
    check-cast v5, Ljava/lang/String;

    .line 380
    .line 381
    new-instance v8, Lcom/android/billingclient/api/l;

    .line 382
    .line 383
    invoke-direct {v8, v5}, Lcom/android/billingclient/api/l;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    const-string v5, "BillingClient"

    .line 387
    .line 388
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v11

    .line 392
    const-string v13, "Got unfetchedProduct: "

    .line 393
    .line 394
    invoke-virtual {v13, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v11

    .line 398
    invoke-static {v5, v11}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    goto :goto_6

    .line 405
    :catch_3
    move-exception v0

    .line 406
    goto/16 :goto_8

    .line 407
    .line 408
    :cond_a
    invoke-interface {v15}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 409
    .line 410
    .line 411
    move-result-object v3

    .line 412
    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 413
    .line 414
    .line 415
    move-result v5

    .line 416
    if-eqz v5, :cond_d

    .line 417
    .line 418
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    check-cast v5, Lcom/android/billingclient/api/j$b;

    .line 423
    .line 424
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 425
    .line 426
    .line 427
    move-result-object v8

    .line 428
    :cond_b
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 429
    .line 430
    .line 431
    move-result v11

    .line 432
    if-eqz v11, :cond_c

    .line 433
    .line 434
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v11

    .line 438
    check-cast v11, Lcom/android/billingclient/api/i;

    .line 439
    .line 440
    invoke-virtual {v5}, Lcom/android/billingclient/api/j$b;->c()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v13

    .line 444
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v14

    .line 448
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v13

    .line 452
    if-eqz v13, :cond_b

    .line 453
    .line 454
    invoke-virtual {v5}, Lcom/android/billingclient/api/j$b;->d()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v13

    .line 458
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->f()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v11

    .line 462
    invoke-virtual {v13, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    move-result v11

    .line 466
    if-eqz v11, :cond_b

    .line 467
    .line 468
    goto :goto_7

    .line 469
    :cond_c
    new-instance v8, Lorg/json/JSONObject;

    .line 470
    .line 471
    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    .line 472
    .line 473
    .line 474
    const-string v11, "productId"

    .line 475
    .line 476
    invoke-virtual {v5}, Lcom/android/billingclient/api/j$b;->c()Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v13

    .line 480
    invoke-virtual {v8, v11, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 481
    .line 482
    .line 483
    move-result-object v8

    .line 484
    const-string v11, "type"

    .line 485
    .line 486
    invoke-virtual {v5}, Lcom/android/billingclient/api/j$b;->d()Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v5

    .line 490
    invoke-virtual {v8, v11, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 491
    .line 492
    .line 493
    move-result-object v5

    .line 494
    const-string v8, "statusCode"

    .line 495
    .line 496
    const/4 v11, 0x0

    .line 497
    invoke-virtual {v5, v8, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 498
    .line 499
    .line 500
    move-result-object v5

    .line 501
    new-instance v8, Lcom/android/billingclient/api/l;

    .line 502
    .line 503
    invoke-virtual {v5}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v5

    .line 507
    invoke-direct {v8, v5}, Lcom/android/billingclient/api/l;-><init>(Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_3

    .line 511
    .line 512
    .line 513
    goto :goto_7

    .line 514
    :cond_d
    invoke-interface {v0, v7}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 515
    .line 516
    .line 517
    invoke-interface {v2, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 518
    .line 519
    .line 520
    move v3, v12

    .line 521
    goto/16 :goto_0

    .line 522
    .line 523
    :goto_8
    const-string v2, "Error trying to decode SkuDetails."

    .line 524
    .line 525
    const/4 v3, 0x6

    .line 526
    invoke-static {v3, v2}, Lcom/android/billingclient/api/a0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/e;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->l0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 531
    .line 532
    const-string v4, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: "

    .line 533
    .line 534
    invoke-direct {v1, v2, v3, v4, v0}, Lcom/android/billingclient/api/b;->C(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/L;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    return-object v0

    .line 539
    :catchall_0
    move-exception v0

    .line 540
    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 541
    :try_start_6
    throw v0
    :try_end_6
    .catch Landroid/os/DeadObjectException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 542
    :goto_9
    sget-object v2, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 543
    .line 544
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->h0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 545
    .line 546
    const-string v4, "queryProductDetailsAsync got a remote exception (try to reconnect)."

    .line 547
    .line 548
    invoke-direct {v1, v2, v3, v4, v0}, Lcom/android/billingclient/api/b;->C(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/L;

    .line 549
    .line 550
    .line 551
    move-result-object v0

    .line 552
    return-object v0

    .line 553
    :goto_a
    sget-object v2, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 554
    .line 555
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->h0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 556
    .line 557
    const-string v4, "queryProductDetailsAsync got a remote exception (try to reconnect)."

    .line 558
    .line 559
    invoke-direct {v1, v2, v3, v4, v0}, Lcom/android/billingclient/api/b;->C(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;Ljava/lang/Exception;)Lcom/android/billingclient/api/L;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    return-object v0

    .line 564
    :cond_e
    const-string v3, ""

    .line 565
    .line 566
    new-instance v4, Lcom/android/billingclient/api/L;

    .line 567
    .line 568
    const/4 v11, 0x0

    .line 569
    invoke-direct {v4, v11, v3, v0, v2}, Lcom/android/billingclient/api/L;-><init>(ILjava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 570
    .line 571
    .line 572
    return-object v4
.end method

.method final J0()Lcom/android/billingclient/api/Z;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/b;->h:Lcom/android/billingclient/api/Z;

    return-object v0
.end method

.method final M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    .line 9
    .line 10
    new-instance v1, Lcom/android/billingclient/api/t;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, Lcom/android/billingclient/api/t;-><init>(Lcom/android/billingclient/api/b;Lcom/android/billingclient/api/e;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public a(Lx3/b;Lx3/c;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/android/billingclient/api/s;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/android/billingclient/api/s;-><init>(Lcom/android/billingclient/api/b;Lx3/c;Lx3/b;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/u;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/u;-><init>(Lcom/android/billingclient/api/b;Lx3/c;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->B()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->q()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/b;->r(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->E()Lcom/android/billingclient/api/e;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->P:Lcom/google/android/gms/internal/play_billing/B3;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-direct {p0, v0, v1, p1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p2, p1}, Lx3/c;->a(Lcom/android/billingclient/api/e;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public final a0(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public b(Lx3/p;Lx3/q;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/android/billingclient/api/x;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/android/billingclient/api/x;-><init>(Lcom/android/billingclient/api/b;Lx3/q;Lx3/p;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/y;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2, p1}, Lcom/android/billingclient/api/y;-><init>(Lcom/android/billingclient/api/b;Lx3/q;Lx3/p;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->B()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->q()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/b;->r(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->E()Lcom/android/billingclient/api/e;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->P:Lcom/google/android/gms/internal/play_billing/B3;

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    invoke-direct {p0, v1, v2, v0}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Lx3/p;->a()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p2, v0, p1}, Lx3/q;->a(Lcom/android/billingclient/api/e;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public c()V
    .locals 6

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/android/billingclient/api/b;->m0(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/android/billingclient/api/y0;->g()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    :try_start_1
    const-string v2, "BillingClient"

    .line 21
    .line 22
    const-string v3, "There was an exception while shutting down broadcast manager while ending connection!"

    .line 23
    .line 24
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 25
    .line 26
    .line 27
    :cond_0
    :goto_0
    :try_start_2
    const-string v1, "BillingClient"

    .line 28
    .line 29
    const-string v2, "Unbinding from service."

    .line 30
    .line 31
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->w0()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :catchall_1
    move-exception v1

    .line 39
    :try_start_3
    const-string v2, "BillingClient"

    .line 40
    .line 41
    const-string v3, "There was an exception while unbinding from the service while ending connection!"

    .line 42
    .line 43
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 44
    .line 45
    .line 46
    :goto_1
    const/4 v1, 0x0

    .line 47
    const/4 v2, 0x3

    .line 48
    :try_start_4
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->u0()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 49
    .line 50
    .line 51
    :try_start_5
    invoke-direct {p0, v2}, Lcom/android/billingclient/api/b;->t0(I)V

    .line 52
    .line 53
    .line 54
    :goto_2
    iput-object v1, p0, Lcom/android/billingclient/api/b;->K:Lx3/i;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :catchall_2
    move-exception v1

    .line 58
    goto :goto_4

    .line 59
    :catchall_3
    move-exception v3

    .line 60
    :try_start_6
    const-string v4, "BillingClient"

    .line 61
    .line 62
    const-string v5, "There was an exception while shutting down the executor service while ending connection!"

    .line 63
    .line 64
    invoke-static {v4, v5, v3}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 65
    .line 66
    .line 67
    :try_start_7
    invoke-direct {p0, v2}, Lcom/android/billingclient/api/b;->t0(I)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :goto_3
    monitor-exit v0

    .line 72
    return-void

    .line 73
    :catchall_4
    move-exception v3

    .line 74
    invoke-direct {p0, v2}, Lcom/android/billingclient/api/b;->t0(I)V

    .line 75
    .line 76
    .line 77
    iput-object v1, p0, Lcom/android/billingclient/api/b;->K:Lx3/i;

    .line 78
    .line 79
    throw v3

    .line 80
    :goto_4
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 81
    throw v1
.end method

.method public d(Lx3/u;Lx3/j;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/android/billingclient/api/v;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/android/billingclient/api/v;-><init>(Lcom/android/billingclient/api/b;Lx3/j;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/w;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/w;-><init>(Lcom/android/billingclient/api/b;Lx3/j;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->B()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->q()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/b;->r(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->E()Lcom/android/billingclient/api/e;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->P:Lcom/google/android/gms/internal/play_billing/B3;

    .line 32
    .line 33
    const/16 v1, 0xd

    .line 34
    .line 35
    invoke-direct {p0, v0, v1, p1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-interface {p2, p1, v0}, Lx3/j;->a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/c;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/android/billingclient/api/b;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->z0()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public f(Landroid/app/Activity;Lcom/android/billingclient/api/d;)Lcom/android/billingclient/api/e;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    new-instance v0, Ljava/util/Random;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 9
    .line 10
    .line 11
    move-result-wide v5

    .line 12
    iget-object v0, v1, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    .line 13
    .line 14
    if-eqz v0, :cond_27

    .line 15
    .line 16
    iget-object v0, v1, Lcom/android/billingclient/api/b;->f:Lcom/android/billingclient/api/y0;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/android/billingclient/api/y0;->d()Lx3/C;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_27

    .line 23
    .line 24
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/d;->a()Lx3/r;

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/android/billingclient/api/f0;->c()J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    invoke-direct {v1, v2, v3}, Lcom/android/billingclient/api/b;->x0(J)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->s:Lcom/google/android/gms/internal/play_billing/B3;

    .line 38
    .line 39
    sget-object v4, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 40
    .line 41
    const/4 v3, 0x2

    .line 42
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/b;->i0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;J)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 46
    .line 47
    .line 48
    return-object v4

    .line 49
    :cond_0
    iget-object v2, v1, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 50
    .line 51
    monitor-enter v2

    .line 52
    :try_start_0
    iget-object v0, v1, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    iget-object v0, v1, Lcom/android/billingclient/api/b;->j:Lcom/android/billingclient/api/I;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/android/billingclient/api/I;->g()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    move v8, v0

    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    goto/16 :goto_11

    .line 66
    .line 67
    :cond_1
    const/4 v8, 0x0

    .line 68
    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/d;->l()Ljava/util/ArrayList;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/d;->m()Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    const/4 v4, 0x0

    .line 78
    invoke-static {v0, v4}, Lcom/google/android/gms/internal/play_billing/Y;->a(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    invoke-static {v9}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-static {v2, v4}, Lcom/google/android/gms/internal/play_billing/Y;->a(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v9

    .line 89
    move-object/from16 v21, v9

    .line 90
    .line 91
    check-cast v21, Lcom/android/billingclient/api/d$b;

    .line 92
    .line 93
    invoke-virtual/range {v21 .. v21}, Lcom/android/billingclient/api/d$b;->c()Lcom/android/billingclient/api/i;

    .line 94
    .line 95
    .line 96
    move-result-object v9

    .line 97
    invoke-virtual {v9}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v22

    .line 101
    invoke-virtual/range {v21 .. v21}, Lcom/android/billingclient/api/d$b;->c()Lcom/android/billingclient/api/i;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-virtual {v9}, Lcom/android/billingclient/api/i;->f()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    const-string v10, "subs"

    .line 110
    .line 111
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    if-eqz v10, :cond_3

    .line 116
    .line 117
    iget-boolean v10, v1, Lcom/android/billingclient/api/b;->k:Z

    .line 118
    .line 119
    if-eqz v10, :cond_2

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_2
    const-string v0, "BillingClient"

    .line 123
    .line 124
    const-string v2, "Current client doesn\'t support subscriptions."

    .line 125
    .line 126
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->z:Lcom/google/android/gms/internal/play_billing/B3;

    .line 130
    .line 131
    sget-object v4, Lcom/android/billingclient/api/a0;->l:Lcom/android/billingclient/api/e;

    .line 132
    .line 133
    const/4 v3, 0x2

    .line 134
    move v7, v8

    .line 135
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->k0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;JZ)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 139
    .line 140
    .line 141
    return-object v4

    .line 142
    :cond_3
    :goto_1
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/d;->w()Z

    .line 143
    .line 144
    .line 145
    move-result v10

    .line 146
    if-eqz v10, :cond_4

    .line 147
    .line 148
    iget-boolean v10, v1, Lcom/android/billingclient/api/b;->n:Z

    .line 149
    .line 150
    if-nez v10, :cond_4

    .line 151
    .line 152
    const-string v0, "BillingClient"

    .line 153
    .line 154
    const-string v2, "Current client doesn\'t support extra params for buy intent."

    .line 155
    .line 156
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->I:Lcom/google/android/gms/internal/play_billing/B3;

    .line 160
    .line 161
    sget-object v4, Lcom/android/billingclient/api/a0;->f:Lcom/android/billingclient/api/e;

    .line 162
    .line 163
    const/4 v3, 0x2

    .line 164
    move v7, v8

    .line 165
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->k0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;JZ)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 169
    .line 170
    .line 171
    return-object v4

    .line 172
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 173
    .line 174
    .line 175
    move-result v10

    .line 176
    const/4 v11, 0x1

    .line 177
    if-le v10, v11, :cond_5

    .line 178
    .line 179
    iget-boolean v10, v1, Lcom/android/billingclient/api/b;->t:Z

    .line 180
    .line 181
    if-nez v10, :cond_5

    .line 182
    .line 183
    const-string v0, "BillingClient"

    .line 184
    .line 185
    const-string v2, "Current client doesn\'t support multi-item purchases."

    .line 186
    .line 187
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->J:Lcom/google/android/gms/internal/play_billing/B3;

    .line 191
    .line 192
    sget-object v4, Lcom/android/billingclient/api/a0;->p:Lcom/android/billingclient/api/e;

    .line 193
    .line 194
    const/4 v3, 0x2

    .line 195
    move v7, v8

    .line 196
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->k0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;JZ)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 200
    .line 201
    .line 202
    return-object v4

    .line 203
    :cond_5
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 204
    .line 205
    .line 206
    move-result v10

    .line 207
    if-nez v10, :cond_6

    .line 208
    .line 209
    iget-boolean v10, v1, Lcom/android/billingclient/api/b;->u:Z

    .line 210
    .line 211
    if-nez v10, :cond_6

    .line 212
    .line 213
    const-string v0, "BillingClient"

    .line 214
    .line 215
    const-string v2, "Current client doesn\'t support purchases with ProductDetails."

    .line 216
    .line 217
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->K:Lcom/google/android/gms/internal/play_billing/B3;

    .line 221
    .line 222
    sget-object v4, Lcom/android/billingclient/api/a0;->s:Lcom/android/billingclient/api/e;

    .line 223
    .line 224
    const/4 v3, 0x2

    .line 225
    move v7, v8

    .line 226
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->k0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;JZ)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 230
    .line 231
    .line 232
    return-object v4

    .line 233
    :cond_6
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 234
    .line 235
    .line 236
    move-result-object v10

    .line 237
    :cond_7
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 238
    .line 239
    .line 240
    move-result v12

    .line 241
    if-eqz v12, :cond_8

    .line 242
    .line 243
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v12

    .line 247
    check-cast v12, Lcom/android/billingclient/api/d$b;

    .line 248
    .line 249
    invoke-virtual {v12}, Lcom/android/billingclient/api/d$b;->d()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v12

    .line 253
    if-eqz v12, :cond_7

    .line 254
    .line 255
    const-string v13, ":"

    .line 256
    .line 257
    invoke-virtual {v12, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 258
    .line 259
    .line 260
    move-result v12

    .line 261
    if-eqz v12, :cond_7

    .line 262
    .line 263
    iget-boolean v12, v1, Lcom/android/billingclient/api/b;->E:Z

    .line 264
    .line 265
    if-nez v12, :cond_7

    .line 266
    .line 267
    const-string v0, "BillingClient"

    .line 268
    .line 269
    const-string v2, "Current Play Store version doesn\'t support gift code purchase."

    .line 270
    .line 271
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->d2:Lcom/google/android/gms/internal/play_billing/B3;

    .line 275
    .line 276
    sget-object v4, Lcom/android/billingclient/api/a0;->r:Lcom/android/billingclient/api/e;

    .line 277
    .line 278
    const/4 v3, 0x2

    .line 279
    move v7, v8

    .line 280
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->k0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;JZ)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 284
    .line 285
    .line 286
    return-object v4

    .line 287
    :cond_8
    invoke-virtual/range {p2 .. p2}, Lcom/android/billingclient/api/d;->f()Lcom/android/billingclient/api/e;

    .line 288
    .line 289
    .line 290
    move-result-object v10

    .line 291
    sget-object v12, Lcom/android/billingclient/api/a0;->i:Lcom/android/billingclient/api/e;

    .line 292
    .line 293
    if-eq v10, v12, :cond_9

    .line 294
    .line 295
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->u1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 296
    .line 297
    const/4 v3, 0x2

    .line 298
    move v7, v8

    .line 299
    move-object v4, v10

    .line 300
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->k0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;JZ)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 304
    .line 305
    .line 306
    return-object v4

    .line 307
    :cond_9
    move v7, v8

    .line 308
    iget-boolean v8, v1, Lcom/android/billingclient/api/b;->n:Z

    .line 309
    .line 310
    if-eqz v8, :cond_1f

    .line 311
    .line 312
    move-object v8, v9

    .line 313
    iget-boolean v9, v1, Lcom/android/billingclient/api/b;->p:Z

    .line 314
    .line 315
    iget-boolean v10, v1, Lcom/android/billingclient/api/b;->w:Z

    .line 316
    .line 317
    iget-object v12, v1, Lcom/android/billingclient/api/b;->G:Lcom/android/billingclient/api/h;

    .line 318
    .line 319
    invoke-virtual {v12}, Lcom/android/billingclient/api/h;->a()Z

    .line 320
    .line 321
    .line 322
    move-result v12

    .line 323
    iget-object v13, v1, Lcom/android/billingclient/api/b;->G:Lcom/android/billingclient/api/h;

    .line 324
    .line 325
    invoke-virtual {v13}, Lcom/android/billingclient/api/h;->b()Z

    .line 326
    .line 327
    .line 328
    move-result v13

    .line 329
    move v14, v11

    .line 330
    move v11, v12

    .line 331
    move v12, v13

    .line 332
    iget-boolean v13, v1, Lcom/android/billingclient/api/b;->I:Z

    .line 333
    .line 334
    move v15, v14

    .line 335
    iget-object v14, v1, Lcom/android/billingclient/api/b;->c:Ljava/lang/String;

    .line 336
    .line 337
    move/from16 v16, v15

    .line 338
    .line 339
    iget-object v15, v1, Lcom/android/billingclient/api/b;->d:Ljava/lang/String;

    .line 340
    .line 341
    iget-object v3, v1, Lcom/android/billingclient/api/b;->M:Ljava/lang/Long;

    .line 342
    .line 343
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 344
    .line 345
    .line 346
    move-result-wide v17

    .line 347
    iget-object v3, v1, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 348
    .line 349
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    move-wide/from16 v19, v17

    .line 354
    .line 355
    move-object/from16 v18, v3

    .line 356
    .line 357
    move/from16 v3, v16

    .line 358
    .line 359
    move-wide/from16 v16, v19

    .line 360
    .line 361
    move-wide/from16 v19, v5

    .line 362
    .line 363
    move-object v5, v8

    .line 364
    move-object/from16 v8, p2

    .line 365
    .line 366
    invoke-static/range {v8 .. v20}, Lcom/google/android/gms/internal/play_billing/Q;->f(Lcom/android/billingclient/api/d;ZZZZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;J)Landroid/os/Bundle;

    .line 367
    .line 368
    .line 369
    move-result-object v6

    .line 370
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 371
    .line 372
    .line 373
    move-result v8

    .line 374
    if-nez v8, :cond_d

    .line 375
    .line 376
    new-instance v8, Ljava/util/ArrayList;

    .line 377
    .line 378
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 379
    .line 380
    .line 381
    new-instance v9, Ljava/util/ArrayList;

    .line 382
    .line 383
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 384
    .line 385
    .line 386
    new-instance v9, Ljava/util/ArrayList;

    .line 387
    .line 388
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 389
    .line 390
    .line 391
    new-instance v9, Ljava/util/ArrayList;

    .line 392
    .line 393
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 394
    .line 395
    .line 396
    new-instance v9, Ljava/util/ArrayList;

    .line 397
    .line 398
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 399
    .line 400
    .line 401
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 402
    .line 403
    .line 404
    move-result-object v9

    .line 405
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 406
    .line 407
    .line 408
    move-result v10

    .line 409
    if-nez v10, :cond_c

    .line 410
    .line 411
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 412
    .line 413
    .line 414
    move-result v9

    .line 415
    if-nez v9, :cond_a

    .line 416
    .line 417
    const-string v9, "skuDetailsTokens"

    .line 418
    .line 419
    invoke-virtual {v6, v9, v8}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 420
    .line 421
    .line 422
    :cond_a
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 423
    .line 424
    .line 425
    move-result v8

    .line 426
    if-le v8, v3, :cond_15

    .line 427
    .line 428
    new-instance v8, Ljava/util/ArrayList;

    .line 429
    .line 430
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 431
    .line 432
    .line 433
    move-result v9

    .line 434
    add-int/lit8 v9, v9, -0x1

    .line 435
    .line 436
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 437
    .line 438
    .line 439
    new-instance v9, Ljava/util/ArrayList;

    .line 440
    .line 441
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 442
    .line 443
    .line 444
    move-result v10

    .line 445
    add-int/lit8 v10, v10, -0x1

    .line 446
    .line 447
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 448
    .line 449
    .line 450
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 451
    .line 452
    .line 453
    move-result v10

    .line 454
    if-gt v10, v3, :cond_b

    .line 455
    .line 456
    const-string v0, "additionalSkus"

    .line 457
    .line 458
    invoke-virtual {v6, v0, v8}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 459
    .line 460
    .line 461
    const-string v0, "additionalSkuTypes"

    .line 462
    .line 463
    invoke-virtual {v6, v0, v9}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 464
    .line 465
    .line 466
    goto/16 :goto_3

    .line 467
    .line 468
    :cond_b
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    invoke-static {v0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 473
    .line 474
    .line 475
    throw v4

    .line 476
    :cond_c
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    invoke-static {v0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 481
    .line 482
    .line 483
    throw v4

    .line 484
    :cond_d
    new-instance v0, Ljava/util/ArrayList;

    .line 485
    .line 486
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 487
    .line 488
    .line 489
    move-result v8

    .line 490
    add-int/lit8 v8, v8, -0x1

    .line 491
    .line 492
    invoke-direct {v0, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 493
    .line 494
    .line 495
    new-instance v8, Ljava/util/ArrayList;

    .line 496
    .line 497
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 498
    .line 499
    .line 500
    move-result v9

    .line 501
    add-int/lit8 v9, v9, -0x1

    .line 502
    .line 503
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 504
    .line 505
    .line 506
    new-instance v9, Ljava/util/ArrayList;

    .line 507
    .line 508
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 509
    .line 510
    .line 511
    new-instance v10, Ljava/util/ArrayList;

    .line 512
    .line 513
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 514
    .line 515
    .line 516
    new-instance v11, Ljava/util/ArrayList;

    .line 517
    .line 518
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 519
    .line 520
    .line 521
    new-instance v12, Ljava/util/ArrayList;

    .line 522
    .line 523
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 524
    .line 525
    .line 526
    const/4 v13, 0x0

    .line 527
    :goto_2
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 528
    .line 529
    .line 530
    move-result v14

    .line 531
    if-ge v13, v14, :cond_11

    .line 532
    .line 533
    invoke-interface {v2, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v14

    .line 537
    check-cast v14, Lcom/android/billingclient/api/d$b;

    .line 538
    .line 539
    invoke-virtual {v14}, Lcom/android/billingclient/api/d$b;->c()Lcom/android/billingclient/api/i;

    .line 540
    .line 541
    .line 542
    move-result-object v15

    .line 543
    invoke-virtual {v15}, Lcom/android/billingclient/api/i;->j()Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v16

    .line 547
    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->isEmpty()Z

    .line 548
    .line 549
    .line 550
    move-result v16

    .line 551
    if-nez v16, :cond_e

    .line 552
    .line 553
    invoke-virtual {v15}, Lcom/android/billingclient/api/i;->j()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v3

    .line 557
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 558
    .line 559
    .line 560
    :cond_e
    invoke-virtual {v14}, Lcom/android/billingclient/api/d$b;->d()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    invoke-virtual {v15, v3}, Lcom/android/billingclient/api/i;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v3

    .line 571
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 572
    .line 573
    .line 574
    move-result v14

    .line 575
    if-nez v14, :cond_f

    .line 576
    .line 577
    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    :cond_f
    if-lez v13, :cond_10

    .line 581
    .line 582
    invoke-interface {v2, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v3

    .line 586
    check-cast v3, Lcom/android/billingclient/api/d$b;

    .line 587
    .line 588
    invoke-virtual {v3}, Lcom/android/billingclient/api/d$b;->c()Lcom/android/billingclient/api/i;

    .line 589
    .line 590
    .line 591
    move-result-object v3

    .line 592
    invoke-virtual {v3}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v3

    .line 596
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 597
    .line 598
    .line 599
    invoke-interface {v2, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v3

    .line 603
    check-cast v3, Lcom/android/billingclient/api/d$b;

    .line 604
    .line 605
    invoke-virtual {v3}, Lcom/android/billingclient/api/d$b;->c()Lcom/android/billingclient/api/i;

    .line 606
    .line 607
    .line 608
    move-result-object v3

    .line 609
    invoke-virtual {v3}, Lcom/android/billingclient/api/i;->f()Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v3

    .line 613
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 614
    .line 615
    .line 616
    :cond_10
    add-int/lit8 v13, v13, 0x1

    .line 617
    .line 618
    const/4 v3, 0x1

    .line 619
    goto :goto_2

    .line 620
    :cond_11
    const-string v3, "SKU_OFFER_ID_TOKEN_LIST"

    .line 621
    .line 622
    invoke-virtual {v6, v3, v10}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 623
    .line 624
    .line 625
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 626
    .line 627
    .line 628
    move-result v3

    .line 629
    if-nez v3, :cond_12

    .line 630
    .line 631
    const-string v3, "autoPayBalanceThresholdList"

    .line 632
    .line 633
    invoke-virtual {v6, v3, v12}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 634
    .line 635
    .line 636
    :cond_12
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 637
    .line 638
    .line 639
    move-result v3

    .line 640
    if-nez v3, :cond_13

    .line 641
    .line 642
    const-string v3, "skuDetailsTokens"

    .line 643
    .line 644
    invoke-virtual {v6, v3, v9}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 645
    .line 646
    .line 647
    :cond_13
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 648
    .line 649
    .line 650
    move-result v3

    .line 651
    if-nez v3, :cond_14

    .line 652
    .line 653
    const-string v3, "SKU_SERIALIZED_DOCID_LIST"

    .line 654
    .line 655
    invoke-virtual {v6, v3, v11}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 656
    .line 657
    .line 658
    :cond_14
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 659
    .line 660
    .line 661
    move-result v3

    .line 662
    if-nez v3, :cond_15

    .line 663
    .line 664
    const-string v3, "additionalSkus"

    .line 665
    .line 666
    invoke-virtual {v6, v3, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 667
    .line 668
    .line 669
    const-string v0, "additionalSkuTypes"

    .line 670
    .line 671
    invoke-virtual {v6, v0, v8}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 672
    .line 673
    .line 674
    :cond_15
    :goto_3
    const-string v0, "SKU_OFFER_ID_TOKEN_LIST"

    .line 675
    .line 676
    invoke-virtual {v6, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 677
    .line 678
    .line 679
    move-result v0

    .line 680
    if-eqz v0, :cond_16

    .line 681
    .line 682
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->r:Z

    .line 683
    .line 684
    if-nez v0, :cond_16

    .line 685
    .line 686
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->L:Lcom/google/android/gms/internal/play_billing/B3;

    .line 687
    .line 688
    sget-object v4, Lcom/android/billingclient/api/a0;->q:Lcom/android/billingclient/api/e;

    .line 689
    .line 690
    const/4 v3, 0x2

    .line 691
    move-wide/from16 v5, v19

    .line 692
    .line 693
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->k0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;JZ)V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 697
    .line 698
    .line 699
    return-object v4

    .line 700
    :cond_16
    invoke-virtual/range {v21 .. v21}, Lcom/android/billingclient/api/d$b;->c()Lcom/android/billingclient/api/i;

    .line 701
    .line 702
    .line 703
    move-result-object v0

    .line 704
    invoke-virtual {v0}, Lcom/android/billingclient/api/i;->i()Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v0

    .line 708
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 709
    .line 710
    .line 711
    move-result v0

    .line 712
    if-nez v0, :cond_17

    .line 713
    .line 714
    invoke-virtual/range {v21 .. v21}, Lcom/android/billingclient/api/d$b;->c()Lcom/android/billingclient/api/i;

    .line 715
    .line 716
    .line 717
    move-result-object v0

    .line 718
    invoke-virtual {v0}, Lcom/android/billingclient/api/i;->i()Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    move-result-object v0

    .line 722
    const-string v3, "skuPackageName"

    .line 723
    .line 724
    invoke-virtual {v6, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 725
    .line 726
    .line 727
    const/4 v11, 0x1

    .line 728
    goto :goto_4

    .line 729
    :cond_17
    const/4 v11, 0x0

    .line 730
    :goto_4
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 731
    .line 732
    .line 733
    move-result v0

    .line 734
    if-nez v0, :cond_18

    .line 735
    .line 736
    const-string v0, "accountName"

    .line 737
    .line 738
    invoke-virtual {v6, v0, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 739
    .line 740
    .line 741
    :cond_18
    invoke-virtual/range {p1 .. p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 742
    .line 743
    .line 744
    move-result-object v0

    .line 745
    if-nez v0, :cond_19

    .line 746
    .line 747
    const-string v0, "BillingClient"

    .line 748
    .line 749
    const-string v3, "Activity\'s intent is null."

    .line 750
    .line 751
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 752
    .line 753
    .line 754
    goto :goto_5

    .line 755
    :cond_19
    const-string v3, "PROXY_PACKAGE"

    .line 756
    .line 757
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v3

    .line 761
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 762
    .line 763
    .line 764
    move-result v3

    .line 765
    if-nez v3, :cond_1a

    .line 766
    .line 767
    const-string v3, "PROXY_PACKAGE"

    .line 768
    .line 769
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    const-string v3, "proxyPackage"

    .line 774
    .line 775
    invoke-virtual {v6, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 776
    .line 777
    .line 778
    :try_start_1
    iget-object v3, v1, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 779
    .line 780
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 781
    .line 782
    .line 783
    move-result-object v3

    .line 784
    const/4 v8, 0x0

    .line 785
    invoke-virtual {v3, v0, v8}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 786
    .line 787
    .line 788
    move-result-object v0

    .line 789
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 790
    .line 791
    const-string v3, "proxyPackageVersion"

    .line 792
    .line 793
    invoke-virtual {v6, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 794
    .line 795
    .line 796
    goto :goto_5

    .line 797
    :catch_0
    const-string v0, "proxyPackageVersion"

    .line 798
    .line 799
    const-string v3, "package not found"

    .line 800
    .line 801
    invoke-virtual {v6, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 802
    .line 803
    .line 804
    :cond_1a
    :goto_5
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->E:Z

    .line 805
    .line 806
    if-eqz v0, :cond_1b

    .line 807
    .line 808
    const/16 v0, 0x1c

    .line 809
    .line 810
    :goto_6
    move v2, v0

    .line 811
    goto :goto_7

    .line 812
    :cond_1b
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->u:Z

    .line 813
    .line 814
    if-eqz v0, :cond_1c

    .line 815
    .line 816
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 817
    .line 818
    .line 819
    move-result v0

    .line 820
    if-nez v0, :cond_1c

    .line 821
    .line 822
    const/16 v0, 0x11

    .line 823
    .line 824
    goto :goto_6

    .line 825
    :cond_1c
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->s:Z

    .line 826
    .line 827
    if-eqz v0, :cond_1d

    .line 828
    .line 829
    if-eqz v11, :cond_1d

    .line 830
    .line 831
    const/16 v0, 0xf

    .line 832
    .line 833
    goto :goto_6

    .line 834
    :cond_1d
    iget-boolean v0, v1, Lcom/android/billingclient/api/b;->p:Z

    .line 835
    .line 836
    if-eqz v0, :cond_1e

    .line 837
    .line 838
    const/16 v0, 0x9

    .line 839
    .line 840
    goto :goto_6

    .line 841
    :cond_1e
    const/4 v0, 0x6

    .line 842
    goto :goto_6

    .line 843
    :goto_7
    new-instance v0, Lcom/android/billingclient/api/q;

    .line 844
    .line 845
    move-object/from16 v15, p1

    .line 846
    .line 847
    move-object v14, v4

    .line 848
    move-object v4, v5

    .line 849
    move-object/from16 v3, v22

    .line 850
    .line 851
    move-object/from16 v5, p2

    .line 852
    .line 853
    invoke-direct/range {v0 .. v6}, Lcom/android/billingclient/api/q;-><init>(Lcom/android/billingclient/api/b;ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/d;Landroid/os/Bundle;)V

    .line 854
    .line 855
    .line 856
    iget-object v12, v1, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    .line 857
    .line 858
    invoke-virtual {v1}, Lcom/android/billingclient/api/b;->q()Ljava/util/concurrent/ExecutorService;

    .line 859
    .line 860
    .line 861
    move-result-object v13

    .line 862
    const-wide/16 v9, 0x1388

    .line 863
    .line 864
    const/4 v11, 0x0

    .line 865
    move-object v8, v0

    .line 866
    invoke-static/range {v8 .. v13}, Lcom/android/billingclient/api/b;->r(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 867
    .line 868
    .line 869
    move-result-object v0

    .line 870
    goto :goto_8

    .line 871
    :cond_1f
    move-object/from16 v15, p1

    .line 872
    .line 873
    move-object v14, v4

    .line 874
    move-wide/from16 v19, v5

    .line 875
    .line 876
    move-object v4, v9

    .line 877
    move-object/from16 v3, v22

    .line 878
    .line 879
    new-instance v8, Lcom/android/billingclient/api/r;

    .line 880
    .line 881
    invoke-direct {v8, v1, v3, v4}, Lcom/android/billingclient/api/r;-><init>(Lcom/android/billingclient/api/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 882
    .line 883
    .line 884
    iget-object v12, v1, Lcom/android/billingclient/api/b;->e:Landroid/os/Handler;

    .line 885
    .line 886
    invoke-virtual {v1}, Lcom/android/billingclient/api/b;->q()Ljava/util/concurrent/ExecutorService;

    .line 887
    .line 888
    .line 889
    move-result-object v13

    .line 890
    const-wide/16 v9, 0x1388

    .line 891
    .line 892
    const/4 v11, 0x0

    .line 893
    invoke-static/range {v8 .. v13}, Lcom/android/billingclient/api/b;->r(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 894
    .line 895
    .line 896
    move-result-object v0

    .line 897
    :goto_8
    if-nez v0, :cond_20

    .line 898
    .line 899
    :try_start_2
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->P:Lcom/google/android/gms/internal/play_billing/B3;

    .line 900
    .line 901
    sget-object v4, Lcom/android/billingclient/api/a0;->c:Lcom/android/billingclient/api/e;
    :try_end_2
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    .line 902
    .line 903
    const/4 v3, 0x2

    .line 904
    move-wide/from16 v5, v19

    .line 905
    .line 906
    :try_start_3
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/b;->k0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;JZ)V

    .line 907
    .line 908
    .line 909
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 910
    .line 911
    .line 912
    return-object v4

    .line 913
    :catch_1
    move-exception v0

    .line 914
    goto/16 :goto_f

    .line 915
    .line 916
    :catch_2
    move-exception v0

    .line 917
    goto/16 :goto_10

    .line 918
    .line 919
    :catch_3
    move-exception v0

    .line 920
    goto/16 :goto_10

    .line 921
    .line 922
    :catch_4
    move-exception v0

    .line 923
    move-wide/from16 v5, v19

    .line 924
    .line 925
    goto/16 :goto_f

    .line 926
    .line 927
    :catch_5
    move-exception v0

    .line 928
    :goto_9
    move-wide/from16 v5, v19

    .line 929
    .line 930
    goto/16 :goto_10

    .line 931
    .line 932
    :catch_6
    move-exception v0

    .line 933
    goto :goto_9

    .line 934
    :cond_20
    move-wide/from16 v5, v19

    .line 935
    .line 936
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 937
    .line 938
    const-wide/16 v3, 0x1388

    .line 939
    .line 940
    invoke-interface {v0, v3, v4, v2}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v0

    .line 944
    move-object v2, v0

    .line 945
    check-cast v2, Landroid/os/Bundle;

    .line 946
    .line 947
    const-string v0, "BillingClient"

    .line 948
    .line 949
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/play_billing/Q;->b(Landroid/os/Bundle;Ljava/lang/String;)I

    .line 950
    .line 951
    .line 952
    move-result v0

    .line 953
    const-string v3, "BillingClient"

    .line 954
    .line 955
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/Q;->i(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 956
    .line 957
    .line 958
    move-result-object v3

    .line 959
    if-eqz v0, :cond_26

    .line 960
    .line 961
    const-string v4, "BillingClient"

    .line 962
    .line 963
    const-string v8, "Unable to buy item, Error response code: "

    .line 964
    .line 965
    invoke-static {v0, v8}, Lcom/android/billingclient/api/n;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 966
    .line 967
    .line 968
    move-result-object v8

    .line 969
    invoke-static {v4, v8}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 970
    .line 971
    .line 972
    invoke-static {v0, v3}, Lcom/android/billingclient/api/a0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/e;

    .line 973
    .line 974
    .line 975
    move-result-object v4

    .line 976
    const-string v3, "BillingClient"
    :try_end_3
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 977
    .line 978
    if-nez v2, :cond_21

    .line 979
    .line 980
    :try_start_4
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->r:Lcom/google/android/gms/internal/play_billing/B3;

    .line 981
    .line 982
    goto :goto_b

    .line 983
    :catchall_1
    move-exception v0

    .line 984
    goto :goto_a

    .line 985
    :cond_21
    const-string v0, "LOG_REASON"

    .line 986
    .line 987
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 988
    .line 989
    .line 990
    move-result-object v0

    .line 991
    if-nez v0, :cond_22

    .line 992
    .line 993
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->r:Lcom/google/android/gms/internal/play_billing/B3;

    .line 994
    .line 995
    goto :goto_b

    .line 996
    :cond_22
    instance-of v8, v0, Ljava/lang/Integer;

    .line 997
    .line 998
    if-eqz v8, :cond_23

    .line 999
    .line 1000
    check-cast v0, Ljava/lang/Integer;

    .line 1001
    .line 1002
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1003
    .line 1004
    .line 1005
    move-result v0

    .line 1006
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/B3;->a(I)Lcom/google/android/gms/internal/play_billing/B3;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v0

    .line 1010
    goto :goto_b

    .line 1011
    :cond_23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v0

    .line 1015
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v0

    .line 1019
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1020
    .line 1021
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 1022
    .line 1023
    .line 1024
    const-string v9, "Unexpected type for bundle log reason: "

    .line 1025
    .line 1026
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1027
    .line 1028
    .line 1029
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1030
    .line 1031
    .line 1032
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v0

    .line 1036
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 1037
    .line 1038
    .line 1039
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->r:Lcom/google/android/gms/internal/play_billing/B3;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 1040
    .line 1041
    goto :goto_b

    .line 1042
    :goto_a
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v0

    .line 1046
    const-string v8, "Failed to get log reason from bundle: "

    .line 1047
    .line 1048
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v0

    .line 1052
    invoke-virtual {v8, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v0

    .line 1056
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 1057
    .line 1058
    .line 1059
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->r:Lcom/google/android/gms/internal/play_billing/B3;

    .line 1060
    .line 1061
    :goto_b
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->r:Lcom/google/android/gms/internal/play_billing/B3;

    .line 1062
    .line 1063
    if-ne v0, v3, :cond_24

    .line 1064
    .line 1065
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->N:Lcom/google/android/gms/internal/play_billing/B3;

    .line 1066
    .line 1067
    :cond_24
    move-object v3, v0

    .line 1068
    const-string v8, "BillingClient"
    :try_end_5
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 1069
    .line 1070
    if-nez v2, :cond_25

    .line 1071
    .line 1072
    :goto_c
    move-object v2, v3

    .line 1073
    goto :goto_d

    .line 1074
    :cond_25
    :try_start_6
    const-string v0, "ADDITIONAL_LOG_DETAILS"

    .line 1075
    .line 1076
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 1080
    move-object v14, v0

    .line 1081
    goto :goto_c

    .line 1082
    :catchall_2
    move-exception v0

    .line 1083
    :try_start_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v0

    .line 1087
    const-string v2, "Failed to get additional log details from bundle: "

    .line 1088
    .line 1089
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v0

    .line 1093
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v0

    .line 1097
    invoke-static {v8, v0}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_7 .. :try_end_7} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_2
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 1098
    .line 1099
    .line 1100
    goto :goto_c

    .line 1101
    :goto_d
    const/4 v3, 0x2

    .line 1102
    move v8, v7

    .line 1103
    move-wide v6, v5

    .line 1104
    move-object v5, v14

    .line 1105
    :try_start_8
    invoke-direct/range {v1 .. v8}, Lcom/android/billingclient/api/b;->l0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;JZ)V
    :try_end_8
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_8 .. :try_end_8} :catch_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_7

    .line 1106
    .line 1107
    .line 1108
    move-wide v5, v6

    .line 1109
    move v7, v8

    .line 1110
    :try_start_9
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 1111
    .line 1112
    .line 1113
    return-object v4

    .line 1114
    :catch_7
    move-exception v0

    .line 1115
    move-wide v5, v6

    .line 1116
    move v7, v8

    .line 1117
    goto :goto_f

    .line 1118
    :catch_8
    move-exception v0

    .line 1119
    :goto_e
    move-wide v5, v6

    .line 1120
    move v7, v8

    .line 1121
    goto :goto_10

    .line 1122
    :catch_9
    move-exception v0

    .line 1123
    goto :goto_e

    .line 1124
    :cond_26
    new-instance v0, Landroid/content/Intent;

    .line 1125
    .line 1126
    const-class v3, Lcom/android/billingclient/api/ProxyBillingActivity;

    .line 1127
    .line 1128
    invoke-direct {v0, v15, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 1129
    .line 1130
    .line 1131
    const-string v3, "BUY_INTENT"

    .line 1132
    .line 1133
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v2

    .line 1137
    check-cast v2, Landroid/app/PendingIntent;

    .line 1138
    .line 1139
    const-string v3, "BUY_INTENT"

    .line 1140
    .line 1141
    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 1142
    .line 1143
    .line 1144
    const-string v2, "billingClientTransactionId"

    .line 1145
    .line 1146
    invoke-virtual {v0, v2, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 1147
    .line 1148
    .line 1149
    const-string v2, "wasServiceAutoReconnected"

    .line 1150
    .line 1151
    invoke-virtual {v0, v2, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 1152
    .line 1153
    .line 1154
    invoke-virtual {v15, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_9
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_9 .. :try_end_9} :catch_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_2
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1

    .line 1155
    .line 1156
    .line 1157
    sget-object v0, Lcom/android/billingclient/api/a0;->i:Lcom/android/billingclient/api/e;

    .line 1158
    .line 1159
    return-object v0

    .line 1160
    :goto_f
    const-string v2, "BillingClient"

    .line 1161
    .line 1162
    const-string v3, "Exception while launching billing flow. Try to reconnect"

    .line 1163
    .line 1164
    invoke-static {v2, v3, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1165
    .line 1166
    .line 1167
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->v:Lcom/google/android/gms/internal/play_billing/B3;

    .line 1168
    .line 1169
    sget-object v4, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 1170
    .line 1171
    const/4 v3, 0x2

    .line 1172
    invoke-static {v0}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v0

    .line 1176
    move v8, v7

    .line 1177
    move-wide v6, v5

    .line 1178
    move-object v5, v0

    .line 1179
    invoke-direct/range {v1 .. v8}, Lcom/android/billingclient/api/b;->l0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;JZ)V

    .line 1180
    .line 1181
    .line 1182
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 1183
    .line 1184
    .line 1185
    return-object v4

    .line 1186
    :goto_10
    const-string v2, "BillingClient"

    .line 1187
    .line 1188
    const-string v3, "Time out while launching billing flow. Try to reconnect"

    .line 1189
    .line 1190
    invoke-static {v2, v3, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1191
    .line 1192
    .line 1193
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->u:Lcom/google/android/gms/internal/play_billing/B3;

    .line 1194
    .line 1195
    sget-object v4, Lcom/android/billingclient/api/a0;->k:Lcom/android/billingclient/api/e;

    .line 1196
    .line 1197
    const/4 v3, 0x2

    .line 1198
    invoke-static {v0}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v0

    .line 1202
    move v8, v7

    .line 1203
    move-wide v6, v5

    .line 1204
    move-object v5, v0

    .line 1205
    invoke-direct/range {v1 .. v8}, Lcom/android/billingclient/api/b;->l0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;Ljava/lang/String;JZ)V

    .line 1206
    .line 1207
    .line 1208
    invoke-virtual {v1, v4}, Lcom/android/billingclient/api/b;->M0(Lcom/android/billingclient/api/e;)Lcom/android/billingclient/api/e;

    .line 1209
    .line 1210
    .line 1211
    return-object v4

    .line 1212
    :goto_11
    :try_start_a
    monitor-exit v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 1213
    throw v0

    .line 1214
    :cond_27
    sget-object v2, Lcom/google/android/gms/internal/play_billing/B3;->C:Lcom/google/android/gms/internal/play_billing/B3;

    .line 1215
    .line 1216
    sget-object v4, Lcom/android/billingclient/api/a0;->E:Lcom/android/billingclient/api/e;

    .line 1217
    .line 1218
    const/4 v3, 0x2

    .line 1219
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/b;->i0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;J)V

    .line 1220
    .line 1221
    .line 1222
    return-object v4
.end method

.method public h(Lcom/android/billingclient/api/j;Lx3/z;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/android/billingclient/api/z;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/android/billingclient/api/z;-><init>(Lcom/android/billingclient/api/b;Lx3/z;Lcom/android/billingclient/api/j;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lcom/android/billingclient/api/A;

    .line 7
    .line 8
    invoke-direct {v3, p0, p2}, Lcom/android/billingclient/api/A;-><init>(Lcom/android/billingclient/api/b;Lx3/z;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->B()Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->q()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-wide/16 v1, 0x7530

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lcom/android/billingclient/api/b;->r(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->E()Lcom/android/billingclient/api/e;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->P:Lcom/google/android/gms/internal/play_billing/B3;

    .line 32
    .line 33
    const/4 v1, 0x7

    .line 34
    invoke-direct {p0, v0, v1, p1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lcom/android/billingclient/api/k;

    .line 38
    .line 39
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-direct {v0, v1, v2}, Lcom/android/billingclient/api/k;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p2, p1, v0}, Lx3/z;->a(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/k;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method

.method public final i(Lx3/D;Lx3/B;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lx3/D;->c()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lx3/D;->a()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    new-instance v1, Lcom/android/billingclient/api/C;

    .line 10
    .line 11
    invoke-direct {v1, p0, p2, v0, p1}, Lcom/android/billingclient/api/C;-><init>(Lcom/android/billingclient/api/b;Lx3/B;Ljava/lang/String;Z)V

    .line 12
    .line 13
    .line 14
    new-instance v4, Lcom/android/billingclient/api/p;

    .line 15
    .line 16
    invoke-direct {v4, p0, p2}, Lcom/android/billingclient/api/p;-><init>(Lcom/android/billingclient/api/b;Lx3/B;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->B()Landroid/os/Handler;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->q()Ljava/util/concurrent/ExecutorService;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    const-wide/16 v2, 0x7530

    .line 28
    .line 29
    invoke-static/range {v1 .. v6}, Lcom/android/billingclient/api/b;->r(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    invoke-direct {p0}, Lcom/android/billingclient/api/b;->E()Lcom/android/billingclient/api/e;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->P:Lcom/google/android/gms/internal/play_billing/B3;

    .line 40
    .line 41
    const/16 v1, 0x9

    .line 42
    .line 43
    invoke-direct {p0, v0, v1, p1}, Lcom/android/billingclient/api/b;->h0(Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-interface {p2, p1, v0}, Lx3/B;->a(Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method

.method public j(Lx3/i;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/android/billingclient/api/b;->v0(Lx3/i;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method final declared-synchronized q()Ljava/util/concurrent/ExecutorService;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->L:Ljava/util/concurrent/ExecutorService;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget v0, Lcom/google/android/gms/internal/play_billing/Q;->a:I

    .line 7
    .line 8
    new-instance v1, Lcom/android/billingclient/api/B;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/android/billingclient/api/B;-><init>(Lcom/android/billingclient/api/b;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/android/billingclient/api/b;->L:Ljava/util/concurrent/ExecutorService;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/android/billingclient/api/b;->L:Ljava/util/concurrent/ExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-object v0

    .line 26
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw v0
.end method
