.class public final LI1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/g;


# static fields
.field public static final e:La8/q;


# instance fields
.field private final a:Lcom/google/common/util/concurrent/q;

.field private final b:LI1/f$a;

.field private final c:Landroid/graphics/BitmapFactory$Options;

.field private final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LI1/g;

    .line 2
    .line 3
    invoke-direct {v0}, LI1/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, La8/r;->a(La8/q;)La8/q;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LI1/j;->e:La8/q;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    sget-object v0, LI1/j;->e:La8/q;

    invoke-interface {v0}, La8/q;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/common/util/concurrent/q;

    invoke-static {v0}, LG1/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/common/util/concurrent/q;

    new-instance v1, LI1/o$a;

    invoke-direct {v1, p1}, LI1/o$a;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, v0, v1}, LI1/j;-><init>(Lcom/google/common/util/concurrent/q;LI1/f$a;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/common/util/concurrent/q;LI1/f$a;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, LI1/j;-><init>(Lcom/google/common/util/concurrent/q;LI1/f$a;Landroid/graphics/BitmapFactory$Options;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/common/util/concurrent/q;LI1/f$a;Landroid/graphics/BitmapFactory$Options;)V
    .locals 1

    const/4 v0, -0x1

    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, LI1/j;-><init>(Lcom/google/common/util/concurrent/q;LI1/f$a;Landroid/graphics/BitmapFactory$Options;I)V

    return-void
.end method

.method public constructor <init>(Lcom/google/common/util/concurrent/q;LI1/f$a;Landroid/graphics/BitmapFactory$Options;I)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LI1/j;->a:Lcom/google/common/util/concurrent/q;

    .line 6
    iput-object p2, p0, LI1/j;->b:LI1/f$a;

    .line 7
    iput-object p3, p0, LI1/j;->c:Landroid/graphics/BitmapFactory$Options;

    .line 8
    iput p4, p0, LI1/j;->d:I

    return-void
.end method

.method public static synthetic d(LI1/j;[B)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    array-length v0, p1

    .line 5
    iget-object v1, p0, LI1/j;->c:Landroid/graphics/BitmapFactory$Options;

    .line 6
    .line 7
    iget p0, p0, LI1/j;->d:I

    .line 8
    .line 9
    invoke-static {p1, v0, v1, p0}, LI1/c;->a([BILandroid/graphics/BitmapFactory$Options;I)Landroid/graphics/Bitmap;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic e()Lcom/google/common/util/concurrent/q;
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/common/util/concurrent/r;->b(Ljava/util/concurrent/ExecutorService;)Lcom/google/common/util/concurrent/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static synthetic f(LI1/j;Landroid/net/Uri;)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    iget-object v0, p0, LI1/j;->b:LI1/f$a;

    .line 2
    .line 3
    invoke-interface {v0}, LI1/f$a;->a()LI1/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LI1/j;->c:Landroid/graphics/BitmapFactory$Options;

    .line 8
    .line 9
    iget p0, p0, LI1/j;->d:I

    .line 10
    .line 11
    invoke-static {v0, p1, v1, p0}, LI1/j;->g(LI1/f;Landroid/net/Uri;Landroid/graphics/BitmapFactory$Options;I)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static g(LI1/f;Landroid/net/Uri;Landroid/graphics/BitmapFactory$Options;I)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, LI1/n;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LI1/n;-><init>(Landroid/net/Uri;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LI1/f;->g(LI1/n;)J

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, LI1/m;->b(LI1/f;)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    array-length v0, p1

    .line 14
    invoke-static {p1, v0, p2, p3}, LI1/c;->a([BILandroid/graphics/BitmapFactory$Options;I)Landroid/graphics/Bitmap;

    .line 15
    .line 16
    .line 17
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    invoke-interface {p0}, LI1/f;->close()V

    .line 19
    .line 20
    .line 21
    return-object p1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    invoke-interface {p0}, LI1/f;->close()V

    .line 24
    .line 25
    .line 26
    throw p1
.end method


# virtual methods
.method public b(Landroid/net/Uri;)Lcom/google/common/util/concurrent/o;
    .locals 2

    .line 1
    iget-object v0, p0, LI1/j;->a:Lcom/google/common/util/concurrent/q;

    .line 2
    .line 3
    new-instance v1, LI1/i;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LI1/i;-><init>(LI1/j;Landroid/net/Uri;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lcom/google/common/util/concurrent/q;->submit(Ljava/util/concurrent/Callable;)Lcom/google/common/util/concurrent/o;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public c([B)Lcom/google/common/util/concurrent/o;
    .locals 2

    .line 1
    iget-object v0, p0, LI1/j;->a:Lcom/google/common/util/concurrent/q;

    .line 2
    .line 3
    new-instance v1, LI1/h;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LI1/h;-><init>(LI1/j;[B)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lcom/google/common/util/concurrent/q;->submit(Ljava/util/concurrent/Callable;)Lcom/google/common/util/concurrent/o;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
