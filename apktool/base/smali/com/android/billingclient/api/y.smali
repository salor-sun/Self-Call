.class public final synthetic Lcom/android/billingclient/api/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/android/billingclient/api/b;

.field public final synthetic r:Lx3/q;

.field public final synthetic s:Lx3/p;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Lx3/q;Lx3/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/y;->q:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/android/billingclient/api/y;->r:Lx3/q;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/android/billingclient/api/y;->s:Lx3/p;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/android/billingclient/api/y;->q:Lcom/android/billingclient/api/b;

    iget-object v1, p0, Lcom/android/billingclient/api/y;->r:Lx3/q;

    iget-object v2, p0, Lcom/android/billingclient/api/y;->s:Lx3/p;

    invoke-static {v0, v1, v2}, Lcom/android/billingclient/api/b;->s(Lcom/android/billingclient/api/b;Lx3/q;Lx3/p;)V

    return-void
.end method
