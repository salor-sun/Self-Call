.class public final synthetic Lcom/android/billingclient/api/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/D4;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/X;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/X;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/P;->a:Lcom/android/billingclient/api/X;

    iput p2, p0, Lcom/android/billingclient/api/P;->b:I

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/internal/play_billing/B4;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/P;->a:Lcom/android/billingclient/api/X;

    iget v1, p0, Lcom/android/billingclient/api/P;->b:I

    invoke-static {v0, v1, p1}, Lcom/android/billingclient/api/X;->g1(Lcom/android/billingclient/api/X;ILcom/google/android/gms/internal/play_billing/B4;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
