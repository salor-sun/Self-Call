.class final Lcom/google/android/gms/internal/play_billing/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final q:Lcom/google/android/gms/internal/play_billing/r0;

.field final r:Lcom/google/android/gms/internal/play_billing/O0;


# direct methods
.method constructor <init>(Lcom/google/android/gms/internal/play_billing/r0;Lcom/google/android/gms/internal/play_billing/O0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/n0;->q:Lcom/google/android/gms/internal/play_billing/r0;

    iput-object p2, p0, Lcom/google/android/gms/internal/play_billing/n0;->r:Lcom/google/android/gms/internal/play_billing/O0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/n0;->q:Lcom/google/android/gms/internal/play_billing/r0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/x0;->q:Ljava/lang/Object;

    .line 4
    .line 5
    if-eq v0, p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/n0;->r:Lcom/google/android/gms/internal/play_billing/O0;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/n0;->q:Lcom/google/android/gms/internal/play_billing/r0;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/r0;->j(Lcom/google/android/gms/internal/play_billing/O0;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v1, p0, v0}, Lcom/google/android/gms/internal/play_billing/x0;->i(Lcom/google/android/gms/internal/play_billing/x0;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/n0;->q:Lcom/google/android/gms/internal/play_billing/r0;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/r0;->n(Lcom/google/android/gms/internal/play_billing/r0;Z)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method
