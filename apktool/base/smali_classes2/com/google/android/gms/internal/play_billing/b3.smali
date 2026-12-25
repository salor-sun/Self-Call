.class final Lcom/google/android/gms/internal/play_billing/b3;
.super Lcom/google/android/gms/internal/play_billing/Z2;
.source "SourceFile"


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/Z2;-><init>()V

    return-void
.end method

.method static final a(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/a3;
    .locals 2

    .line 1
    check-cast p0, Lcom/google/android/gms/internal/play_billing/c2;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    .line 4
    .line 5
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/a3;->c()Lcom/google/android/gms/internal/play_billing/a3;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/a3;->f()Lcom/google/android/gms/internal/play_billing/a3;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->zzc:Lcom/google/android/gms/internal/play_billing/a3;

    .line 16
    .line 17
    :cond_0
    return-object v0
.end method
