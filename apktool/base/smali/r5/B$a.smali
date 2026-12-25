.class public final Lr5/B$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr5/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Lr5/E;

.field private b:Lr5/F;

.field private c:Lr5/E;

.field private d:Lm4/d;

.field private e:Lr5/E;

.field private f:Lr5/F;

.field private g:Lr5/E;

.field private h:Lr5/F;

.field private i:Ljava/lang/String;

.field private j:I

.field private k:I

.field private l:Z

.field public m:Z


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lr5/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr5/B$a;-><init>()V

    return-void
.end method

.method static bridge synthetic a(Lr5/B$a;)I
    .locals 0

    .line 1
    iget p0, p0, Lr5/B$a;->k:I

    return p0
.end method

.method static bridge synthetic b(Lr5/B$a;)I
    .locals 0

    .line 1
    iget p0, p0, Lr5/B$a;->j:I

    return p0
.end method

.method static bridge synthetic c(Lr5/B$a;)Lr5/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/B$a;->a:Lr5/E;

    return-object p0
.end method

.method static bridge synthetic d(Lr5/B$a;)Lr5/F;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/B$a;->b:Lr5/F;

    return-object p0
.end method

.method static bridge synthetic e(Lr5/B$a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/B$a;->i:Ljava/lang/String;

    return-object p0
.end method

.method static bridge synthetic f(Lr5/B$a;)Lr5/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/B$a;->c:Lr5/E;

    return-object p0
.end method

.method static bridge synthetic g(Lr5/B$a;)Lr5/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/B$a;->e:Lr5/E;

    return-object p0
.end method

.method static bridge synthetic h(Lr5/B$a;)Lr5/F;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/B$a;->f:Lr5/F;

    return-object p0
.end method

.method static bridge synthetic i(Lr5/B$a;)Lm4/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/B$a;->d:Lm4/d;

    return-object p0
.end method

.method static bridge synthetic j(Lr5/B$a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lr5/B$a;->l:Z

    return p0
.end method

.method static bridge synthetic k(Lr5/B$a;)Lr5/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/B$a;->g:Lr5/E;

    return-object p0
.end method

.method static bridge synthetic l(Lr5/B$a;)Lr5/F;
    .locals 0

    .line 1
    iget-object p0, p0, Lr5/B$a;->h:Lr5/F;

    return-object p0
.end method


# virtual methods
.method public m()Lr5/B;
    .locals 2

    .line 1
    new-instance v0, Lr5/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lr5/B;-><init>(Lr5/B$a;Lr5/C;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
