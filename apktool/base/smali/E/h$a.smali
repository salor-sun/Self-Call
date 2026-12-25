.class final LE/h$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# static fields
.field public static final r:LE/h$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/h$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/h$a;->r:LE/h$a;

    .line 7
    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lbb/p;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(LE/N;LG/m;I)V
    .locals 14

    .line 1
    const-string v1, "it"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    and-int/lit8 v1, p3, 0xe

    .line 7
    .line 8
    move-object/from16 v11, p2

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-interface {v11, p1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int v1, p3, v1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move/from16 v1, p3

    .line 25
    .line 26
    :goto_1
    and-int/lit8 v2, v1, 0x5b

    .line 27
    .line 28
    xor-int/lit8 v2, v2, 0x12

    .line 29
    .line 30
    if-nez v2, :cond_3

    .line 31
    .line 32
    invoke-interface {v11}, LG/m;->k()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_2

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    invoke-interface {v11}, LG/m;->M()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_3
    :goto_2
    and-int/lit8 v12, v1, 0xe

    .line 44
    .line 45
    const/16 v13, 0xfe

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    const/4 v2, 0x0

    .line 49
    const/4 v3, 0x0

    .line 50
    const-wide/16 v4, 0x0

    .line 51
    .line 52
    const-wide/16 v6, 0x0

    .line 53
    .line 54
    const-wide/16 v8, 0x0

    .line 55
    .line 56
    const/4 v10, 0x0

    .line 57
    move-object v0, p1

    .line 58
    invoke-static/range {v0 .. v13}, LE/S;->d(LE/N;Landroidx/compose/ui/e;ZLa0/x0;JJJFLG/m;II)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    check-cast p2, LG/m;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 p3, 0x0

    .line 13
    invoke-virtual {p0, p3, p2, p1}, LE/h$a;->a(LE/N;LG/m;I)V

    .line 14
    .line 15
    .line 16
    sget-object p1, LMa/D;->a:LMa/D;

    .line 17
    .line 18
    return-object p1
.end method
