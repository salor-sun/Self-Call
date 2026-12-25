.class final LF/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF/n;


# static fields
.field public static final b:LF/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LF/c;

    .line 2
    .line 3
    invoke-direct {v0}, LF/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LF/c;->b:LF/c;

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
.method public a(LG/m;I)LF/f;
    .locals 3

    .line 1
    const p2, -0xf8ec93e

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    sget-object p2, LF/n;->a:LF/n$a;

    .line 8
    .line 9
    sget-object v0, La0/Z;->b:La0/Z$a;

    .line 10
    .line 11
    invoke-virtual {v0}, La0/Z$a;->a()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-virtual {p2, v0, v1, v2}, LF/n$a;->a(JZ)LF/f;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p1}, LG/m;->V()V

    .line 21
    .line 22
    .line 23
    return-object p2
.end method

.method public b(LG/m;I)J
    .locals 3

    .line 1
    const p2, 0x23efebe8

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    sget-object p2, LF/n;->a:LF/n$a;

    .line 8
    .line 9
    sget-object v0, La0/Z;->b:La0/Z$a;

    .line 10
    .line 11
    invoke-virtual {v0}, La0/Z$a;->a()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-virtual {p2, v0, v1, v2}, LF/n$a;->b(JZ)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    invoke-interface {p1}, LG/m;->V()V

    .line 21
    .line 22
    .line 23
    return-wide v0
.end method
