.class public final LE/Y$i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/Y$i;->a(LAc/d;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LAc/d;


# direct methods
.method public constructor <init>(LAc/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/Y$i$a;->q:LAc/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, LE/Y$i$a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LE/Y$i$a$a;

    .line 7
    .line 8
    iget v1, v0, LE/Y$i$a$a;->u:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LE/Y$i$a$a;->u:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LE/Y$i$a$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LE/Y$i$a$a;-><init>(LE/Y$i$a;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LE/Y$i$a$a;->t:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LE/Y$i$a$a;->u:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, LE/Y$i$a;->q:LAc/d;

    .line 54
    .line 55
    move-object v2, p1

    .line 56
    check-cast v2, Ljava/util/Map;

    .line 57
    .line 58
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    xor-int/2addr v2, v3

    .line 63
    invoke-static {v2}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    iput v3, v0, LE/Y$i$a$a;->u:I

    .line 74
    .line 75
    invoke-interface {p2, p1, v0}, LAc/d;->d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    :goto_1
    sget-object p1, LMa/D;->a:LMa/D;

    .line 83
    .line 84
    return-object p1
.end method
