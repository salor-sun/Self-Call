.class public final LLb/h;
.super LSb/i$d;
.source "SourceFile"

# interfaces
.implements LSb/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLb/h$b;
    }
.end annotation


# static fields
.field private static final x:LLb/h;

.field public static y:LSb/r;


# instance fields
.field private final s:LSb/d;

.field private t:I

.field private u:I

.field private v:B

.field private w:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LLb/h$a;

    .line 2
    .line 3
    invoke-direct {v0}, LLb/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LLb/h;->y:LSb/r;

    .line 7
    .line 8
    new-instance v0, LLb/h;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, LLb/h;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LLb/h;->x:LLb/h;

    .line 15
    .line 16
    invoke-direct {v0}, LLb/h;->H()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>(LSb/e;LSb/g;)V
    .locals 6

    .line 11
    invoke-direct {p0}, LSb/i$d;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, LLb/h;->v:B

    .line 13
    iput v0, p0, LLb/h;->w:I

    .line 14
    invoke-direct {p0}, LLb/h;->H()V

    .line 15
    invoke-static {}, LSb/d;->y()LSb/d$b;

    move-result-object v0

    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, LSb/f;->I(Ljava/io/OutputStream;I)LSb/f;

    move-result-object v2

    const/4 v3, 0x0

    :cond_0
    :goto_0
    if-nez v3, :cond_3

    .line 17
    :try_start_0
    invoke-virtual {p1}, LSb/e;->J()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v4}, LSb/i$d;->o(LSb/e;LSb/f;LSb/g;I)Z

    move-result v4

    if-nez v4, :cond_0

    :cond_1
    move v3, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    .line 19
    :cond_2
    iget v4, p0, LLb/h;->t:I

    or-int/2addr v4, v1

    iput v4, p0, LLb/h;->t:I

    .line 20
    invoke-virtual {p1}, LSb/e;->r()I

    move-result v4

    iput v4, p0, LLb/h;->u:I
    :try_end_0
    .catch LSb/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 21
    :goto_1
    :try_start_1
    new-instance p2, LSb/k;

    .line 22
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, LSb/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, LSb/k;->i(LSb/p;)LSb/k;

    move-result-object p1

    throw p1

    .line 23
    :goto_2
    invoke-virtual {p1, p0}, LSb/k;->i(LSb/p;)LSb/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    :goto_3
    :try_start_2
    invoke-virtual {v2}, LSb/f;->H()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 25
    :catch_2
    invoke-virtual {v0}, LSb/d$b;->j()LSb/d;

    move-result-object p2

    iput-object p2, p0, LLb/h;->s:LSb/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, LSb/d$b;->j()LSb/d;

    move-result-object p2

    iput-object p2, p0, LLb/h;->s:LSb/d;

    .line 26
    throw p1

    .line 27
    :goto_4
    invoke-virtual {p0}, LSb/i$d;->l()V

    .line 28
    throw p1

    .line 29
    :cond_3
    :try_start_3
    invoke-virtual {v2}, LSb/f;->H()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 30
    :catch_3
    invoke-virtual {v0}, LSb/d$b;->j()LSb/d;

    move-result-object p1

    iput-object p1, p0, LLb/h;->s:LSb/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, LSb/d$b;->j()LSb/d;

    move-result-object p2

    iput-object p2, p0, LLb/h;->s:LSb/d;

    .line 31
    throw p1

    .line 32
    :goto_5
    invoke-virtual {p0}, LSb/i$d;->l()V

    return-void
.end method

.method synthetic constructor <init>(LSb/e;LSb/g;LLb/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LLb/h;-><init>(LSb/e;LSb/g;)V

    return-void
.end method

.method private constructor <init>(LSb/i$c;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, LSb/i$d;-><init>(LSb/i$c;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, LLb/h;->v:B

    .line 5
    iput v0, p0, LLb/h;->w:I

    .line 6
    invoke-virtual {p1}, LSb/i$b;->j()LSb/d;

    move-result-object p1

    iput-object p1, p0, LLb/h;->s:LSb/d;

    return-void
.end method

.method synthetic constructor <init>(LSb/i$c;LLb/a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LLb/h;-><init>(LSb/i$c;)V

    return-void
.end method

.method private constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, LSb/i$d;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, LLb/h;->v:B

    .line 9
    iput p1, p0, LLb/h;->w:I

    .line 10
    sget-object p1, LSb/d;->q:LSb/d;

    iput-object p1, p0, LLb/h;->s:LSb/d;

    return-void
.end method

.method static synthetic A(LLb/h;I)I
    .locals 0

    .line 1
    iput p1, p0, LLb/h;->u:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic B(LLb/h;I)I
    .locals 0

    .line 1
    iput p1, p0, LLb/h;->t:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic C(LLb/h;)LSb/d;
    .locals 0

    .line 1
    iget-object p0, p0, LLb/h;->s:LSb/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static D()LLb/h;
    .locals 1

    .line 1
    sget-object v0, LLb/h;->x:LLb/h;

    .line 2
    .line 3
    return-object v0
.end method

.method private H()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LLb/h;->u:I

    .line 3
    .line 4
    return-void
.end method

.method public static I()LLb/h$b;
    .locals 1

    .line 1
    invoke-static {}, LLb/h$b;->q()LLb/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static J(LLb/h;)LLb/h$b;
    .locals 1

    .line 1
    invoke-static {}, LLb/h;->I()LLb/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, LLb/h$b;->x(LLb/h;)LLb/h$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public E()LLb/h;
    .locals 1

    .line 1
    sget-object v0, LLb/h;->x:LLb/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public F()I
    .locals 1

    .line 1
    iget v0, p0, LLb/h;->u:I

    .line 2
    .line 3
    return v0
.end method

.method public G()Z
    .locals 2

    .line 1
    iget v0, p0, LLb/h;->t:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return v1

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public K()LLb/h$b;
    .locals 1

    .line 1
    invoke-static {}, LLb/h;->I()LLb/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public L()LLb/h$b;
    .locals 1

    .line 1
    invoke-static {p0}, LLb/h;->J(LLb/h;)LLb/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic c()LSb/p$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/h;->L()LLb/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final d()Z
    .locals 3

    .line 1
    iget-byte v0, p0, LLb/h;->v:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    invoke-virtual {p0}, LSb/i$d;->r()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    iput-byte v2, p0, LLb/h;->v:B

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iput-byte v1, p0, LLb/h;->v:B

    .line 21
    .line 22
    return v1
.end method

.method public e(LSb/f;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LLb/h;->f()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LSb/i$d;->y()LSb/i$d$a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget v1, p0, LLb/h;->t:I

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    and-int/2addr v1, v2

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget v1, p0, LLb/h;->u:I

    .line 15
    .line 16
    invoke-virtual {p1, v2, v1}, LSb/f;->Z(II)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/16 v1, 0xc8

    .line 20
    .line 21
    invoke-virtual {v0, v1, p1}, LSb/i$d$a;->a(ILSb/f;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LLb/h;->s:LSb/d;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, LSb/f;->h0(LSb/d;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public f()I
    .locals 2

    .line 1
    iget v0, p0, LLb/h;->w:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, LLb/h;->t:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, LLb/h;->u:I

    .line 14
    .line 15
    invoke-static {v1, v0}, LSb/f;->o(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-virtual {p0}, LSb/i$d;->t()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    add-int/2addr v0, v1

    .line 26
    iget-object v1, p0, LLb/h;->s:LSb/d;

    .line 27
    .line 28
    invoke-virtual {v1}, LSb/d;->size()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    add-int/2addr v0, v1

    .line 33
    iput v0, p0, LLb/h;->w:I

    .line 34
    .line 35
    return v0
.end method

.method public bridge synthetic g()LSb/p$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/h;->K()LLb/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic h()LSb/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/h;->E()LLb/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
