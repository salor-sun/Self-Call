.class final Lu0/c$f;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu0/c;-><init>(Lv0/s;LK0/p;Lxc/N;Lu0/c$a;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Z

.field v:I

.field synthetic w:F

.field final synthetic x:Lu0/c;


# direct methods
.method constructor <init>(Lu0/c;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu0/c$f;->x:Lu0/c;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, Lu0/c$f;

    .line 2
    .line 3
    iget-object v1, p0, Lu0/c$f;->x:Lu0/c;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lu0/c$f;-><init>(Lu0/c;LQa/e;)V

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/lang/Number;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, v0, Lu0/c$f;->w:F

    .line 15
    .line 16
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lu0/c$f;->v:I

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    iget-boolean v0, p0, Lu0/c$f;->u:Z

    .line 12
    .line 13
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    check-cast p1, LZ/e;

    .line 17
    .line 18
    invoke-virtual {p1}, LZ/e;->t()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    const-wide v3, 0xffffffffL

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    and-long v0, v1, v3

    .line 30
    .line 31
    long-to-int p1, v0

    .line 32
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    neg-float p1, p1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    and-long v0, v1, v3

    .line 39
    .line 40
    long-to-int p1, v0

    .line 41
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    :goto_0
    invoke-static {p1}, LSa/b;->b(F)Ljava/lang/Float;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lu0/c$f;->x:Lu0/c;

    .line 62
    .line 63
    invoke-static {p1}, Lu0/c;->b(Lu0/c;)Lv0/s;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {p1}, Lu0/m;->c(Lv0/s;)Lkotlin/jvm/functions/Function2;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-nez p1, :cond_3

    .line 72
    .line 73
    const-string p1, "Required value was null."

    .line 74
    .line 75
    invoke-static {p1}, Ll0/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 76
    .line 77
    .line 78
    new-instance p1, LMa/g;

    .line 79
    .line 80
    invoke-direct {p1}, LMa/g;-><init>()V

    .line 81
    .line 82
    .line 83
    throw p1

    .line 84
    :cond_3
    iget-object p1, p0, Lu0/c$f;->x:Lu0/c;

    .line 85
    .line 86
    invoke-static {p1}, Lu0/c;->b(Lu0/c;)Lv0/s;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1}, Lv0/s;->y()Lv0/l;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    sget-object v0, Lv0/x;->a:Lv0/x;

    .line 95
    .line 96
    invoke-virtual {v0}, Lv0/x;->L()Lv0/B;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {p1, v0}, Lv0/l;->q(Lv0/B;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    const/4 p1, 0x0

    .line 108
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, LQa/e;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lu0/c$f;->z(FLQa/e;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final z(FLQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lu0/c$f;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lu0/c$f;

    .line 10
    .line 11
    sget-object p2, LMa/D;->a:LMa/D;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lu0/c$f;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
