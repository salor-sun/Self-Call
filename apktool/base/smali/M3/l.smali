.class public abstract LM3/l;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM3/l$a;,
        LM3/l$b;,
        LM3/l$e;,
        LM3/l$c;,
        LM3/l$d;,
        LM3/l$f;,
        LM3/l$g;
    }
.end annotation


# static fields
.field public static final a:LM3/l;

.field public static final b:LM3/l;

.field public static final c:LM3/l;

.field public static final d:LM3/l;

.field public static final e:LM3/l;

.field public static final f:LM3/l;

.field public static final g:LM3/l;

.field public static final h:LD3/g;

.field static final i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM3/l$a;

    .line 2
    .line 3
    invoke-direct {v0}, LM3/l$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LM3/l;->a:LM3/l;

    .line 7
    .line 8
    new-instance v0, LM3/l$b;

    .line 9
    .line 10
    invoke-direct {v0}, LM3/l$b;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LM3/l;->b:LM3/l;

    .line 14
    .line 15
    new-instance v0, LM3/l$e;

    .line 16
    .line 17
    invoke-direct {v0}, LM3/l$e;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, LM3/l;->c:LM3/l;

    .line 21
    .line 22
    new-instance v0, LM3/l$c;

    .line 23
    .line 24
    invoke-direct {v0}, LM3/l$c;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, LM3/l;->d:LM3/l;

    .line 28
    .line 29
    new-instance v0, LM3/l$d;

    .line 30
    .line 31
    invoke-direct {v0}, LM3/l$d;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, LM3/l;->e:LM3/l;

    .line 35
    .line 36
    new-instance v1, LM3/l$f;

    .line 37
    .line 38
    invoke-direct {v1}, LM3/l$f;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v1, LM3/l;->f:LM3/l;

    .line 42
    .line 43
    sput-object v0, LM3/l;->g:LM3/l;

    .line 44
    .line 45
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy"

    .line 46
    .line 47
    invoke-static {v1, v0}, LD3/g;->f(Ljava/lang/String;Ljava/lang/Object;)LD3/g;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, LM3/l;->h:LD3/g;

    .line 52
    .line 53
    const/4 v0, 0x1

    .line 54
    sput-boolean v0, LM3/l;->i:Z

    .line 55
    .line 56
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(IIII)LM3/l$g;
.end method

.method public abstract b(IIII)F
.end method
