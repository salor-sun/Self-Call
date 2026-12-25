.class final Lcom/android/billingclient/api/y0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lx3/C;

.field private final c:Lx3/E;

.field private final d:Lx3/s;

.field private final e:Lcom/android/billingclient/api/Z;

.field private final f:Lcom/android/billingclient/api/x0;

.field private final g:Lcom/android/billingclient/api/x0;

.field private h:Z

.field private i:Lcom/google/android/gms/internal/play_billing/X;


# direct methods
.method constructor <init>(Landroid/content/Context;Lx3/C;Lx3/Q;Lx3/E;Lx3/s;Lcom/android/billingclient/api/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X;->s()Lcom/google/android/gms/internal/play_billing/X;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    iput-object p3, p0, Lcom/android/billingclient/api/y0;->i:Lcom/google/android/gms/internal/play_billing/X;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/android/billingclient/api/y0;->a:Landroid/content/Context;

    .line 11
    .line 12
    iput-object p2, p0, Lcom/android/billingclient/api/y0;->b:Lx3/C;

    .line 13
    .line 14
    iput-object p4, p0, Lcom/android/billingclient/api/y0;->c:Lx3/E;

    .line 15
    .line 16
    iput-object p5, p0, Lcom/android/billingclient/api/y0;->d:Lx3/s;

    .line 17
    .line 18
    iput-object p6, p0, Lcom/android/billingclient/api/y0;->e:Lcom/android/billingclient/api/Z;

    .line 19
    .line 20
    new-instance p1, Lcom/android/billingclient/api/x0;

    .line 21
    .line 22
    const/4 p2, 0x1

    .line 23
    invoke-direct {p1, p0, p2}, Lcom/android/billingclient/api/x0;-><init>(Lcom/android/billingclient/api/y0;Z)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/android/billingclient/api/y0;->f:Lcom/android/billingclient/api/x0;

    .line 27
    .line 28
    new-instance p1, Lcom/android/billingclient/api/x0;

    .line 29
    .line 30
    const/4 p2, 0x0

    .line 31
    invoke-direct {p1, p0, p2}, Lcom/android/billingclient/api/x0;-><init>(Lcom/android/billingclient/api/y0;Z)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/android/billingclient/api/y0;->g:Lcom/android/billingclient/api/x0;

    .line 35
    .line 36
    return-void
.end method

.method static bridge synthetic a(Lcom/android/billingclient/api/y0;)Lcom/android/billingclient/api/Z;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/y0;->e:Lcom/android/billingclient/api/Z;

    return-object p0
.end method

.method static bridge synthetic b(Lcom/android/billingclient/api/y0;)Lx3/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/y0;->d:Lx3/s;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic c(Lcom/android/billingclient/api/y0;)Lx3/C;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/y0;->b:Lx3/C;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic e(Lcom/android/billingclient/api/y0;)Lx3/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/y0;->c:Lx3/E;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic f(Lcom/android/billingclient/api/y0;)Lcom/google/android/gms/internal/play_billing/X;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/android/billingclient/api/y0;->i:Lcom/google/android/gms/internal/play_billing/X;

    return-object p0
.end method


# virtual methods
.method final d()Lx3/C;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/y0;->b:Lx3/C;

    .line 2
    .line 3
    return-object v0
.end method

.method final g()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/y0;->f:Lcom/android/billingclient/api/x0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/android/billingclient/api/y0;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/x0;->c(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/android/billingclient/api/y0;->g:Lcom/android/billingclient/api/x0;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/x0;->c(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method final h(Z)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    const-string v1, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Landroid/content/IntentFilter;

    .line 9
    .line 10
    const-string v2, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 11
    .line 12
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v2, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-boolean p1, p0, Lcom/android/billingclient/api/y0;->h:Z

    .line 21
    .line 22
    iget-object p1, p0, Lcom/android/billingclient/api/y0;->g:Lcom/android/billingclient/api/x0;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/android/billingclient/api/y0;->a:Landroid/content/Context;

    .line 25
    .line 26
    invoke-virtual {p1, v2, v1}, Lcom/android/billingclient/api/x0;->a(Landroid/content/Context;Landroid/content/IntentFilter;)V

    .line 27
    .line 28
    .line 29
    iget-boolean p1, p0, Lcom/android/billingclient/api/y0;->h:Z

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    iget-object p1, p0, Lcom/android/billingclient/api/y0;->f:Lcom/android/billingclient/api/x0;

    .line 34
    .line 35
    const-string v1, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST"

    .line 36
    .line 37
    invoke-virtual {p1, v2, v0, v1}, Lcom/android/billingclient/api/x0;->b(Landroid/content/Context;Landroid/content/IntentFilter;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget-object p1, p0, Lcom/android/billingclient/api/y0;->f:Lcom/android/billingclient/api/x0;

    .line 42
    .line 43
    invoke-virtual {p1, v2, v0}, Lcom/android/billingclient/api/x0;->a(Landroid/content/Context;Landroid/content/IntentFilter;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method final i(Lcom/google/android/gms/internal/play_billing/X;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/y0;->i:Lcom/google/android/gms/internal/play_billing/X;

    return-void
.end method
