.class public final Lcom/google/android/gms/internal/play_billing/m3;
.super Lcom/google/android/gms/internal/play_billing/a2;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/B2;


# direct methods
.method synthetic constructor <init>(Lcom/google/android/gms/internal/play_billing/n3;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/o3;->D()Lcom/google/android/gms/internal/play_billing/o3;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/play_billing/a2;-><init>(Lcom/google/android/gms/internal/play_billing/c2;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final n(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/m3;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/a2;->r:Lcom/google/android/gms/internal/play_billing/c2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/a2;->m()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/a2;->r:Lcom/google/android/gms/internal/play_billing/c2;

    .line 13
    .line 14
    check-cast v0, Lcom/google/android/gms/internal/play_billing/o3;

    .line 15
    .line 16
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/play_billing/o3;->F(Lcom/google/android/gms/internal/play_billing/o3;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method
