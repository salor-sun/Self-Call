.class public final synthetic Lcom/android/billingclient/api/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/android/billingclient/api/X;

.field public final synthetic r:Lx3/p;

.field public final synthetic s:Lx3/q;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/X;Lx3/p;Lx3/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/O;->q:Lcom/android/billingclient/api/X;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/android/billingclient/api/O;->r:Lx3/p;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/android/billingclient/api/O;->s:Lx3/q;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/android/billingclient/api/O;->q:Lcom/android/billingclient/api/X;

    iget-object v1, p0, Lcom/android/billingclient/api/O;->r:Lx3/p;

    iget-object v2, p0, Lcom/android/billingclient/api/O;->s:Lx3/q;

    invoke-static {v0, v1, v2}, Lcom/android/billingclient/api/X;->Y0(Lcom/android/billingclient/api/X;Lx3/p;Lx3/q;)V

    return-void
.end method
