.class public final Lcom/reactcommunity/rndatetimepicker/q;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/reactcommunity/rndatetimepicker/q$a;
    }
.end annotation


# instance fields
.field private final a:Landroid/os/Bundle;

.field private final b:Lcom/facebook/react/bridge/Promise;

.field private final c:Landroidx/fragment/app/q;

.field private final d:Lcom/facebook/react/bridge/ReactApplicationContext;

.field private e:Z

.field private f:Lcom/google/android/material/datepicker/r;

.field private g:Lcom/google/android/material/datepicker/r$e;


# direct methods
.method public constructor <init>(Landroid/os/Bundle;Lcom/facebook/react/bridge/Promise;Landroidx/fragment/app/q;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    const-string v0, "args"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "promise"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "fragmentManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "reactContext"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 25
    .line 26
    iput-object p2, p0, Lcom/reactcommunity/rndatetimepicker/q;->b:Lcom/facebook/react/bridge/Promise;

    .line 27
    .line 28
    iput-object p3, p0, Lcom/reactcommunity/rndatetimepicker/q;->c:Landroidx/fragment/app/q;

    .line 29
    .line 30
    iput-object p4, p0, Lcom/reactcommunity/rndatetimepicker/q;->d:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 31
    .line 32
    invoke-static {}, Lcom/google/android/material/datepicker/r$e;->c()Lcom/google/android/material/datepicker/r$e;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const-string p2, "datePicker(...)"

    .line 37
    .line 38
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 42
    .line 43
    return-void
.end method

.method public static final synthetic a(Lcom/reactcommunity/rndatetimepicker/q;)Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Lcom/reactcommunity/rndatetimepicker/q;)Lcom/facebook/react/bridge/Promise;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactcommunity/rndatetimepicker/q;->b:Lcom/facebook/react/bridge/Promise;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lcom/reactcommunity/rndatetimepicker/q;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/reactcommunity/rndatetimepicker/q;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic d(Lcom/reactcommunity/rndatetimepicker/q;)Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactcommunity/rndatetimepicker/q;->d:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lcom/reactcommunity/rndatetimepicker/q;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/reactcommunity/rndatetimepicker/q;->e:Z

    .line 2
    .line 3
    return-void
.end method

.method private final f()V
    .locals 2

    .line 1
    new-instance v0, Lcom/reactcommunity/rndatetimepicker/q$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/reactcommunity/rndatetimepicker/q$a;-><init>(Lcom/reactcommunity/rndatetimepicker/q;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->f:Lcom/google/android/material/datepicker/r;

    .line 7
    .line 8
    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/r;->t2(Lcom/google/android/material/datepicker/s;)Z

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->f:Lcom/google/android/material/datepicker/r;

    .line 15
    .line 16
    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/r;->s2(Landroid/content/DialogInterface$OnDismissListener;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private final g()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/reactcommunity/rndatetimepicker/q;->m()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/reactcommunity/rndatetimepicker/q;->o()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/reactcommunity/rndatetimepicker/q;->n()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/reactcommunity/rndatetimepicker/q;->j()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/reactcommunity/rndatetimepicker/q;->k()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/reactcommunity/rndatetimepicker/q;->l()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/r$e;->a()Lcom/google/android/material/datepicker/r;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->f:Lcom/google/android/material/datepicker/r;

    .line 26
    .line 27
    return-void
.end method

.method private final h(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->d:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v1, Landroid/util/TypedValue;

    .line 17
    .line 18
    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-virtual {v0, p1, v1, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 23
    .line 24
    .line 25
    iget p1, v1, Landroid/util/TypedValue;->resourceId:I

    .line 26
    .line 27
    :cond_1
    :goto_0
    return p1
.end method

.method private final j()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "dialogButtons"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v1, "negative"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "positive"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "label"

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget-object v3, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v3, v1}, Lcom/google/android/material/datepicker/r$e;->g(Ljava/lang/CharSequence;)Lcom/google/android/material/datepicker/r$e;

    .line 35
    .line 36
    .line 37
    :cond_1
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/r$e;->h(Ljava/lang/CharSequence;)Lcom/google/android/material/datepicker/r$e;

    .line 46
    .line 47
    .line 48
    :cond_2
    :goto_0
    return-void
.end method

.method private final k()V
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/material/datepicker/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/material/datepicker/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 7
    .line 8
    const-string v2, "firstDayOfWeek"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0, v1}, Lcom/google/android/material/datepicker/a$b;->b(I)Lcom/google/android/material/datepicker/a$b;

    .line 23
    .line 24
    .line 25
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 31
    .line 32
    const-string v3, "minimumDate"

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    iget-object v2, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 41
    .line 42
    invoke-static {v2}, Lcom/reactcommunity/rndatetimepicker/b;->l(Landroid/os/Bundle;)J

    .line 43
    .line 44
    .line 45
    move-result-wide v2

    .line 46
    invoke-static {v2, v3}, Lcom/google/android/material/datepicker/m;->a(J)Lcom/google/android/material/datepicker/m;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const-string v3, "from(...)"

    .line 51
    .line 52
    invoke-static {v2, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v2, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 59
    .line 60
    const-string v3, "maximumDate"

    .line 61
    .line 62
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    iget-object v2, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 69
    .line 70
    invoke-static {v2}, Lcom/reactcommunity/rndatetimepicker/b;->k(Landroid/os/Bundle;)J

    .line 71
    .line 72
    .line 73
    move-result-wide v2

    .line 74
    invoke-static {v2, v3}, Lcom/google/android/material/datepicker/l;->a(J)Lcom/google/android/material/datepicker/l;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    const-string v3, "before(...)"

    .line 79
    .line 80
    invoke-static {v2, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    :cond_2
    invoke-static {v1}, Lcom/google/android/material/datepicker/d;->c(Ljava/util/List;)Lcom/google/android/material/datepicker/a$c;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v0, v1}, Lcom/google/android/material/datepicker/a$b;->d(Lcom/google/android/material/datepicker/a$c;)Lcom/google/android/material/datepicker/a$b;

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/a$b;->a()Lcom/google/android/material/datepicker/a;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/r$e;->e(Lcom/google/android/material/datepicker/a;)Lcom/google/android/material/datepicker/r$e;

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method private final l()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "fullscreen"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget v0, LB7/a;->D:I

    .line 12
    .line 13
    invoke-direct {p0, v0}, Lcom/reactcommunity/rndatetimepicker/q;->h(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/r$e;->j(I)Lcom/google/android/material/datepicker/r$e;

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    sget v0, LB7/a;->F:I

    .line 24
    .line 25
    invoke-direct {p0, v0}, Lcom/reactcommunity/rndatetimepicker/q;->h(I)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/r$e;->j(I)Lcom/google/android/material/datepicker/r$e;

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private final m()V
    .locals 2

    .line 1
    new-instance v0, Lcom/reactcommunity/rndatetimepicker/h;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/reactcommunity/rndatetimepicker/h;-><init>(Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/reactcommunity/rndatetimepicker/h;->e()Ljava/lang/Long;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/r$e;->i(Ljava/lang/Object;)Lcom/google/android/material/datepicker/r$e;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private final n()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "initialInputMode"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "toUpperCase(...)"

    .line 35
    .line 36
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, Lcom/reactcommunity/rndatetimepicker/r;->valueOf(Ljava/lang/String;)Lcom/reactcommunity/rndatetimepicker/r;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Lcom/reactcommunity/rndatetimepicker/r;->r:Lcom/reactcommunity/rndatetimepicker/r;

    .line 44
    .line 45
    if-ne v0, v1, :cond_1

    .line 46
    .line 47
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 48
    .line 49
    const/4 v1, 0x1

    .line 50
    invoke-virtual {v0, v1}, Lcom/google/android/material/datepicker/r$e;->f(I)Lcom/google/android/material/datepicker/r$e;

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Lcom/google/android/material/datepicker/r$e;->f(I)Lcom/google/android/material/datepicker/r$e;

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Lcom/google/android/material/datepicker/r$e;->f(I)Lcom/google/android/material/datepicker/r$e;

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private final o()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "title"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->g:Lcom/google/android/material/datepicker/r$e;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/reactcommunity/rndatetimepicker/q;->a:Landroid/os/Bundle;

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lcom/google/android/material/datepicker/r$e;->k(Ljava/lang/CharSequence;)Lcom/google/android/material/datepicker/r$e;

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method private final p()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/reactcommunity/rndatetimepicker/q;->f:Lcom/google/android/material/datepicker/r;

    .line 2
    .line 3
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/reactcommunity/rndatetimepicker/q;->c:Landroidx/fragment/app/q;

    .line 7
    .line 8
    const-string v2, "RNCMaterialDatePicker"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Landroidx/fragment/app/h;->m2(Landroidx/fragment/app/q;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final i()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/reactcommunity/rndatetimepicker/q;->g()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/reactcommunity/rndatetimepicker/q;->f()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/reactcommunity/rndatetimepicker/q;->p()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
