.class public final LO/k;
.super LL/d;
.source "SourceFile"

# interfaces
.implements LG/R0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO/k$a;,
        LO/k$b;
    }
.end annotation


# static fields
.field public static final w:LO/k$b;

.field public static final x:I

.field private static final y:LO/k;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LO/k$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LO/k$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LO/k;->w:LO/k$b;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, LO/k;->x:I

    .line 12
    .line 13
    new-instance v0, LO/k;

    .line 14
    .line 15
    sget-object v1, LL/t;->e:LL/t$a;

    .line 16
    .line 17
    invoke-virtual {v1}, LL/t$a;->a()LL/t;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>"

    .line 22
    .line 23
    invoke-static {v1, v2}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-direct {v0, v1, v2}, LO/k;-><init>(LL/t;I)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LO/k;->y:LO/k;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(LL/t;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LL/d;-><init>(LL/t;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic z()LO/k;
    .locals 1

    .line 1
    sget-object v0, LO/k;->y:LO/k;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public A()LO/k$a;
    .locals 1

    .line 1
    new-instance v0, LO/k$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO/k$a;-><init>(LO/k;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge B(LG/D;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, LL/d;->containsKey(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge C(LG/h2;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, LNa/f;->containsValue(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge E(LG/D;)LG/h2;
    .locals 0

    .line 1
    invoke-super {p0, p1}, LL/d;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LG/h2;

    .line 6
    .line 7
    return-object p1
.end method

.method public bridge F(LG/D;LG/h2;)LG/h2;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Ljava/util/Map;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LG/h2;

    .line 6
    .line 7
    return-object p1
.end method

.method public a(LG/D;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LG/J;->b(LG/R0;LG/D;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic builder()LG/R0$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LO/k;->A()LO/k$a;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic builder()LJ/f$a;
    .locals 1

    .line 2
    invoke-virtual {p0}, LO/k;->A()LO/k$a;

    move-result-object v0

    return-object v0
.end method

.method public final bridge containsKey(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LG/D;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, LG/D;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LO/k;->B(LG/D;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final bridge containsValue(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LG/h2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, LG/h2;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LO/k;->C(LG/h2;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final bridge synthetic get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    instance-of v0, p1, LG/D;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    check-cast p1, LG/D;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LO/k;->E(LG/D;)LG/h2;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final bridge synthetic getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    instance-of v0, p1, LG/D;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object p2

    .line 6
    :cond_0
    check-cast p1, LG/D;

    .line 7
    .line 8
    check-cast p2, LG/h2;

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2}, LO/k;->F(LG/D;LG/h2;)LG/h2;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public j(LG/D;LG/h2;)LG/R0;
    .locals 3

    .line 1
    invoke-virtual {p0}, LL/d;->v()LL/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, p1, p2, v2}, LL/t;->P(ILjava/lang/Object;Ljava/lang/Object;I)LL/t$b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p2, LO/k;

    .line 18
    .line 19
    invoke-virtual {p1}, LL/t$b;->a()LL/t;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0}, LNa/f;->size()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {p1}, LL/t$b;->b()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    add-int/2addr v1, p1

    .line 32
    invoke-direct {p2, v0, v1}, LO/k;-><init>(LL/t;I)V

    .line 33
    .line 34
    .line 35
    return-object p2
.end method

.method public bridge synthetic r()LL/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, LO/k;->A()LO/k$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
