.class public final synthetic Lcom/android/billingclient/api/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/android/billingclient/api/X;

.field public final synthetic r:Lcom/android/billingclient/api/j;

.field public final synthetic s:Lx3/z;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/X;Lcom/android/billingclient/api/j;Lx3/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/N;->q:Lcom/android/billingclient/api/X;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/android/billingclient/api/N;->r:Lcom/android/billingclient/api/j;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/android/billingclient/api/N;->s:Lx3/z;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/android/billingclient/api/N;->q:Lcom/android/billingclient/api/X;

    iget-object v1, p0, Lcom/android/billingclient/api/N;->r:Lcom/android/billingclient/api/j;

    iget-object v2, p0, Lcom/android/billingclient/api/N;->s:Lx3/z;

    invoke-static {v0, v1, v2}, Lcom/android/billingclient/api/X;->Z0(Lcom/android/billingclient/api/X;Lcom/android/billingclient/api/j;Lx3/z;)V

    return-void
.end method
