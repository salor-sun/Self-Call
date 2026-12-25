.class public final LK9/e$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK9/e;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LK9/e;


# direct methods
.method public constructor <init>(LK9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK9/e$e;->q:LK9/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;LL9/s;)V
    .locals 2

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "promise"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    aget-object p1, p1, v0

    .line 13
    .line 14
    check-cast p1, Ljava/lang/String;

    .line 15
    .line 16
    :try_start_0
    iget-object v0, p0, LK9/e$e;->q:LK9/e;

    .line 17
    .line 18
    invoke-static {v0}, LK9/e;->n(LK9/e;)Lf9/b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, LK9/e$a;

    .line 23
    .line 24
    invoke-direct {v1, p2}, LK9/e$a;-><init>(LL9/s;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, p1, v1}, Lf9/b;->b(Ljava/lang/String;Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ld9/d; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catch_0
    new-instance p1, LK9/a;

    .line 32
    .line 33
    invoke-direct {p1}, LK9/a;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2, p1}, LL9/s;->h(Lexpo/modules/kotlin/exception/CodedException;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, LL9/s;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LK9/e$e;->a([Ljava/lang/Object;LL9/s;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
