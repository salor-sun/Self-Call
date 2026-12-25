.class final LM8/i0$P$a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$P$a;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Lbb/D;

.field final synthetic r:LM8/i0;

.field final synthetic s:Lcom/android/billingclient/api/a;


# direct methods
.method constructor <init>(Lbb/D;LM8/i0;Lcom/android/billingclient/api/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$P$a$d;->q:Lbb/D;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$P$a$d;->r:LM8/i0;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$P$a$d;->s:Lcom/android/billingclient/api/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, LM8/i0$P$a$d;->q:Lbb/D;

    .line 2
    .line 3
    iget-object v0, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LM8/i0$P$a$d;->r:LM8/i0;

    .line 10
    .line 11
    iget-object v2, p0, LM8/i0$P$a$d;->s:Lcom/android/billingclient/api/a;

    .line 12
    .line 13
    invoke-static {v1, v2, v0}, LM8/i0;->L(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM8/i0$P$a$d;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
