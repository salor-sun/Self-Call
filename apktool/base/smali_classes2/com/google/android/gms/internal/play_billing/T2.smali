.class public final Lcom/google/android/gms/internal/play_billing/T2;
.super Lcom/google/android/gms/internal/play_billing/a2;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/B2;


# direct methods
.method synthetic constructor <init>(Lcom/google/android/gms/internal/play_billing/V2;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/W2;->D()Lcom/google/android/gms/internal/play_billing/W2;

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
.method public final n(Ljava/lang/String;Lcom/google/android/gms/internal/play_billing/o3;)Lcom/google/android/gms/internal/play_billing/T2;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/a2;->r:Lcom/google/android/gms/internal/play_billing/c2;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/c2;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/a2;->m()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/a2;->r:Lcom/google/android/gms/internal/play_billing/c2;

    .line 16
    .line 17
    check-cast v0, Lcom/google/android/gms/internal/play_billing/W2;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W2;->E(Lcom/google/android/gms/internal/play_billing/W2;)Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-object p0
.end method
