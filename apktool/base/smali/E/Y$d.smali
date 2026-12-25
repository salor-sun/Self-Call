.class final LE/Y$d;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/Y;-><init>(Ljava/lang/Object;Ls/i;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:LE/Y;


# direct methods
.method constructor <init>(LE/Y;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/Y$d;->r:LE/Y;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(F)V
    .locals 4

    .line 1
    iget-object v0, p0, LE/Y$d;->r:LE/Y;

    .line 2
    .line 3
    invoke-static {v0}, LE/Y;->b(LE/Y;)LG/z0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LG/z0;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    add-float/2addr v0, p1

    .line 18
    iget-object p1, p0, LE/Y$d;->r:LE/Y;

    .line 19
    .line 20
    invoke-virtual {p1}, LE/Y;->r()F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget-object v1, p0, LE/Y$d;->r:LE/Y;

    .line 25
    .line 26
    invoke-virtual {v1}, LE/Y;->q()F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-static {v0, p1, v1}, Lhb/g;->l(FFF)F

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    sub-float v1, v0, p1

    .line 35
    .line 36
    iget-object v2, p0, LE/Y$d;->r:LE/Y;

    .line 37
    .line 38
    invoke-virtual {v2}, LE/Y;->t()LE/H;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-nez v2, :cond_0

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {v2, v1}, LE/H;->a(F)F

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    :goto_0
    iget-object v3, p0, LE/Y$d;->r:LE/Y;

    .line 51
    .line 52
    invoke-static {v3}, LE/Y;->d(LE/Y;)LG/z0;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    add-float/2addr p1, v2

    .line 57
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-interface {v3, p1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, LE/Y$d;->r:LE/Y;

    .line 65
    .line 66
    invoke-static {p1}, LE/Y;->e(LE/Y;)LG/z0;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-interface {p1, v1}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, LE/Y$d;->r:LE/Y;

    .line 78
    .line 79
    invoke-static {p1}, LE/Y;->b(LE/Y;)LG/z0;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {p1, v0}, LG/z0;->setValue(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1}, LE/Y$d;->a(F)V

    .line 8
    .line 9
    .line 10
    sget-object p1, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    return-object p1
.end method
