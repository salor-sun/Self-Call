.class public final LZ8/m$v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ8/m;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LZ8/m;


# direct methods
.method public constructor <init>(LZ8/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/m$v;->q:LZ8/m;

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
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "promise"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LZ8/m$v;->q:LZ8/m;

    .line 12
    .line 13
    invoke-static {p1}, LZ8/m;->A(LZ8/m;)LI9/a;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, "android.permission.WRITE_CONTACTS"

    .line 18
    .line 19
    invoke-interface {p1, v0}, LI9/a;->f(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const-string v1, "android.permission.READ_CONTACTS"

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, LZ8/m$v;->q:LZ8/m;

    .line 28
    .line 29
    invoke-static {p1}, LZ8/m;->A(LZ8/m;)LI9/a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {p1, p2, v0}, LI9/a;->j(LI9/a;LL9/s;[Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget-object p1, p0, LZ8/m$v;->q:LZ8/m;

    .line 42
    .line 43
    invoke-static {p1}, LZ8/m;->A(LZ8/m;)LI9/a;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    filled-new-array {v1}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {p1, p2, v0}, LI9/a;->j(LI9/a;LL9/s;[Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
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
    invoke-virtual {p0, p1, p2}, LZ8/m$v;->a([Ljava/lang/Object;LL9/s;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
