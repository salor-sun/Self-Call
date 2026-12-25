.class public final Lv9/g$J;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv9/g;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:Lv9/g;


# direct methods
.method public constructor <init>(LQa/e;Lv9/g;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lv9/g$J;->w:Lv9/g;

    .line 2
    .line 3
    const/4 p2, 0x3

    .line 4
    invoke-direct {p0, p2, p1}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, [Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, LQa/e;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lv9/g$J;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lv9/g$J;->u:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lv9/g$J;->v:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, [Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    aget-object v3, p1, v1

    .line 33
    .line 34
    aget-object p1, p1, v2

    .line 35
    .line 36
    check-cast p1, Lexpo/modules/image/records/ImageLoadOptions;

    .line 37
    .line 38
    check-cast v3, Lexpo/modules/image/records/SourceMap;

    .line 39
    .line 40
    new-instance v4, Lv9/p;

    .line 41
    .line 42
    iget-object v5, p0, Lv9/g$J;->w:Lv9/g;

    .line 43
    .line 44
    invoke-virtual {v5}, LW9/c;->a()LL9/c;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    new-instance p1, Lexpo/modules/image/records/ImageLoadOptions;

    .line 51
    .line 52
    const/4 v6, 0x3

    .line 53
    const/4 v7, 0x0

    .line 54
    invoke-direct {p1, v1, v1, v6, v7}, Lexpo/modules/image/records/ImageLoadOptions;-><init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    invoke-direct {v4, v5, v3, p1}, Lv9/p;-><init>(LL9/c;Lexpo/modules/image/records/SourceMap;Lexpo/modules/image/records/ImageLoadOptions;)V

    .line 58
    .line 59
    .line 60
    iput v2, p0, Lv9/g$J;->u:I

    .line 61
    .line 62
    invoke-virtual {v4, p0}, Lv9/p;->b(LQa/e;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-ne p1, v0, :cond_3

    .line 67
    .line 68
    return-object v0

    .line 69
    :cond_3
    return-object p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lv9/g$J;

    .line 2
    .line 3
    iget-object v0, p0, Lv9/g$J;->w:Lv9/g;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lv9/g$J;-><init>(LQa/e;Lv9/g;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lv9/g$J;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lv9/g$J;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
