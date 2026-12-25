.class final LN8/j$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN8/j;->g(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Lkotlin/jvm/functions/Function1;

.field final synthetic r:Lbb/D;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function1;Lbb/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN8/j$b;->q:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iput-object p2, p0, LN8/j$b;->r:Lbb/D;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LN8/j$b;->q:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iget-object v1, p0, LN8/j$b;->r:Lbb/D;

    .line 4
    .line 5
    iget-object v1, v1, Lbb/D;->q:Ljava/lang/Object;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const-string v1, "listener"

    .line 10
    .line 11
    invoke-static {v1}, Lbb/n;->t(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    check-cast v1, Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;

    .line 17
    .line 18
    :goto_0
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LN8/j$b;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
