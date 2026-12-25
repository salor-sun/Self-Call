.class final Lv/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv/p;


# instance fields
.field private final a:Lkotlin/jvm/functions/Function1;

.field private final b:Lv/k;

.field private final c:Lu/s;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv/a;->a:Lkotlin/jvm/functions/Function1;

    .line 5
    .line 6
    new-instance p1, Lv/a$b;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lv/a$b;-><init>(Lv/a;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lv/a;->b:Lv/k;

    .line 12
    .line 13
    new-instance p1, Lu/s;

    .line 14
    .line 15
    invoke-direct {p1}, Lu/s;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lv/a;->c:Lu/s;

    .line 19
    .line 20
    return-void
.end method

.method public static final synthetic c(Lv/a;)Lv/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lv/a;->b:Lv/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lv/a;)Lu/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lv/a;->c:Lu/s;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public b(Lu/q;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lv/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Lv/a$a;-><init>(Lv/a;Lu/q;Lkotlin/jvm/functions/Function2;LQa/e;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p3}, Lxc/O;->e(Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-ne p1, p2, :cond_0

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 19
    .line 20
    return-object p1
.end method

.method public final e()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, Lv/a;->a:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method
