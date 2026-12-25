.class public final synthetic Lcom/android/billingclient/api/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/I;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/I;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/G;->a:Lcom/android/billingclient/api/I;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/android/billingclient/api/G;->a:Lcom/android/billingclient/api/I;

    invoke-static {v0}, Lcom/android/billingclient/api/I;->a(Lcom/android/billingclient/api/I;)Ljava/lang/Object;

    const/4 v0, 0x0

    return-object v0
.end method
