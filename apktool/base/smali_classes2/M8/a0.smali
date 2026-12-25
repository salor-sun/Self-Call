.class public final synthetic LM8/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lcom/android/billingclient/api/a;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/a0;->q:Lcom/android/billingclient/api/a;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/a0;->q:Lcom/android/billingclient/api/a;

    invoke-static {v0}, LM8/i0;->z(Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;

    move-result-object v0

    return-object v0
.end method
