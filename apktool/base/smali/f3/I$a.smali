.class public final Lf3/I$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf3/m$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf3/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:LGc/h;


# direct methods
.method public constructor <init>(LGc/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf3/I$a;->a:LGc/h;

    .line 5
    .line 6
    return-void
.end method

.method private final b(Lq3/o;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Lq3/i;->g(Lq3/o;)Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 6
    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    invoke-static {}, Lf3/e;->a()Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1

    .line 18
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method


# virtual methods
.method public a(Lh3/o;Lq3/o;Le3/r;)Lf3/m;
    .locals 2

    .line 1
    invoke-direct {p0, p2}, Lf3/I$a;->b(Lq3/o;)Z

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p3, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lh3/o;->c()Lf3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {p3, p2, v1}, Lf3/S;->b(Lf3/w;Lq3/o;Z)Landroid/graphics/ImageDecoder$Source;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    if-nez p3, :cond_1

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_1
    new-instance v0, Lf3/I;

    .line 22
    .line 23
    invoke-virtual {p1}, Lh3/o;->c()Lf3/w;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v1, p0, Lf3/I$a;->a:LGc/h;

    .line 28
    .line 29
    invoke-direct {v0, p3, p1, p2, v1}, Lf3/I;-><init>(Landroid/graphics/ImageDecoder$Source;Ljava/lang/AutoCloseable;Lq3/o;LGc/h;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method
