.class public final Lq0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lab/a;

.field private b:LZ/g;

.field private c:Lab/a;

.field private d:Lab/a;

.field private e:Lab/a;

.field private f:Lab/a;

.field private g:Lab/a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lab/a;LZ/g;Lab/a;Lab/a;Lab/a;Lab/a;Lab/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lq0/a;->a:Lab/a;

    .line 3
    iput-object p2, p0, Lq0/a;->b:LZ/g;

    .line 4
    iput-object p3, p0, Lq0/a;->c:Lab/a;

    .line 5
    iput-object p4, p0, Lq0/a;->d:Lab/a;

    .line 6
    iput-object p5, p0, Lq0/a;->e:Lab/a;

    .line 7
    iput-object p6, p0, Lq0/a;->f:Lab/a;

    .line 8
    iput-object p7, p0, Lq0/a;->g:Lab/a;

    return-void
.end method

.method public synthetic constructor <init>(Lab/a;LZ/g;Lab/a;Lab/a;Lab/a;Lab/a;Lab/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p9, p8, 0x1

    const/4 v0, 0x0

    if-eqz p9, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    .line 9
    sget-object p2, LZ/g;->e:LZ/g$a;

    invoke-virtual {p2}, LZ/g$a;->a()LZ/g;

    move-result-object p2

    :cond_1
    and-int/lit8 p9, p8, 0x4

    if-eqz p9, :cond_2

    move-object p3, v0

    :cond_2
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_3

    move-object p4, v0

    :cond_3
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_4

    move-object p5, v0

    :cond_4
    and-int/lit8 p9, p8, 0x20

    if-eqz p9, :cond_5

    move-object p6, v0

    :cond_5
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_6

    move-object p8, v0

    :goto_0
    move-object p7, p6

    move-object p6, p5

    move-object p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_6
    move-object p8, p7

    goto :goto_0

    .line 10
    :goto_1
    invoke-direct/range {p1 .. p8}, Lq0/a;-><init>(Lab/a;LZ/g;Lab/a;Lab/a;Lab/a;Lab/a;Lab/a;)V

    return-void
.end method
