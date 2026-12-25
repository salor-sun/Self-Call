.class public final LC0/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LC0/z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC0/J$a;
    }
.end annotation


# instance fields
.field private final a:Landroid/view/View;

.field private final b:LC0/s;

.field private final c:Ljava/util/concurrent/Executor;

.field private d:Z

.field private e:Lkotlin/jvm/functions/Function1;

.field private f:Lkotlin/jvm/functions/Function1;

.field private g:LC0/G;

.field private h:LC0/q;

.field private i:Ljava/util/List;

.field private final j:Lkotlin/Lazy;

.field private final k:LC0/k;

.field private final l:LI/c;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/view/View;Li0/h;)V
    .locals 7

    .line 16
    new-instance v3, LC0/t;

    invoke-direct {v3, p1}, LC0/t;-><init>(Landroid/view/View;)V

    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, LC0/J;-><init>(Landroid/view/View;Li0/h;LC0/s;Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/view/View;Li0/h;LC0/s;Ljava/util/concurrent/Executor;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LC0/J;->a:Landroid/view/View;

    .line 3
    iput-object p3, p0, LC0/J;->b:LC0/s;

    .line 4
    iput-object p4, p0, LC0/J;->c:Ljava/util/concurrent/Executor;

    .line 5
    sget-object p1, LC0/J$d;->r:LC0/J$d;

    iput-object p1, p0, LC0/J;->e:Lkotlin/jvm/functions/Function1;

    .line 6
    sget-object p1, LC0/J$e;->r:LC0/J$e;

    iput-object p1, p0, LC0/J;->f:Lkotlin/jvm/functions/Function1;

    .line 7
    new-instance v0, LC0/G;

    sget-object p1, Ly0/P0;->b:Ly0/P0$a;

    invoke-virtual {p1}, Ly0/P0$a;->a()J

    move-result-wide v2

    const/4 v5, 0x4

    const/4 v6, 0x0

    const-string v1, ""

    const/4 v4, 0x0

    invoke-direct/range {v0 .. v6}, LC0/G;-><init>(Ljava/lang/String;JLy0/P0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v0, p0, LC0/J;->g:LC0/G;

    .line 8
    sget-object p1, LC0/q;->g:LC0/q$a;

    invoke-virtual {p1}, LC0/q$a;->a()LC0/q;

    move-result-object p1

    iput-object p1, p0, LC0/J;->h:LC0/q;

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LC0/J;->i:Ljava/util/List;

    .line 10
    sget-object p1, LMa/m;->s:LMa/m;

    new-instance p4, LC0/J$b;

    invoke-direct {p4, p0}, LC0/J$b;-><init>(LC0/J;)V

    invoke-static {p1, p4}, LMa/j;->a(LMa/m;Lab/a;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LC0/J;->j:Lkotlin/Lazy;

    .line 11
    new-instance p1, LC0/k;

    invoke-direct {p1, p2, p3}, LC0/k;-><init>(Li0/h;LC0/s;)V

    iput-object p1, p0, LC0/J;->k:LC0/k;

    .line 12
    new-instance p1, LI/c;

    const/16 p2, 0x10

    new-array p2, p2, [LC0/J$a;

    const/4 p3, 0x0

    invoke-direct {p1, p2, p3}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 13
    iput-object p1, p0, LC0/J;->l:LI/c;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/view/View;Li0/h;LC0/s;Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    .line 14
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    move-result-object p4

    invoke-static {p4}, LC0/M;->d(Landroid/view/Choreographer;)Ljava/util/concurrent/Executor;

    move-result-object p4

    .line 15
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LC0/J;-><init>(Landroid/view/View;Li0/h;LC0/s;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public static final synthetic a(LC0/J;)Landroid/view/inputmethod/BaseInputConnection;
    .locals 0

    .line 1
    invoke-direct {p0}, LC0/J;->g()Landroid/view/inputmethod/BaseInputConnection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LC0/J;)LC0/k;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/J;->k:LC0/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LC0/J;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/J;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LC0/J;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/J;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LC0/J;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/J;->f:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object p0
.end method

.method private final g()Landroid/view/inputmethod/BaseInputConnection;
    .locals 1

    .line 1
    iget-object v0, p0, LC0/J;->j:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/inputmethod/BaseInputConnection;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final f(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 3

    .line 1
    iget-boolean v0, p0, LC0/J;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    iget-object v0, p0, LC0/J;->h:LC0/q;

    .line 8
    .line 9
    iget-object v1, p0, LC0/J;->g:LC0/G;

    .line 10
    .line 11
    invoke-static {p1, v0, v1}, LC0/M;->h(Landroid/view/inputmethod/EditorInfo;LC0/q;LC0/G;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, LC0/M;->c(Landroid/view/inputmethod/EditorInfo;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, LC0/J;->g:LC0/G;

    .line 18
    .line 19
    iget-object v0, p0, LC0/J;->h:LC0/q;

    .line 20
    .line 21
    invoke-virtual {v0}, LC0/q;->b()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    new-instance v1, LC0/J$c;

    .line 26
    .line 27
    invoke-direct {v1, p0}, LC0/J$c;-><init>(LC0/J;)V

    .line 28
    .line 29
    .line 30
    new-instance v2, LC0/A;

    .line 31
    .line 32
    invoke-direct {v2, p1, v1, v0}, LC0/A;-><init>(LC0/G;LC0/r;Z)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LC0/J;->i:Ljava/util/List;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 38
    .line 39
    invoke-direct {v0, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    return-object v2
.end method

.method public final h()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LC0/J;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LC0/J;->d:Z

    .line 2
    .line 3
    return v0
.end method
