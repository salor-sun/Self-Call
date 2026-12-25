.class public final Lcom/google/android/material/timepicker/d$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/timepicker/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field private a:Lcom/google/android/material/timepicker/h;

.field private b:Ljava/lang/Integer;

.field private c:I

.field private d:Ljava/lang/CharSequence;

.field private e:I

.field private f:Ljava/lang/CharSequence;

.field private g:I

.field private h:Ljava/lang/CharSequence;

.field private i:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/android/material/timepicker/h;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/google/android/material/timepicker/h;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/material/timepicker/d$d;->a:Lcom/google/android/material/timepicker/h;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/google/android/material/timepicker/d$d;->c:I

    .line 13
    .line 14
    iput v0, p0, Lcom/google/android/material/timepicker/d$d;->e:I

    .line 15
    .line 16
    iput v0, p0, Lcom/google/android/material/timepicker/d$d;->g:I

    .line 17
    .line 18
    iput v0, p0, Lcom/google/android/material/timepicker/d$d;->i:I

    .line 19
    .line 20
    return-void
.end method

.method static synthetic a(Lcom/google/android/material/timepicker/d$d;)Lcom/google/android/material/timepicker/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/d$d;->a:Lcom/google/android/material/timepicker/h;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic b(Lcom/google/android/material/timepicker/d$d;)Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/d$d;->b:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic c(Lcom/google/android/material/timepicker/d$d;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/timepicker/d$d;->c:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic d(Lcom/google/android/material/timepicker/d$d;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/d$d;->d:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic e(Lcom/google/android/material/timepicker/d$d;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/timepicker/d$d;->e:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic f(Lcom/google/android/material/timepicker/d$d;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/d$d;->f:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic g(Lcom/google/android/material/timepicker/d$d;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/timepicker/d$d;->g:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic h(Lcom/google/android/material/timepicker/d$d;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/d$d;->h:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic i(Lcom/google/android/material/timepicker/d$d;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/timepicker/d$d;->i:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public j()Lcom/google/android/material/timepicker/d;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/google/android/material/timepicker/d;->t2(Lcom/google/android/material/timepicker/d$d;)Lcom/google/android/material/timepicker/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k(I)Lcom/google/android/material/timepicker/d$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/d$d;->a:Lcom/google/android/material/timepicker/h;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/timepicker/h;->i(I)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public l(I)Lcom/google/android/material/timepicker/d$d;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/google/android/material/timepicker/d$d;->b:Ljava/lang/Integer;

    .line 6
    .line 7
    return-object p0
.end method

.method public m(I)Lcom/google/android/material/timepicker/d$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/d$d;->a:Lcom/google/android/material/timepicker/h;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/timepicker/h;->j(I)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public n(Ljava/lang/CharSequence;)Lcom/google/android/material/timepicker/d$d;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/timepicker/d$d;->h:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public o(Ljava/lang/CharSequence;)Lcom/google/android/material/timepicker/d$d;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/timepicker/d$d;->f:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public p(I)Lcom/google/android/material/timepicker/d$d;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/d$d;->a:Lcom/google/android/material/timepicker/h;

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/material/timepicker/h;->t:I

    .line 4
    .line 5
    iget v0, v0, Lcom/google/android/material/timepicker/h;->u:I

    .line 6
    .line 7
    new-instance v2, Lcom/google/android/material/timepicker/h;

    .line 8
    .line 9
    invoke-direct {v2, p1}, Lcom/google/android/material/timepicker/h;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object v2, p0, Lcom/google/android/material/timepicker/d$d;->a:Lcom/google/android/material/timepicker/h;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lcom/google/android/material/timepicker/h;->j(I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/google/android/material/timepicker/d$d;->a:Lcom/google/android/material/timepicker/h;

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Lcom/google/android/material/timepicker/h;->i(I)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public q(Ljava/lang/CharSequence;)Lcom/google/android/material/timepicker/d$d;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/timepicker/d$d;->d:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method
