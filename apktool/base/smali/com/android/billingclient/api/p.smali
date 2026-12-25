.class public final synthetic Lcom/android/billingclient/api/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/android/billingclient/api/b;

.field public final synthetic r:Lx3/B;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Lx3/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/p;->q:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/android/billingclient/api/p;->r:Lx3/B;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lcom/android/billingclient/api/p;->q:Lcom/android/billingclient/api/b;

    iget-object v1, p0, Lcom/android/billingclient/api/p;->r:Lx3/B;

    invoke-static {v0, v1}, Lcom/android/billingclient/api/b;->t(Lcom/android/billingclient/api/b;Lx3/B;)V

    return-void
.end method
