.class public final LOb/a$c;
.super LSb/i;
.source "SourceFile"

# interfaces
.implements LSb/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOb/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LOb/a$c$b;
    }
.end annotation


# static fields
.field private static final x:LOb/a$c;

.field public static y:LSb/r;


# instance fields
.field private final r:LSb/d;

.field private s:I

.field private t:I

.field private u:I

.field private v:B

.field private w:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LOb/a$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, LOb/a$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LOb/a$c;->y:LSb/r;

    .line 7
    .line 8
    new-instance v0, LOb/a$c;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, LOb/a$c;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LOb/a$c;->x:LOb/a$c;

    .line 15
    .line 16
    invoke-direct {v0}, LOb/a$c;->A()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>(LSb/e;LSb/g;)V
    .locals 6

    .line 11
    invoke-direct {p0}, LSb/i;-><init>()V

    const/4 v0, -0x1

    .line 12
    iput-byte v0, p0, LOb/a$c;->v:B

    .line 13
    iput v0, p0, LOb/a$c;->w:I

    .line 14
    invoke-direct {p0}, LOb/a$c;->A()V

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
    if-nez v3, :cond_4

    .line 17
    :try_start_0
    invoke-virtual {p1}, LSb/e;->J()I

    move-result v4

    if-eqz v4, :cond_1

    const/16 v5, 0x8

    if-eq v4, v5, :cond_3

    const/16 v5, 0x10

    if-eq v4, v5, :cond_2

    .line 18
    invoke-virtual {p0, p1, v2, p2, v4}, LSb/i;->o(LSb/e;LSb/f;LSb/g;I)Z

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
    iget v4, p0, LOb/a$c;->s:I

    or-int/lit8 v4, v4, 0x2

    iput v4, p0, LOb/a$c;->s:I

    .line 20
    invoke-virtual {p1}, LSb/e;->r()I

    move-result v4

    iput v4, p0, LOb/a$c;->u:I

    goto :goto_0

    .line 21
    :cond_3
    iget v4, p0, LOb/a$c;->s:I

    or-int/2addr v4, v1

    iput v4, p0, LOb/a$c;->s:I

    .line 22
    invoke-virtual {p1}, LSb/e;->r()I

    move-result v4

    iput v4, p0, LOb/a$c;->t:I
    :try_end_0
    .catch LSb/k; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 23
    :goto_1
    :try_start_1
    new-instance p2, LSb/k;

    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, LSb/k;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, LSb/k;->i(LSb/p;)LSb/k;

    move-result-object p1

    throw p1

    .line 25
    :goto_2
    invoke-virtual {p1, p0}, LSb/k;->i(LSb/p;)LSb/k;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    :goto_3
    :try_start_2
    invoke-virtual {v2}, LSb/f;->H()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 27
    :catch_2
    invoke-virtual {v0}, LSb/d$b;->j()LSb/d;

    move-result-object p2

    iput-object p2, p0, LOb/a$c;->r:LSb/d;

    goto :goto_4

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, LSb/d$b;->j()LSb/d;

    move-result-object p2

    iput-object p2, p0, LOb/a$c;->r:LSb/d;

    .line 28
    throw p1

    .line 29
    :goto_4
    invoke-virtual {p0}, LSb/i;->l()V

    .line 30
    throw p1

    .line 31
    :cond_4
    :try_start_3
    invoke-virtual {v2}, LSb/f;->H()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 32
    :catch_3
    invoke-virtual {v0}, LSb/d$b;->j()LSb/d;

    move-result-object p1

    iput-object p1, p0, LOb/a$c;->r:LSb/d;

    goto :goto_5

    :catchall_2
    move-exception p1

    invoke-virtual {v0}, LSb/d$b;->j()LSb/d;

    move-result-object p2

    iput-object p2, p0, LOb/a$c;->r:LSb/d;

    .line 33
    throw p1

    .line 34
    :goto_5
    invoke-virtual {p0}, LSb/i;->l()V

    return-void
.end method

.method synthetic constructor <init>(LSb/e;LSb/g;LOb/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LOb/a$c;-><init>(LSb/e;LSb/g;)V

    return-void
.end method

.method private constructor <init>(LSb/i$b;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, LSb/i;-><init>(LSb/i$b;)V

    const/4 v0, -0x1

    .line 4
    iput-byte v0, p0, LOb/a$c;->v:B

    .line 5
    iput v0, p0, LOb/a$c;->w:I

    .line 6
    invoke-virtual {p1}, LSb/i$b;->j()LSb/d;

    move-result-object p1

    iput-object p1, p0, LOb/a$c;->r:LSb/d;

    return-void
.end method

.method synthetic constructor <init>(LSb/i$b;LOb/a$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LOb/a$c;-><init>(LSb/i$b;)V

    return-void
.end method

.method private constructor <init>(Z)V
    .locals 0

    .line 7
    invoke-direct {p0}, LSb/i;-><init>()V

    const/4 p1, -0x1

    .line 8
    iput-byte p1, p0, LOb/a$c;->v:B

    .line 9
    iput p1, p0, LOb/a$c;->w:I

    .line 10
    sget-object p1, LSb/d;->q:LSb/d;

    iput-object p1, p0, LOb/a$c;->r:LSb/d;

    return-void
.end method

.method private A()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LOb/a$c;->t:I

    .line 3
    .line 4
    iput v0, p0, LOb/a$c;->u:I

    .line 5
    .line 6
    return-void
.end method

.method public static B()LOb/a$c$b;
    .locals 1

    .line 1
    invoke-static {}, LOb/a$c$b;->m()LOb/a$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static C(LOb/a$c;)LOb/a$c$b;
    .locals 1

    .line 1
    invoke-static {}, LOb/a$c;->B()LOb/a$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, LOb/a$c$b;->t(LOb/a$c;)LOb/a$c$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method static synthetic q(LOb/a$c;I)I
    .locals 0

    .line 1
    iput p1, p0, LOb/a$c;->t:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic r(LOb/a$c;I)I
    .locals 0

    .line 1
    iput p1, p0, LOb/a$c;->u:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic t(LOb/a$c;I)I
    .locals 0

    .line 1
    iput p1, p0, LOb/a$c;->s:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic u(LOb/a$c;)LSb/d;
    .locals 0

    .line 1
    iget-object p0, p0, LOb/a$c;->r:LSb/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static v()LOb/a$c;
    .locals 1

    .line 1
    sget-object v0, LOb/a$c;->x:LOb/a$c;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public D()LOb/a$c$b;
    .locals 1

    .line 1
    invoke-static {}, LOb/a$c;->B()LOb/a$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public E()LOb/a$c$b;
    .locals 1

    .line 1
    invoke-static {p0}, LOb/a$c;->C(LOb/a$c;)LOb/a$c$b;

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
    invoke-virtual {p0}, LOb/a$c;->E()LOb/a$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final d()Z
    .locals 2

    .line 1
    iget-byte v0, p0, LOb/a$c;->v:B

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
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_1
    iput-byte v1, p0, LOb/a$c;->v:B

    .line 12
    .line 13
    return v1
.end method

.method public e(LSb/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LOb/a$c;->f()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, LOb/a$c;->s:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget v0, p0, LOb/a$c;->t:I

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, LSb/f;->Z(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, LOb/a$c;->s:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    and-int/2addr v0, v1

    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    iget v0, p0, LOb/a$c;->u:I

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, LSb/f;->Z(II)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, LOb/a$c;->r:LSb/d;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, LSb/f;->h0(LSb/d;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public f()I
    .locals 3

    .line 1
    iget v0, p0, LOb/a$c;->w:I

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
    iget v0, p0, LOb/a$c;->s:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget v0, p0, LOb/a$c;->t:I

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
    iget v1, p0, LOb/a$c;->s:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p0, LOb/a$c;->u:I

    .line 28
    .line 29
    invoke-static {v2, v1}, LSb/f;->o(II)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    :cond_2
    iget-object v1, p0, LOb/a$c;->r:LSb/d;

    .line 35
    .line 36
    invoke-virtual {v1}, LSb/d;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    add-int/2addr v0, v1

    .line 41
    iput v0, p0, LOb/a$c;->w:I

    .line 42
    .line 43
    return v0
.end method

.method public bridge synthetic g()LSb/p$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LOb/a$c;->D()LOb/a$c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public w()I
    .locals 1

    .line 1
    iget v0, p0, LOb/a$c;->u:I

    .line 2
    .line 3
    return v0
.end method

.method public x()I
    .locals 1

    .line 1
    iget v0, p0, LOb/a$c;->t:I

    .line 2
    .line 3
    return v0
.end method

.method public y()Z
    .locals 2

    .line 1
    iget v0, p0, LOb/a$c;->s:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public z()Z
    .locals 2

    .line 1
    iget v0, p0, LOb/a$c;->s:I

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
