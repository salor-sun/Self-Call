.class public abstract Lcom/facebook/react/devsupport/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/devsupport/O$a;
    }
.end annotation


# static fields
.field public static final E:Lcom/facebook/react/devsupport/O$a;


# instance fields
.field private A:Z

.field private B:Z

.field private C:Z

.field private final D:Ljava/util/List;

.field private final a:Landroid/content/Context;

.field private final b:Lcom/facebook/react/devsupport/l0;

.field private final c:Ljava/lang/String;

.field private final d:LM5/b;

.field private final e:Ljava/util/Map;

.field private final f:LE5/i;

.field private g:LM5/c;

.field private h:LM5/h;

.field private i:Lcom/facebook/react/bridge/ReactContext;

.field private final j:La6/a;

.field private final k:Lcom/facebook/react/devsupport/t;

.field private l:Ljava/lang/String;

.field private m:[LM5/j;

.field private n:LM5/f;

.field private o:I

.field private final p:LE5/f;

.field private final q:Landroid/content/BroadcastReceiver;

.field private final r:Ljava/util/LinkedHashMap;

.field private final s:Ljava/io/File;

.field private final t:Ljava/io/File;

.field private final u:Lcom/facebook/react/bridge/DefaultJSExceptionHandler;

.field private v:LE5/h;

.field private w:Landroid/app/AlertDialog;

.field private x:Lcom/facebook/react/devsupport/m;

.field private y:Z

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/facebook/react/devsupport/O$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/facebook/react/devsupport/O$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/facebook/react/devsupport/O;->E:Lcom/facebook/react/devsupport/O$a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/facebook/react/devsupport/l0;Ljava/lang/String;ZLM5/i;LM5/b;ILjava/util/Map;LE5/i;LM5/c;LM5/h;)V
    .locals 0

    .line 1
    const-string p5, "applicationContext"

    .line 2
    .line 3
    invoke-static {p1, p5}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p5, "reactInstanceDevHelper"

    .line 7
    .line 8
    invoke-static {p2, p5}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/facebook/react/devsupport/O;->c:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p6, p0, Lcom/facebook/react/devsupport/O;->d:LM5/b;

    .line 21
    .line 22
    iput-object p8, p0, Lcom/facebook/react/devsupport/O;->e:Ljava/util/Map;

    .line 23
    .line 24
    iput-object p9, p0, Lcom/facebook/react/devsupport/O;->f:LE5/i;

    .line 25
    .line 26
    iput-object p10, p0, Lcom/facebook/react/devsupport/O;->g:LM5/c;

    .line 27
    .line 28
    iput-object p11, p0, Lcom/facebook/react/devsupport/O;->h:LM5/h;

    .line 29
    .line 30
    new-instance p3, Lcom/facebook/react/devsupport/s;

    .line 31
    .line 32
    new-instance p5, Lcom/facebook/react/devsupport/O$b;

    .line 33
    .line 34
    invoke-direct {p5, p0}, Lcom/facebook/react/devsupport/O$b;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p3, p1, p5}, Lcom/facebook/react/devsupport/s;-><init>(Landroid/content/Context;Lcom/facebook/react/devsupport/s$b;)V

    .line 38
    .line 39
    .line 40
    iput-object p3, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 41
    .line 42
    new-instance p5, Lcom/facebook/react/devsupport/t;

    .line 43
    .line 44
    invoke-interface {p3}, La6/a;->i()Lg6/e;

    .line 45
    .line 46
    .line 47
    move-result-object p6

    .line 48
    invoke-direct {p5, p3, p1, p6}, Lcom/facebook/react/devsupport/t;-><init>(La6/a;Landroid/content/Context;Lg6/e;)V

    .line 49
    .line 50
    .line 51
    iput-object p5, p0, Lcom/facebook/react/devsupport/O;->k:Lcom/facebook/react/devsupport/t;

    .line 52
    .line 53
    new-instance p3, LE5/f;

    .line 54
    .line 55
    new-instance p5, Lcom/facebook/react/devsupport/x;

    .line 56
    .line 57
    invoke-direct {p5, p0}, Lcom/facebook/react/devsupport/x;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 58
    .line 59
    .line 60
    invoke-direct {p3, p5, p7}, LE5/f;-><init>(LE5/f$a;I)V

    .line 61
    .line 62
    .line 63
    iput-object p3, p0, Lcom/facebook/react/devsupport/O;->p:LE5/f;

    .line 64
    .line 65
    new-instance p3, Lcom/facebook/react/devsupport/O$d;

    .line 66
    .line 67
    invoke-direct {p3, p0}, Lcom/facebook/react/devsupport/O$d;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 68
    .line 69
    .line 70
    iput-object p3, p0, Lcom/facebook/react/devsupport/O;->q:Landroid/content/BroadcastReceiver;

    .line 71
    .line 72
    new-instance p3, Ljava/util/LinkedHashMap;

    .line 73
    .line 74
    invoke-direct {p3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object p3, p0, Lcom/facebook/react/devsupport/O;->r:Ljava/util/LinkedHashMap;

    .line 78
    .line 79
    new-instance p3, Lcom/facebook/react/bridge/DefaultJSExceptionHandler;

    .line 80
    .line 81
    invoke-direct {p3}, Lcom/facebook/react/bridge/DefaultJSExceptionHandler;-><init>()V

    .line 82
    .line 83
    .line 84
    iput-object p3, p0, Lcom/facebook/react/devsupport/O;->u:Lcom/facebook/react/bridge/DefaultJSExceptionHandler;

    .line 85
    .line 86
    new-instance p3, Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 89
    .line 90
    .line 91
    iput-object p3, p0, Lcom/facebook/react/devsupport/O;->D:Ljava/util/List;

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/facebook/react/devsupport/O;->j0()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p3

    .line 97
    new-instance p5, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p5, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string p6, "ReactNativeDevBundle.js"

    .line 106
    .line 107
    invoke-virtual {p5, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p5

    .line 114
    new-instance p6, Ljava/io/File;

    .line 115
    .line 116
    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 117
    .line 118
    .line 119
    move-result-object p7

    .line 120
    invoke-direct {p6, p7, p5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    iput-object p6, p0, Lcom/facebook/react/devsupport/O;->s:Ljava/io/File;

    .line 124
    .line 125
    sget-object p5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 126
    .line 127
    invoke-virtual {p3, p5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    const-string p5, "toLowerCase(...)"

    .line 132
    .line 133
    invoke-static {p3, p5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    new-instance p5, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p5, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string p3, "_dev_js_split_bundles"

    .line 145
    .line 146
    invoke-virtual {p5, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p3

    .line 153
    const/4 p5, 0x0

    .line 154
    invoke-virtual {p1, p3, p5}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    const-string p3, "getDir(...)"

    .line 159
    .line 160
    invoke-static {p1, p3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    iput-object p1, p0, Lcom/facebook/react/devsupport/O;->t:Ljava/io/File;

    .line 164
    .line 165
    invoke-virtual {p0, p4}, Lcom/facebook/react/devsupport/O;->q(Z)V

    .line 166
    .line 167
    .line 168
    iget-object p1, p0, Lcom/facebook/react/devsupport/O;->g:LM5/c;

    .line 169
    .line 170
    if-nez p1, :cond_0

    .line 171
    .line 172
    new-instance p1, Lcom/facebook/react/devsupport/q;

    .line 173
    .line 174
    invoke-direct {p1, p2}, Lcom/facebook/react/devsupport/q;-><init>(Lcom/facebook/react/devsupport/l0;)V

    .line 175
    .line 176
    .line 177
    iput-object p1, p0, Lcom/facebook/react/devsupport/O;->g:LM5/c;

    .line 178
    .line 179
    :cond_0
    iget-object p1, p0, Lcom/facebook/react/devsupport/O;->h:LM5/h;

    .line 180
    .line 181
    if-nez p1, :cond_1

    .line 182
    .line 183
    new-instance p1, Lcom/facebook/react/devsupport/j0;

    .line 184
    .line 185
    new-instance p2, Lcom/facebook/react/devsupport/y;

    .line 186
    .line 187
    invoke-direct {p2, p0}, Lcom/facebook/react/devsupport/y;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 188
    .line 189
    .line 190
    invoke-direct {p1, p2}, Lcom/facebook/react/devsupport/j0;-><init>(Lf1/i;)V

    .line 191
    .line 192
    .line 193
    iput-object p1, p0, Lcom/facebook/react/devsupport/O;->h:LM5/h;

    .line 194
    .line 195
    :cond_1
    return-void
.end method

.method private static final A0(Lcom/facebook/react/devsupport/O;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "host"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 7
    .line 8
    invoke-interface {v0}, La6/a;->i()Lg6/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Lg6/e;->d(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0}, LM5/e;->x()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static final B0(Lcom/facebook/react/devsupport/O;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 2
    .line 3
    invoke-interface {v0}, La6/a;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    xor-int/lit8 v1, v1, 0x1

    .line 8
    .line 9
    invoke-interface {v0, v1}, La6/a;->b(Z)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/facebook/react/devsupport/l0;->g()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private static final C0(Lcom/facebook/react/devsupport/O;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 2
    .line 3
    invoke-interface {v0}, La6/a;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v1, v0, 0x1

    .line 8
    .line 9
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 10
    .line 11
    invoke-interface {v2, v1}, La6/a;->c(Z)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/facebook/react/devsupport/O;->i:Lcom/facebook/react/bridge/ReactContext;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const-class v2, Lcom/facebook/react/devsupport/HMRClient;

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/facebook/react/devsupport/HMRClient;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-interface {v1}, Lcom/facebook/react/devsupport/HMRClient;->enable()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lcom/facebook/react/devsupport/HMRClient;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-interface {v1}, Lcom/facebook/react/devsupport/HMRClient;->disable()V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    if-nez v0, :cond_2

    .line 46
    .line 47
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 48
    .line 49
    invoke-interface {v0}, La6/a;->h()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_2

    .line 54
    .line 55
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 56
    .line 57
    sget v1, Lcom/facebook/react/o;->n:I

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const/4 v2, 0x1

    .line 64
    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 72
    .line 73
    invoke-interface {v0, v2}, La6/a;->k(Z)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p0}, LM5/e;->x()V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void
.end method

.method private static final D0(Lcom/facebook/react/devsupport/O;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 2
    .line 3
    invoke-interface {v0}, La6/a;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/facebook/react/devsupport/l0;->a()Landroid/app/Activity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string v0, "ReactNative"

    .line 18
    .line 19
    const-string v1, "Unable to get reference to react activity"

    .line 20
    .line 21
    invoke-static {v0, v1}, Lk4/a;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object v1, Lcom/facebook/react/devsupport/m;->d:Lcom/facebook/react/devsupport/m$a;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Lcom/facebook/react/devsupport/m$a;->d(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 31
    .line 32
    invoke-interface {p0}, La6/a;->d()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    xor-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    invoke-interface {p0, v0}, La6/a;->j(Z)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private static final E0(Lcom/facebook/react/devsupport/O;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Lcom/facebook/react/devsupport/u;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const/high16 v1, 0x10000000

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic F(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->B0(Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method private static final F0([LM5/d;Lcom/facebook/react/devsupport/O;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    aget-object p0, p0, p3

    .line 2
    .line 3
    invoke-interface {p0}, LM5/d;->a()V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    iput-object p0, p1, Lcom/facebook/react/devsupport/O;->w:Landroid/app/AlertDialog;

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic G(Lcom/facebook/react/devsupport/O;Ljava/lang/String;[LM5/j;ILM5/f;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/facebook/react/devsupport/O;->K0(Lcom/facebook/react/devsupport/O;Ljava/lang/String;[LM5/j;ILM5/f;)V

    return-void
.end method

.method private static final G0(Lcom/facebook/react/devsupport/O;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/facebook/react/devsupport/O;->w:Landroid/app/AlertDialog;

    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H(Lcom/facebook/react/devsupport/O;LM5/g;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/devsupport/O;->m0(Lcom/facebook/react/devsupport/O;LM5/g;)V

    return-void
.end method

.method private static final H0(Lcom/facebook/react/devsupport/O;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 2
    .line 3
    invoke-interface {v0}, La6/a;->h()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 10
    .line 11
    invoke-interface {v0}, La6/a;->e()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 18
    .line 19
    sget v1, Lcom/facebook/react/o;->m:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-interface {v0, v1}, La6/a;->c(Z)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-interface {p0}, LM5/e;->x()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static synthetic I(Lcom/facebook/react/devsupport/O;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/devsupport/O;->G0(Lcom/facebook/react/devsupport/O;Landroid/content/DialogInterface;)V

    return-void
.end method

.method private static final I0(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/devsupport/O;->D()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic J(Lcom/facebook/react/devsupport/O;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/devsupport/O;->w0(Lcom/facebook/react/devsupport/O;Z)V

    return-void
.end method

.method private final J0(Ljava/lang/String;[LM5/j;ILM5/f;)V
    .locals 6

    .line 1
    new-instance v0, Lcom/facebook/react/devsupport/v;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move v4, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/facebook/react/devsupport/v;-><init>(Lcom/facebook/react/devsupport/O;Ljava/lang/String;[LM5/j;ILM5/f;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic K(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->H0(Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method private static final K0(Lcom/facebook/react/devsupport/O;Ljava/lang/String;[LM5/j;ILM5/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/facebook/react/devsupport/O;->N0(Ljava/lang/String;[LM5/j;ILM5/f;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/facebook/react/devsupport/O;->v:LE5/h;

    .line 5
    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    const-string p1, "RedBox"

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/facebook/react/devsupport/O;->d(Ljava/lang/String;)LE5/h;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    new-instance p2, Lcom/facebook/react/devsupport/r0;

    .line 17
    .line 18
    invoke-direct {p2, p0}, Lcom/facebook/react/devsupport/r0;-><init>(LM5/e;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1}, Lcom/facebook/react/devsupport/r0;->e(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iput-object p2, p0, Lcom/facebook/react/devsupport/O;->v:LE5/h;

    .line 25
    .line 26
    :cond_1
    iget-object p1, p0, Lcom/facebook/react/devsupport/O;->v:LE5/h;

    .line 27
    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    invoke-interface {p1}, LE5/h;->a()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 p2, 0x1

    .line 35
    if-ne p1, p2, :cond_2

    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    iget-object p0, p0, Lcom/facebook/react/devsupport/O;->v:LE5/h;

    .line 39
    .line 40
    if-eqz p0, :cond_3

    .line 41
    .line 42
    invoke-interface {p0}, LE5/h;->b()V

    .line 43
    .line 44
    .line 45
    :cond_3
    return-void
.end method

.method public static synthetic L(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->z0(Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method public static synthetic M(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->E0(Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method private static final M0(Lcom/facebook/react/devsupport/O;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 2
    .line 3
    invoke-interface {v0}, La6/a;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    xor-int/lit8 v1, v1, 0x1

    .line 8
    .line 9
    invoke-interface {v0, v1}, La6/a;->b(Z)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/facebook/react/devsupport/l0;->g()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic N(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->x0(Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method private final N0(Ljava/lang/String;[LM5/j;ILM5/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/devsupport/O;->l:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/facebook/react/devsupport/O;->m:[LM5/j;

    .line 4
    .line 5
    iput p3, p0, Lcom/facebook/react/devsupport/O;->o:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/facebook/react/devsupport/O;->n:LM5/f;

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic O(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->D0(Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method public static synthetic P(Lcom/facebook/react/devsupport/O;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/devsupport/O;->v0(Lcom/facebook/react/devsupport/O;Z)V

    return-void
.end method

.method public static synthetic Q(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->I0(Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method public static synthetic R(Lcom/facebook/react/devsupport/O;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/devsupport/O;->A0(Lcom/facebook/react/devsupport/O;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic S(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->C0(Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method public static synthetic T(Lcom/facebook/react/devsupport/O;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->Y(Lcom/facebook/react/devsupport/O;)Landroid/content/Context;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic U(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->r0(Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method public static synthetic V([LM5/d;Lcom/facebook/react/devsupport/O;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/facebook/react/devsupport/O;->F0([LM5/d;Lcom/facebook/react/devsupport/O;Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic W(Ljava/lang/Exception;Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/devsupport/O;->t0(Ljava/lang/Exception;Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method public static synthetic X(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/devsupport/O;->M0(Lcom/facebook/react/devsupport/O;)V

    return-void
.end method

.method private static final Y(Lcom/facebook/react/devsupport/O;)Landroid/content/Context;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/facebook/react/devsupport/l0;->a()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public static final synthetic Z(Lcom/facebook/react/devsupport/O;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/O;->e:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic a0(Lcom/facebook/react/devsupport/O;)LM5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/O;->d:LM5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b0(Lcom/facebook/react/devsupport/O;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/devsupport/O;->s0(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c0(Lcom/facebook/react/devsupport/O;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/react/devsupport/O;->C:Z

    .line 2
    .line 3
    return-void
.end method

.method private final d0(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Z)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 12
    .line 13
    if-lt v0, v1, :cond_1

    .line 14
    .line 15
    if-eqz p4, :cond_0

    .line 16
    .line 17
    const/4 p4, 0x2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p4, 0x4

    .line 20
    :goto_0
    invoke-static {p1, p2, p3, p4}, LG1/S;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private final h0()Ljava/lang/String;
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/facebook/react/devsupport/l0;->c()Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return-object v0

    .line 12
    :catch_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method private final l0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->w:Landroid/app/AlertDialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/facebook/react/devsupport/O;->w:Landroid/app/AlertDialog;

    .line 10
    .line 11
    return-void
.end method

.method private static final m0(Lcom/facebook/react/devsupport/O;LM5/g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/O;->k:Lcom/facebook/react/devsupport/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/react/devsupport/t;->v(LM5/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final n0(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "Exception in native call from JS"

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    move-object v1, v2

    .line 12
    :cond_0
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :goto_0
    if-eqz v1, :cond_1

    .line 20
    .line 21
    const-string v3, "\n\n"

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    instance-of v1, p1, Lcom/facebook/react/common/JavascriptException;

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    const-string v0, "ReactNative"

    .line 43
    .line 44
    invoke-static {v0, v2, p1}, Lk4/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const/4 v0, 0x0

    .line 52
    new-array v0, v0, [LM5/j;

    .line 53
    .line 54
    const/4 v1, -0x1

    .line 55
    sget-object v2, LM5/f;->r:LM5/f;

    .line 56
    .line 57
    invoke-direct {p0, p1, v0, v1, v2}, Lcom/facebook/react/devsupport/O;->J0(Ljava/lang/String;[LM5/j;ILM5/f;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p0, v0, p1}, Lcom/facebook/react/devsupport/O;->L0(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method private final o0()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->B:Z

    .line 5
    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->x:Lcom/facebook/react/devsupport/m;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 13
    .line 14
    invoke-interface {v1}, La6/a;->d()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {v0, v1}, Lcom/facebook/react/devsupport/m;->b(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->A:Z

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 27
    .line 28
    const-string v2, "sensor"

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v2, "null cannot be cast to non-null type android.hardware.SensorManager"

    .line 35
    .line 36
    invoke-static {v0, v2}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    check-cast v0, Landroid/hardware/SensorManager;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->p:LE5/f;

    .line 42
    .line 43
    invoke-virtual {v2, v0}, LE5/f;->e(Landroid/hardware/SensorManager;)V

    .line 44
    .line 45
    .line 46
    iput-boolean v1, p0, Lcom/facebook/react/devsupport/O;->A:Z

    .line 47
    .line 48
    :cond_1
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->z:Z

    .line 49
    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    new-instance v0, Landroid/content/IntentFilter;

    .line 53
    .line 54
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 55
    .line 56
    .line 57
    sget-object v2, Lcom/facebook/react/devsupport/O;->E:Lcom/facebook/react/devsupport/O$a;

    .line 58
    .line 59
    iget-object v3, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 60
    .line 61
    invoke-static {v2, v3}, Lcom/facebook/react/devsupport/O$a;->a(Lcom/facebook/react/devsupport/O$a;Landroid/content/Context;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v0, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 69
    .line 70
    iget-object v3, p0, Lcom/facebook/react/devsupport/O;->q:Landroid/content/BroadcastReceiver;

    .line 71
    .line 72
    invoke-direct {p0, v2, v3, v0, v1}, Lcom/facebook/react/devsupport/O;->d0(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Z)V

    .line 73
    .line 74
    .line 75
    iput-boolean v1, p0, Lcom/facebook/react/devsupport/O;->z:Z

    .line 76
    .line 77
    :cond_2
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->y:Z

    .line 78
    .line 79
    if-eqz v0, :cond_3

    .line 80
    .line 81
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->g:LM5/c;

    .line 82
    .line 83
    if-eqz v0, :cond_3

    .line 84
    .line 85
    const-string v1, "Reloading..."

    .line 86
    .line 87
    invoke-interface {v0, v1}, LM5/c;->a(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->k:Lcom/facebook/react/devsupport/t;

    .line 91
    .line 92
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    new-instance v2, Lcom/facebook/react/devsupport/O$c;

    .line 101
    .line 102
    invoke-direct {v2, p0}, Lcom/facebook/react/devsupport/O$c;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/devsupport/t;->y(Ljava/lang/String;Lcom/facebook/react/devsupport/t$c;)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_4
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->x:Lcom/facebook/react/devsupport/m;

    .line 110
    .line 111
    const/4 v1, 0x0

    .line 112
    if-eqz v0, :cond_5

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Lcom/facebook/react/devsupport/m;->b(Z)V

    .line 115
    .line 116
    .line 117
    :cond_5
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->A:Z

    .line 118
    .line 119
    if-eqz v0, :cond_6

    .line 120
    .line 121
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->p:LE5/f;

    .line 122
    .line 123
    invoke-virtual {v0}, LE5/f;->f()V

    .line 124
    .line 125
    .line 126
    iput-boolean v1, p0, Lcom/facebook/react/devsupport/O;->A:Z

    .line 127
    .line 128
    :cond_6
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->z:Z

    .line 129
    .line 130
    if-eqz v0, :cond_7

    .line 131
    .line 132
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 133
    .line 134
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->q:Landroid/content/BroadcastReceiver;

    .line 135
    .line 136
    invoke-virtual {v0, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 137
    .line 138
    .line 139
    iput-boolean v1, p0, Lcom/facebook/react/devsupport/O;->z:Z

    .line 140
    .line 141
    :cond_7
    invoke-virtual {p0}, Lcom/facebook/react/devsupport/O;->o()V

    .line 142
    .line 143
    .line 144
    invoke-direct {p0}, Lcom/facebook/react/devsupport/O;->l0()V

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->g:LM5/c;

    .line 148
    .line 149
    if-eqz v0, :cond_8

    .line 150
    .line 151
    invoke-interface {v0}, LM5/c;->c()V

    .line 152
    .line 153
    .line 154
    :cond_8
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->k:Lcom/facebook/react/devsupport/t;

    .line 155
    .line 156
    invoke-virtual {v0}, Lcom/facebook/react/devsupport/t;->j()V

    .line 157
    .line 158
    .line 159
    return-void
.end method

.method private static final r0(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/devsupport/O;->o0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final s0(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/devsupport/E;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lcom/facebook/react/devsupport/E;-><init>(Ljava/lang/Exception;Lcom/facebook/react/devsupport/O;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final t0(Ljava/lang/Exception;Lcom/facebook/react/devsupport/O;)V
    .locals 2

    .line 1
    instance-of v0, p0, LE5/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0, p0}, Lcom/facebook/react/devsupport/O;->L0(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p1, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 14
    .line 15
    sget v1, Lcom/facebook/react/o;->v:I

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0, p0}, Lcom/facebook/react/devsupport/O;->L0(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private final u0(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->i:Lcom/facebook/react/bridge/ReactContext;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-object p1, p0, Lcom/facebook/react/devsupport/O;->i:Lcom/facebook/react/bridge/ReactContext;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->x:Lcom/facebook/react/devsupport/m;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lcom/facebook/react/devsupport/m;->b(Z)V

    .line 14
    .line 15
    .line 16
    :cond_1
    if-eqz p1, :cond_2

    .line 17
    .line 18
    new-instance v0, Lcom/facebook/react/devsupport/m;

    .line 19
    .line 20
    invoke-direct {v0, p1}, Lcom/facebook/react/devsupport/m;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/facebook/react/devsupport/O;->x:Lcom/facebook/react/devsupport/m;

    .line 24
    .line 25
    :cond_2
    if-eqz p1, :cond_5

    .line 26
    .line 27
    :try_start_0
    new-instance v0, Ljava/net/URL;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/facebook/react/devsupport/O;->s()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-direct {v0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const-string v2, "substring(...)"

    .line 48
    .line 49
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    move-object v2, v1

    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception v0

    .line 55
    move-object p1, v0

    .line 56
    goto :goto_3

    .line 57
    :goto_0
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v0}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {v0}, Ljava/net/URL;->getPort()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    const/4 v4, -0x1

    .line 70
    if-eq v1, v4, :cond_4

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/net/URL;->getPort()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    :goto_1
    move v4, v0

    .line 77
    goto :goto_2

    .line 78
    :cond_4
    invoke-virtual {v0}, Ljava/net/URL;->getDefaultPort()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    goto :goto_1

    .line 83
    :goto_2
    const-class v0, Lcom/facebook/react/devsupport/HMRClient;

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    move-object v0, p1

    .line 90
    check-cast v0, Lcom/facebook/react/devsupport/HMRClient;

    .line 91
    .line 92
    const-string v1, "android"

    .line 93
    .line 94
    iget-object p1, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 95
    .line 96
    invoke-interface {p1}, La6/a;->e()Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    invoke-interface/range {v0 .. v6}, Lcom/facebook/react/devsupport/HMRClient;->setup(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    .line 102
    .line 103
    goto :goto_4

    .line 104
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {p0, v0, p1}, Lcom/facebook/react/devsupport/O;->L0(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 109
    .line 110
    .line 111
    :cond_5
    :goto_4
    invoke-virtual {p0}, Lcom/facebook/react/devsupport/O;->q0()V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method private static final v0(Lcom/facebook/react/devsupport/O;Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 2
    .line 3
    invoke-interface {p0, p1}, La6/a;->j(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static final w0(Lcom/facebook/react/devsupport/O;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, La6/a;->c(Z)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LM5/e;->x()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final x0(Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/devsupport/O;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final y0(Ljava/lang/String;)V
    .locals 5

    .line 1
    :try_start_0
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/net/URL;->getPort()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, -0x1

    .line 11
    if-eq p1, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/net/URL;->getPort()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v0}, Ljava/net/URL;->getDefaultPort()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    :goto_0
    iget-object v1, p0, Lcom/facebook/react/devsupport/O;->g:LM5/c;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 27
    .line 28
    sget v3, Lcom/facebook/react/o;->q:I

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v4, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v0, ":"

    .line 43
    .line 44
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {v2, v3, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string v0, "getString(...)"

    .line 63
    .line 64
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v1, p1}, LM5/c;->a(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    const/4 p1, 0x1

    .line 71
    iput-boolean p1, p0, Lcom/facebook/react/devsupport/O;->y:Z

    .line 72
    .line 73
    return-void

    .line 74
    :catch_0
    move-exception p1

    .line 75
    new-instance v0, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v1, "Bundle url format is invalid. \n\n"

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const-string v0, "ReactNative"

    .line 93
    .line 94
    invoke-static {v0, p1}, Lk4/a;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method private static final z0(Lcom/facebook/react/devsupport/O;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/facebook/react/devsupport/l0;->a()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, Lcom/facebook/react/devsupport/g;->a:Lcom/facebook/react/devsupport/g;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 19
    .line 20
    new-instance v3, Lcom/facebook/react/devsupport/D;

    .line 21
    .line 22
    invoke-direct {v3, p0}, Lcom/facebook/react/devsupport/D;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v0, v2, v3}, Lcom/facebook/react/devsupport/g;->e(Landroid/content/Context;La6/a;Lcom/facebook/react/devsupport/g$a;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    :goto_0
    const-string p0, "ReactNative"

    .line 30
    .line 31
    const-string v0, "Unable to launch change bundle location because react activity is not available"

    .line 32
    .line 33
    invoke-static {p0, v0}, Lk4/a;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public A()Z
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->B:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->s:Ljava/io/File;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    :try_start_0
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    invoke-virtual {v2, v0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget-object v3, p0, Lcom/facebook/react/devsupport/O;->s:Ljava/io/File;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/io/File;->lastModified()J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    iget-wide v5, v2, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 39
    .line 40
    cmp-long v2, v3, v5

    .line 41
    .line 42
    if-lez v2, :cond_2

    .line 43
    .line 44
    new-instance v2, Ljava/io/File;

    .line 45
    .line 46
    sget-object v3, Lbb/I;->a:Lbb/I;

    .line 47
    .line 48
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 49
    .line 50
    const-string v4, "/data/local/tmp/exopackage/%s//secondary-dex"

    .line 51
    .line 52
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const/4 v5, 0x1

    .line 57
    invoke-static {v0, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v3, v4, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v3, "format(...)"

    .line 66
    .line 67
    invoke-static {v0, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_1

    .line 78
    .line 79
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->s:Ljava/io/File;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/io/File;->lastModified()J

    .line 82
    .line 83
    .line 84
    move-result-wide v3

    .line 85
    invoke-virtual {v2}, Ljava/io/File;->lastModified()J

    .line 86
    .line 87
    .line 88
    move-result-wide v6
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    cmp-long v0, v3, v6

    .line 90
    .line 91
    if-lez v0, :cond_0

    .line 92
    .line 93
    return v5

    .line 94
    :cond_0
    return v1

    .line 95
    :cond_1
    return v5

    .line 96
    :catch_0
    const-string v0, "ReactNative"

    .line 97
    .line 98
    const-string v2, "DevSupport is unable to get current app info"

    .line 99
    .line 100
    invoke-static {v0, v2}, Lk4/a;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    return v1
.end method

.method public B()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->w:Landroid/app/AlertDialog;

    .line 2
    .line 3
    if-nez v0, :cond_b

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->B:Z

    .line 6
    .line 7
    if-eqz v0, :cond_b

    .line 8
    .line 9
    invoke-static {}, Landroid/app/ActivityManager;->isUserAMonkey()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_4

    .line 16
    .line 17
    :cond_0
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v1, Ljava/util/HashSet;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 28
    .line 29
    sget v3, Lcom/facebook/react/o;->u:I

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v3, Lcom/facebook/react/devsupport/F;

    .line 36
    .line 37
    invoke-direct {v3, p0}, Lcom/facebook/react/devsupport/F;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 44
    .line 45
    invoke-interface {v2}, La6/a;->f()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_3

    .line 50
    .line 51
    iget-boolean v2, p0, Lcom/facebook/react/devsupport/O;->C:Z

    .line 52
    .line 53
    iget-object v3, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 54
    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    sget v4, Lcom/facebook/react/o;->h:I

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    sget v4, Lcom/facebook/react/o;->i:I

    .line 61
    .line 62
    :goto_0
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    const-string v4, "getString(...)"

    .line 67
    .line 68
    invoke-static {v3, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    if-nez v2, :cond_2

    .line 72
    .line 73
    invoke-interface {v1, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_2
    new-instance v2, Lcom/facebook/react/devsupport/G;

    .line 77
    .line 78
    invoke-direct {v2, p0}, Lcom/facebook/react/devsupport/G;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    :cond_3
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 85
    .line 86
    sget v3, Lcom/facebook/react/o;->b:I

    .line 87
    .line 88
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    new-instance v3, Lcom/facebook/react/devsupport/H;

    .line 93
    .line 94
    invoke-direct {v3, p0}, Lcom/facebook/react/devsupport/H;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 101
    .line 102
    sget v3, Lcom/facebook/react/o;->p:I

    .line 103
    .line 104
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    new-instance v3, Lcom/facebook/react/devsupport/I;

    .line 109
    .line 110
    invoke-direct {v3, p0}, Lcom/facebook/react/devsupport/I;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 117
    .line 118
    invoke-interface {v2}, La6/a;->e()Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-eqz v2, :cond_4

    .line 123
    .line 124
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 125
    .line 126
    sget v3, Lcom/facebook/react/o;->o:I

    .line 127
    .line 128
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    goto :goto_1

    .line 133
    :cond_4
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 134
    .line 135
    sget v3, Lcom/facebook/react/o;->l:I

    .line 136
    .line 137
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    :goto_1
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    new-instance v3, Lcom/facebook/react/devsupport/J;

    .line 145
    .line 146
    invoke-direct {v3, p0}, Lcom/facebook/react/devsupport/J;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 147
    .line 148
    .line 149
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 153
    .line 154
    invoke-interface {v2}, La6/a;->d()Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_5

    .line 159
    .line 160
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 161
    .line 162
    sget v3, Lcom/facebook/react/o;->t:I

    .line 163
    .line 164
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    goto :goto_2

    .line 169
    :cond_5
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 170
    .line 171
    sget v3, Lcom/facebook/react/o;->s:I

    .line 172
    .line 173
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    :goto_2
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    new-instance v3, Lcom/facebook/react/devsupport/K;

    .line 181
    .line 182
    invoke-direct {v3, p0}, Lcom/facebook/react/devsupport/K;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 189
    .line 190
    sget v3, Lcom/facebook/react/o;->w:I

    .line 191
    .line 192
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    new-instance v3, Lcom/facebook/react/devsupport/L;

    .line 197
    .line 198
    invoke-direct {v3, p0}, Lcom/facebook/react/devsupport/L;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->r:Ljava/util/LinkedHashMap;

    .line 205
    .line 206
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    if-nez v2, :cond_6

    .line 211
    .line 212
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->r:Ljava/util/LinkedHashMap;

    .line 213
    .line 214
    invoke-virtual {v0, v2}, Ljava/util/AbstractMap;->putAll(Ljava/util/Map;)V

    .line 215
    .line 216
    .line 217
    :cond_6
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    const-string v3, "<get-values>(...)"

    .line 222
    .line 223
    invoke-static {v2, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    const/4 v3, 0x0

    .line 227
    new-array v4, v3, [LM5/d;

    .line 228
    .line 229
    invoke-interface {v2, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    check-cast v2, [LM5/d;

    .line 234
    .line 235
    iget-object v4, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 236
    .line 237
    invoke-interface {v4}, Lcom/facebook/react/devsupport/l0;->a()Landroid/app/Activity;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    if-eqz v4, :cond_a

    .line 242
    .line 243
    invoke-virtual {v4}, Landroid/app/Activity;->isFinishing()Z

    .line 244
    .line 245
    .line 246
    move-result v5

    .line 247
    if-eqz v5, :cond_7

    .line 248
    .line 249
    goto/16 :goto_3

    .line 250
    .line 251
    :cond_7
    new-instance v5, Landroid/widget/LinearLayout;

    .line 252
    .line 253
    invoke-direct {v5, v4}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 254
    .line 255
    .line 256
    const/4 v6, 0x1

    .line 257
    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 258
    .line 259
    .line 260
    new-instance v7, Landroid/widget/TextView;

    .line 261
    .line 262
    invoke-direct {v7, v4}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 263
    .line 264
    .line 265
    sget v8, Lcom/facebook/react/o;->j:I

    .line 266
    .line 267
    invoke-virtual {p0}, Lcom/facebook/react/devsupport/O;->j0()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v9

    .line 271
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v9

    .line 275
    invoke-virtual {v4, v8, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 280
    .line 281
    .line 282
    const/16 v8, 0x32

    .line 283
    .line 284
    invoke-virtual {v7, v3, v8, v3, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 285
    .line 286
    .line 287
    const/16 v8, 0x11

    .line 288
    .line 289
    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setGravity(I)V

    .line 290
    .line 291
    .line 292
    const/high16 v9, 0x41800000    # 16.0f

    .line 293
    .line 294
    invoke-virtual {v7, v9}, Landroid/widget/TextView;->setTextSize(F)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v7}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    .line 298
    .line 299
    .line 300
    move-result-object v9

    .line 301
    invoke-virtual {v7, v9, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v5, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 305
    .line 306
    .line 307
    invoke-direct {p0}, Lcom/facebook/react/devsupport/O;->h0()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v6

    .line 311
    if-eqz v6, :cond_8

    .line 312
    .line 313
    new-instance v7, Landroid/widget/TextView;

    .line 314
    .line 315
    invoke-direct {v7, v4}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 316
    .line 317
    .line 318
    sget v9, Lcom/facebook/react/o;->k:I

    .line 319
    .line 320
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v6

    .line 324
    invoke-virtual {v4, v9, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v6

    .line 328
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 329
    .line 330
    .line 331
    const/16 v6, 0x14

    .line 332
    .line 333
    invoke-virtual {v7, v3, v6, v3, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setGravity(I)V

    .line 337
    .line 338
    .line 339
    const/high16 v6, 0x41600000    # 14.0f

    .line 340
    .line 341
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setTextSize(F)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v5, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 345
    .line 346
    .line 347
    :cond_8
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    const-string v6, "<get-keys>(...)"

    .line 352
    .line 353
    invoke-static {v0, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    check-cast v0, Ljava/util/Collection;

    .line 357
    .line 358
    new-array v3, v3, [Ljava/lang/String;

    .line 359
    .line 360
    invoke-interface {v0, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    check-cast v0, [Ljava/lang/String;

    .line 365
    .line 366
    new-instance v3, Lcom/facebook/react/devsupport/O$f;

    .line 367
    .line 368
    invoke-direct {v3, v4, v1, v0}, Lcom/facebook/react/devsupport/O$f;-><init>(Landroid/app/Activity;Ljava/util/Set;[Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 372
    .line 373
    invoke-direct {v0, v4}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v0, v5}, Landroid/app/AlertDialog$Builder;->setCustomTitle(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    new-instance v1, Lcom/facebook/react/devsupport/M;

    .line 381
    .line 382
    invoke-direct {v1, v2, p0}, Lcom/facebook/react/devsupport/M;-><init>([LM5/d;Lcom/facebook/react/devsupport/O;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v0, v3, v1}, Landroid/app/AlertDialog$Builder;->setAdapter(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    new-instance v1, Lcom/facebook/react/devsupport/N;

    .line 390
    .line 391
    invoke-direct {v1, p0}, Lcom/facebook/react/devsupport/N;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroid/app/AlertDialog$Builder;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    iput-object v0, p0, Lcom/facebook/react/devsupport/O;->w:Landroid/app/AlertDialog;

    .line 403
    .line 404
    if-eqz v0, :cond_9

    .line 405
    .line 406
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 407
    .line 408
    .line 409
    :cond_9
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->i:Lcom/facebook/react/bridge/ReactContext;

    .line 410
    .line 411
    if-eqz v0, :cond_b

    .line 412
    .line 413
    const-class v1, Lcom/facebook/react/modules/core/RCTNativeAppEventEmitter;

    .line 414
    .line 415
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    check-cast v0, Lcom/facebook/react/modules/core/RCTNativeAppEventEmitter;

    .line 420
    .line 421
    if-eqz v0, :cond_b

    .line 422
    .line 423
    const-string v1, "RCTDevMenuShown"

    .line 424
    .line 425
    const/4 v2, 0x0

    .line 426
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/modules/core/RCTNativeAppEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    return-void

    .line 430
    :cond_a
    :goto_3
    const-string v0, "ReactNative"

    .line 431
    .line 432
    const-string v1, "Unable to launch dev options menu because react activity isn\'t available"

    .line 433
    .line 434
    invoke-static {v0, v1}, Lk4/a;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    :cond_b
    :goto_4
    return-void
.end method

.method public C(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    .line 1
    const-string v0, "reactContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->i:Lcom/facebook/react/bridge/ReactContext;

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-direct {p0, p1}, Lcom/facebook/react/devsupport/O;->u0(Lcom/facebook/react/bridge/ReactContext;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public D()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->k:Lcom/facebook/react/devsupport/t;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/facebook/react/devsupport/O;->i:Lcom/facebook/react/bridge/ReactContext;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/facebook/react/devsupport/O;->a:Landroid/content/Context;

    .line 6
    .line 7
    sget v3, Lcom/facebook/react/o;->r:I

    .line 8
    .line 9
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/devsupport/t;->w(Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public E(Ljava/lang/String;LM5/d;)V
    .locals 1

    .line 1
    const-string v0, "optionName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "optionHandler"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->r:Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public L0(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "ReactNative"

    .line 7
    .line 8
    const-string v1, "Exception in native call"

    .line 9
    .line 10
    invoke-static {v0, v1, p2}, Lk4/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p2}, Lcom/facebook/react/devsupport/u0;->a(Ljava/lang/Throwable;)[LM5/j;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const/4 v0, -0x1

    .line 18
    sget-object v1, LM5/f;->s:LM5/f;

    .line 19
    .line 20
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/facebook/react/devsupport/O;->J0(Ljava/lang/String;[LM5/j;ILM5/f;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public a()Landroid/app/Activity;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/facebook/react/devsupport/l0;->a()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b(Ljava/lang/String;)Landroid/view/View;
    .locals 1

    .line 1
    const-string v0, "appKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/facebook/react/devsupport/l0;->b(Ljava/lang/String;)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public c(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->B:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/facebook/react/devsupport/A;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/facebook/react/devsupport/A;-><init>(Lcom/facebook/react/devsupport/O;Z)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public d(Ljava/lang/String;)LE5/h;
    .locals 1

    .line 1
    const-string v0, "moduleName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->f:LE5/i;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0, p1}, LE5/i;->d(Ljava/lang/String;)LE5/h;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return-object p1
.end method

.method public e(Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/facebook/react/devsupport/l0;->e(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final e0()LM5/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->g:LM5/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->h:LM5/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LM5/h;->f()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final f0()Lcom/facebook/react/devsupport/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->k:Lcom/facebook/react/devsupport/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->B:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/facebook/react/devsupport/B;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/facebook/react/devsupport/B;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final g0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ljava/lang/String;LM5/e$a;)V
    .locals 1

    .line 1
    const-string v0, "message"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "listener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->h:LM5/h;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1, p2}, LM5/h;->h(Ljava/lang/String;LM5/e$a;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public handleException(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->B:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-direct {p0, p1}, Lcom/facebook/react/devsupport/O;->n0(Ljava/lang/Exception;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->u:Lcom/facebook/react/bridge/DefaultJSExceptionHandler;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/facebook/react/bridge/DefaultJSExceptionHandler;->handleException(Ljava/lang/Exception;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final i()Lcom/facebook/react/bridge/ReactContext;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->i:Lcom/facebook/react/bridge/ReactContext;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i0()Lcom/facebook/react/devsupport/l0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->b:Lcom/facebook/react/devsupport/l0;

    .line 2
    .line 3
    return-object v0
.end method

.method public j(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->B:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/facebook/react/devsupport/w;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/facebook/react/devsupport/w;-><init>(Lcom/facebook/react/devsupport/O;Z)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method protected abstract j0()Ljava/lang/String;
.end method

.method public k()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->s:Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getAbsolutePath(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method protected final k0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->g:LM5/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LM5/c;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/facebook/react/devsupport/O;->y:Z

    .line 10
    .line 11
    return-void
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->k:Lcom/facebook/react/devsupport/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/facebook/react/devsupport/t;->i()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final n()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->B:Z

    .line 2
    .line 3
    return v0
.end method

.method public o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->v:LE5/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LE5/h;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public p(Landroid/util/Pair;)Landroid/util/Pair;
    .locals 2

    .line 1
    const-string v0, "errorInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->D:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    throw p1
.end method

.method public p0(Ljava/lang/String;LM5/a;)V
    .locals 9

    .line 1
    const-string v0, "bundleURL"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "callback"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->DOWNLOAD_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1}, Lcom/facebook/react/devsupport/O;->y0(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v5, Lcom/facebook/react/devsupport/b$a;

    .line 20
    .line 21
    invoke-direct {v5}, Lcom/facebook/react/devsupport/b$a;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lcom/facebook/react/devsupport/O;->k:Lcom/facebook/react/devsupport/t;

    .line 25
    .line 26
    new-instance v2, Lcom/facebook/react/devsupport/O$e;

    .line 27
    .line 28
    invoke-direct {v2, p0, v5, p2}, Lcom/facebook/react/devsupport/O$e;-><init>(Lcom/facebook/react/devsupport/O;Lcom/facebook/react/devsupport/b$a;LM5/a;)V

    .line 29
    .line 30
    .line 31
    iget-object v3, p0, Lcom/facebook/react/devsupport/O;->s:Ljava/io/File;

    .line 32
    .line 33
    const/16 v7, 0x10

    .line 34
    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    move-object v4, p1

    .line 38
    invoke-static/range {v1 .. v8}, Lcom/facebook/react/devsupport/t;->o(Lcom/facebook/react/devsupport/t;LM5/b;Ljava/io/File;Ljava/lang/String;Lcom/facebook/react/devsupport/b$a;LHc/B$a;ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final q(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/react/devsupport/O;->B:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/devsupport/O;->q0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q0()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->isOnUiThread()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/facebook/react/devsupport/O;->o0()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Lcom/facebook/react/devsupport/C;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/facebook/react/devsupport/C;-><init>(Lcom/facebook/react/devsupport/O;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final r()LM5/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->n:LM5/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->c:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lcom/facebook/react/devsupport/O;->k:Lcom/facebook/react/devsupport/t;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/facebook/react/devsupport/t;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object v0

    .line 15
    :cond_1
    :goto_0
    const-string v0, ""

    .line 16
    .line 17
    return-object v0
.end method

.method public t()LM5/i;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public u()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/devsupport/O;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->k:Lcom/facebook/react/devsupport/t;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/facebook/react/devsupport/t;->x()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final v()[LM5/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->m:[LM5/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public w(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    .line 1
    const-string v0, "reactContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/facebook/react/devsupport/O;->u0(Lcom/facebook/react/bridge/ReactContext;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public y(LM5/g;)V
    .locals 1

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/facebook/react/devsupport/z;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/facebook/react/devsupport/z;-><init>(Lcom/facebook/react/devsupport/O;LM5/g;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final z()La6/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/O;->j:La6/a;

    .line 2
    .line 3
    return-object v0
.end method
