.class public final synthetic LM8/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lbb/D;

.field public final synthetic r:LM8/i0;

.field public final synthetic s:Lcom/android/billingclient/api/a;


# direct methods
.method public synthetic constructor <init>(Lbb/D;LM8/i0;Lcom/android/billingclient/api/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/X;->q:Lbb/D;

    iput-object p2, p0, LM8/X;->r:LM8/i0;

    iput-object p3, p0, LM8/X;->s:Lcom/android/billingclient/api/a;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LM8/X;->q:Lbb/D;

    iget-object v1, p0, LM8/X;->r:LM8/i0;

    iget-object v2, p0, LM8/X;->s:Lcom/android/billingclient/api/a;

    invoke-static {v0, v1, v2}, LM8/i0;->A(Lbb/D;LM8/i0;Lcom/android/billingclient/api/a;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
