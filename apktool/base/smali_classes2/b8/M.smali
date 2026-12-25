.class final Lb8/M;
.super Lb8/r;
.source "SourceFile"


# static fields
.field static final z:Lb8/M;


# instance fields
.field private final transient u:Ljava/lang/Object;

.field final transient v:[Ljava/lang/Object;

.field private final transient w:I

.field private final transient x:I

.field private final transient y:Lb8/M;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lb8/M;

    .line 2
    .line 3
    invoke-direct {v0}, Lb8/M;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lb8/M;->z:Lb8/M;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lb8/r;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lb8/M;->u:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 3
    new-array v1, v0, [Ljava/lang/Object;

    iput-object v1, p0, Lb8/M;->v:[Ljava/lang/Object;

    .line 4
    iput v0, p0, Lb8/M;->w:I

    .line 5
    iput v0, p0, Lb8/M;->x:I

    .line 6
    iput-object p0, p0, Lb8/M;->y:Lb8/M;

    return-void
.end method

.method private constructor <init>(Ljava/lang/Object;[Ljava/lang/Object;ILb8/M;)V
    .locals 0

    .line 15
    invoke-direct {p0}, Lb8/r;-><init>()V

    .line 16
    iput-object p1, p0, Lb8/M;->u:Ljava/lang/Object;

    .line 17
    iput-object p2, p0, Lb8/M;->v:[Ljava/lang/Object;

    const/4 p1, 0x1

    .line 18
    iput p1, p0, Lb8/M;->w:I

    .line 19
    iput p3, p0, Lb8/M;->x:I

    .line 20
    iput-object p4, p0, Lb8/M;->y:Lb8/M;

    return-void
.end method

.method constructor <init>([Ljava/lang/Object;I)V
    .locals 2

    .line 7
    invoke-direct {p0}, Lb8/r;-><init>()V

    .line 8
    iput-object p1, p0, Lb8/M;->v:[Ljava/lang/Object;

    .line 9
    iput p2, p0, Lb8/M;->x:I

    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lb8/M;->w:I

    const/4 v1, 0x2

    if-lt p2, v1, :cond_0

    .line 11
    invoke-static {p2}, Lb8/w;->s(I)I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    .line 12
    :goto_0
    invoke-static {p1, p2, v1, v0}, Lb8/O;->p([Ljava/lang/Object;III)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lb8/M;->u:Ljava/lang/Object;

    const/4 v0, 0x1

    .line 13
    invoke-static {p1, p2, v1, v0}, Lb8/O;->p([Ljava/lang/Object;III)Ljava/lang/Object;

    move-result-object v0

    .line 14
    new-instance v1, Lb8/M;

    invoke-direct {v1, v0, p1, p2, p0}, Lb8/M;-><init>(Ljava/lang/Object;[Ljava/lang/Object;ILb8/M;)V

    iput-object v1, p0, Lb8/M;->y:Lb8/M;

    return-void
.end method


# virtual methods
.method d()Lb8/w;
    .locals 4

    .line 1
    new-instance v0, Lb8/O$a;

    .line 2
    .line 3
    iget-object v1, p0, Lb8/M;->v:[Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, Lb8/M;->w:I

    .line 6
    .line 7
    iget v3, p0, Lb8/M;->x:I

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, v3}, Lb8/O$a;-><init>(Lb8/v;[Ljava/lang/Object;II)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method e()Lb8/w;
    .locals 4

    .line 1
    new-instance v0, Lb8/O$c;

    .line 2
    .line 3
    iget-object v1, p0, Lb8/M;->v:[Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, Lb8/M;->w:I

    .line 6
    .line 7
    iget v3, p0, Lb8/M;->x:I

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Lb8/O$c;-><init>([Ljava/lang/Object;II)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lb8/O$b;

    .line 13
    .line 14
    invoke-direct {v1, p0, v0}, Lb8/O$b;-><init>(Lb8/v;Lb8/u;)V

    .line 15
    .line 16
    .line 17
    return-object v1
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lb8/M;->u:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lb8/M;->v:[Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, Lb8/M;->x:I

    .line 6
    .line 7
    iget v3, p0, Lb8/M;->w:I

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Lb8/O;->q(Ljava/lang/Object;[Ljava/lang/Object;IILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    :cond_0
    return-object p1
.end method

.method i()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public p()Lb8/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/M;->y:Lb8/M;

    .line 2
    .line 3
    return-object v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lb8/M;->x:I

    .line 2
    .line 3
    return v0
.end method
