.class public final LN8/j$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN8/j;->h(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function1;

.field final synthetic b:Lbb/D;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function1;Lbb/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN8/j$d;->a:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iput-object p2, p0, LN8/j$d;->b:Lbb/D;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onPurchaseError(LM8/T;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN8/j$d;->a:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LN8/j$d;->b:Lbb/D;

    .line 12
    .line 13
    iget-object v0, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string v0, "resumer"

    .line 18
    .line 19
    invoke-static {v0}, Lbb/n;->t(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    check-cast v0, LN8/m;

    .line 25
    .line 26
    :goto_0
    invoke-static {p1}, LN8/j;->q(LM8/T;)LM8/k1;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, p1}, LN8/m;->d(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
