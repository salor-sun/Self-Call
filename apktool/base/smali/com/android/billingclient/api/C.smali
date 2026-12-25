.class final Lcom/android/billingclient/api/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field final synthetic a:Lx3/B;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Z

.field final synthetic d:Lcom/android/billingclient/api/b;


# direct methods
.method constructor <init>(Lcom/android/billingclient/api/b;Lx3/B;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/android/billingclient/api/C;->a:Lx3/B;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/android/billingclient/api/C;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-boolean p4, p0, Lcom/android/billingclient/api/C;->c:Z

    .line 6
    .line 7
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/android/billingclient/api/C;->d:Lcom/android/billingclient/api/b;

    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final bridge synthetic call()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/C;->d:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    invoke-static {}, Lcom/android/billingclient/api/f0;->b()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    invoke-static {v0, v1, v2}, Lcom/android/billingclient/api/b;->b0(Lcom/android/billingclient/api/b;J)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/16 v2, 0x9

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->s:Lcom/google/android/gms/internal/play_billing/B3;

    .line 16
    .line 17
    sget-object v3, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 18
    .line 19
    invoke-static {v0, v1, v2, v3}, Lcom/android/billingclient/api/b;->y(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/android/billingclient/api/C;->a:Lx3/B;

    .line 23
    .line 24
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v0, v3, v1}, Lx3/B;->a(Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v1, p0, Lcom/android/billingclient/api/C;->b:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    const-string v1, "BillingClient"

    .line 41
    .line 42
    const-string v3, "Please provide a valid product type."

    .line 43
    .line 44
    invoke-static {v1, v3}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->o0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 48
    .line 49
    sget-object v3, Lcom/android/billingclient/api/a0;->e:Lcom/android/billingclient/api/e;

    .line 50
    .line 51
    invoke-static {v0, v1, v2, v3}, Lcom/android/billingclient/api/b;->y(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/B3;ILcom/android/billingclient/api/e;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/android/billingclient/api/C;->a:Lx3/B;

    .line 55
    .line 56
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-interface {v0, v3, v1}, Lx3/B;->a(Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget-boolean v3, p0, Lcom/android/billingclient/api/C;->c:Z

    .line 65
    .line 66
    invoke-static {v0, v1, v3, v2}, Lcom/android/billingclient/api/b;->x(Lcom/android/billingclient/api/b;Ljava/lang/String;ZI)Lx3/U;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lx3/U;->b()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    if-eqz v1, :cond_2

    .line 75
    .line 76
    iget-object v1, p0, Lcom/android/billingclient/api/C;->a:Lx3/B;

    .line 77
    .line 78
    invoke-virtual {v0}, Lx3/U;->a()Lcom/android/billingclient/api/e;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v0}, Lx3/U;->b()Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-interface {v1, v2, v0}, Lx3/B;->a(Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    iget-object v1, p0, Lcom/android/billingclient/api/C;->a:Lx3/B;

    .line 91
    .line 92
    invoke-virtual {v0}, Lx3/U;->a()Lcom/android/billingclient/api/e;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S;->s()Lcom/google/android/gms/internal/play_billing/S;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-interface {v1, v0, v2}, Lx3/B;->a(Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 101
    .line 102
    .line 103
    :goto_0
    const/4 v0, 0x0

    .line 104
    return-object v0
.end method
