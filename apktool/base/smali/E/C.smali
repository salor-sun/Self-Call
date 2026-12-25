.class public final LE/C;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LE/C;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/C;

    .line 2
    .line 3
    invoke-direct {v0}, LE/C;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/C;->a:LE/C;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(FFLG/m;II)LE/D;
    .locals 1

    .line 1
    const p4, 0x2f6ebe49

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, p4}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 p4, p5, 0x1

    .line 8
    .line 9
    if-eqz p4, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x6

    .line 12
    int-to-float p1, p1

    .line 13
    invoke-static {p1}, LK0/h;->j(F)F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    :cond_0
    and-int/lit8 p4, p5, 0x2

    .line 18
    .line 19
    if-eqz p4, :cond_1

    .line 20
    .line 21
    const/16 p2, 0xc

    .line 22
    .line 23
    int-to-float p2, p2

    .line 24
    invoke-static {p2}, LK0/h;->j(F)F

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    :cond_1
    invoke-static {p1}, LK0/h;->f(F)LK0/h;

    .line 29
    .line 30
    .line 31
    move-result-object p4

    .line 32
    invoke-static {p2}, LK0/h;->f(F)LK0/h;

    .line 33
    .line 34
    .line 35
    move-result-object p5

    .line 36
    const v0, -0x384098

    .line 37
    .line 38
    .line 39
    invoke-interface {p3, v0}, LG/m;->B(I)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p3, p4}, LG/m;->W(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p4

    .line 46
    invoke-interface {p3, p5}, LG/m;->W(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p5

    .line 50
    or-int/2addr p4, p5

    .line 51
    invoke-interface {p3}, LG/m;->C()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p5

    .line 55
    if-nez p4, :cond_2

    .line 56
    .line 57
    sget-object p4, LG/m;->a:LG/m$a;

    .line 58
    .line 59
    invoke-virtual {p4}, LG/m$a;->a()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p4

    .line 63
    if-ne p5, p4, :cond_3

    .line 64
    .line 65
    :cond_2
    new-instance p5, LE/o;

    .line 66
    .line 67
    const/4 p4, 0x0

    .line 68
    invoke-direct {p5, p1, p2, p4}, LE/o;-><init>(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p3, p5}, LG/m;->u(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    invoke-interface {p3}, LG/m;->V()V

    .line 75
    .line 76
    .line 77
    check-cast p5, LE/o;

    .line 78
    .line 79
    invoke-interface {p3}, LG/m;->V()V

    .line 80
    .line 81
    .line 82
    return-object p5
.end method
