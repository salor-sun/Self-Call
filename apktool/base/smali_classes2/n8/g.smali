.class public final Ln8/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk8/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln8/g$a;
    }
.end annotation


# instance fields
.field private final q:Lm8/c;

.field final r:Z


# direct methods
.method public constructor <init>(Lm8/c;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln8/g;->q:Lm8/c;

    .line 5
    .line 6
    iput-boolean p2, p0, Ln8/g;->r:Z

    .line 7
    .line 8
    return-void
.end method

.method private a(Lk8/d;Ljava/lang/reflect/Type;)Lk8/q;
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 2
    .line 3
    if-eq p2, v0, :cond_1

    .line 4
    .line 5
    const-class v0, Ljava/lang/Boolean;

    .line 6
    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p2}, Lr8/a;->b(Ljava/lang/reflect/Type;)Lr8/a;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p1, p2}, Lk8/d;->m(Lr8/a;)Lk8/q;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_1
    :goto_0
    sget-object p1, Ln8/m;->f:Lk8/q;

    .line 20
    .line 21
    return-object p1
.end method


# virtual methods
.method public c(Lk8/d;Lr8/a;)Lk8/q;
    .locals 11

    .line 1
    invoke-virtual {p2}, Lr8/a;->d()Ljava/lang/reflect/Type;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, Lr8/a;->c()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-class v2, Ljava/util/Map;

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1

    .line 19
    :cond_0
    invoke-static {v0, v1}, Lm8/b;->j(Ljava/lang/reflect/Type;Ljava/lang/Class;)[Ljava/lang/reflect/Type;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x0

    .line 24
    aget-object v2, v0, v1

    .line 25
    .line 26
    invoke-direct {p0, p1, v2}, Ln8/g;->a(Lk8/d;Ljava/lang/reflect/Type;)Lk8/q;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    const/4 v2, 0x1

    .line 31
    aget-object v3, v0, v2

    .line 32
    .line 33
    invoke-static {v3}, Lr8/a;->b(Ljava/lang/reflect/Type;)Lr8/a;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {p1, v3}, Lk8/d;->m(Lr8/a;)Lk8/q;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    iget-object v3, p0, Ln8/g;->q:Lm8/c;

    .line 42
    .line 43
    invoke-virtual {v3, p2}, Lm8/c;->b(Lr8/a;)Lm8/i;

    .line 44
    .line 45
    .line 46
    move-result-object v10

    .line 47
    new-instance v3, Ln8/g$a;

    .line 48
    .line 49
    aget-object v6, v0, v1

    .line 50
    .line 51
    aget-object v8, v0, v2

    .line 52
    .line 53
    move-object v4, p0

    .line 54
    move-object v5, p1

    .line 55
    invoke-direct/range {v3 .. v10}, Ln8/g$a;-><init>(Ln8/g;Lk8/d;Ljava/lang/reflect/Type;Lk8/q;Ljava/lang/reflect/Type;Lk8/q;Lm8/i;)V

    .line 56
    .line 57
    .line 58
    return-object v3
.end method
