.class final LN8/j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN8/j;->g(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function1;

.field final synthetic b:Lbb/D;

.field final synthetic c:Lbb/D;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function1;Lbb/D;Lbb/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN8/j$a;->a:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iput-object p2, p0, LN8/j$a;->b:Lbb/D;

    .line 4
    .line 5
    iput-object p3, p0, LN8/j$a;->c:Lbb/D;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onDeveloperProvidedBilling(LM8/r;)V
    .locals 3

    .line 1
    const-string v0, "details"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN8/j$a;->a:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    iget-object v1, p0, LN8/j$a;->b:Lbb/D;

    .line 9
    .line 10
    iget-object v1, v1, Lbb/D;->q:Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const-string v1, "listener"

    .line 16
    .line 17
    invoke-static {v1}, Lbb/n;->t(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    move-object v1, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    check-cast v1, Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;

    .line 23
    .line 24
    :goto_0
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LN8/j$a;->c:Lbb/D;

    .line 28
    .line 29
    iget-object v0, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 30
    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    const-string v0, "resumer"

    .line 34
    .line 35
    invoke-static {v0}, Lbb/n;->t(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-object v2, v0

    .line 40
    check-cast v2, LN8/m;

    .line 41
    .line 42
    :goto_1
    invoke-virtual {v2, p1}, LN8/m;->d(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
