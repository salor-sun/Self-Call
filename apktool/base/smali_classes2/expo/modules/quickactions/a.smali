.class public final Lexpo/modules/quickactions/a;
.super LW9/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/quickactions/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u001eB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0003\u00a2\u0006\u0004\u0008\n\u0010\tJ\u0019\u0010\u000e\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0011\u001a\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001f"
    }
    d2 = {
        "Lexpo/modules/quickactions/a;",
        "LW9/c;",
        "<init>",
        "()V",
        "",
        "Lexpo/modules/quickactions/ActionObject;",
        "items",
        "LMa/D;",
        "w",
        "(Ljava/util/List;)V",
        "x",
        "",
        "icon",
        "",
        "v",
        "(Ljava/lang/String;)I",
        "Landroid/content/Context;",
        "context",
        "",
        "u",
        "(Landroid/content/Context;)Z",
        "LW9/e;",
        "d",
        "()LW9/e;",
        "s",
        "()Landroid/content/Context;",
        "Landroid/app/Activity;",
        "t",
        "()Landroid/app/Activity;",
        "currentActivity",
        "a",
        "expo-quick-actions_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final d:Lexpo/modules/quickactions/a$a;

.field private static e:Lexpo/modules/quickactions/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lexpo/modules/quickactions/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lexpo/modules/quickactions/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lexpo/modules/quickactions/a;->d:Lexpo/modules/quickactions/a$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LW9/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic n(Lexpo/modules/quickactions/a;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, Lexpo/modules/quickactions/a;->s()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o()Lexpo/modules/quickactions/a;
    .locals 1

    .line 1
    sget-object v0, Lexpo/modules/quickactions/a;->e:Lexpo/modules/quickactions/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic p(Lexpo/modules/quickactions/a;Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lexpo/modules/quickactions/a;->u(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic q(Lexpo/modules/quickactions/a;)V
    .locals 0

    .line 1
    sput-object p0, Lexpo/modules/quickactions/a;->e:Lexpo/modules/quickactions/a;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic r(Lexpo/modules/quickactions/a;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lexpo/modules/quickactions/a;->w(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final s()Landroid/content/Context;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW9/c;->a()LL9/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LL9/c;->y()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, LT9/k;

    .line 13
    .line 14
    invoke-direct {v0}, LT9/k;-><init>()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method private final t()Landroid/app/Activity;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW9/c;->a()LL9/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LL9/c;->a()Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private final u(Landroid/content/Context;)Z
    .locals 2

    .line 1
    const-string v0, "shortcut"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "null cannot be cast to non-null type android.content.pm.ShortcutManager"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, LEa/f;->a(Ljava/lang/Object;)Landroid/content/pm/ShortcutManager;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v1, 0x1a

    .line 19
    .line 20
    if-lt v0, v1, :cond_0

    .line 21
    .line 22
    invoke-static {p1}, LEa/m;->a(Landroid/content/pm/ShortcutManager;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x1

    .line 28
    return p1
.end method

.method private final v(Ljava/lang/String;)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    const-string v3, "asset:"

    .line 8
    .line 9
    invoke-static {p1, v3, v0, v1, v2}, Lvc/q;->N(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x6

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, "substring(...)"

    .line 21
    .line 22
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0, p1}, Lexpo/modules/quickactions/a;->v(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_1
    invoke-direct {p0}, Lexpo/modules/quickactions/a;->s()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-direct {p0}, Lexpo/modules/quickactions/a;->s()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "getResources(...)"

    .line 47
    .line 48
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v2, "drawable"

    .line 52
    .line 53
    invoke-virtual {v1, p1, v2, v0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_2

    .line 58
    .line 59
    const-string v2, "mipmap"

    .line 60
    .line 61
    invoke-virtual {v1, p1, v2, v0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    return p1

    .line 66
    :cond_2
    return v2
.end method

.method private final w(Ljava/util/List;)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x19

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lexpo/modules/quickactions/a;->x(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private final x(Ljava/util/List;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Lexpo/modules/quickactions/a;->s()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "shortcut"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "null cannot be cast to non-null type android.content.pm.ShortcutManager"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LEa/f;->a(Ljava/lang/Object;)Landroid/content/pm/ShortcutManager;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Lexpo/modules/quickactions/ActionObject;

    .line 40
    .line 41
    new-instance v3, Landroid/content/Intent;

    .line 42
    .line 43
    invoke-direct {p0}, Lexpo/modules/quickactions/a;->s()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-direct {p0}, Lexpo/modules/quickactions/a;->t()Landroid/app/Activity;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-static {v5}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-direct {v3, v4, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, LEa/n;->a()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-virtual {v3, v4}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 66
    .line 67
    .line 68
    const-string v4, "shortcut_data"

    .line 69
    .line 70
    invoke-virtual {v2}, Lexpo/modules/quickactions/ActionObject;->toBundle()Landroid/os/Bundle;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v3, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    invoke-static {}, LEa/e;->a()V

    .line 78
    .line 79
    .line 80
    invoke-direct {p0}, Lexpo/modules/quickactions/a;->s()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-virtual {v2}, Lexpo/modules/quickactions/ActionObject;->getId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    invoke-static {v4, v5}, LEa/d;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {v2}, Lexpo/modules/quickactions/ActionObject;->getTitle()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-static {v4, v5}, LEa/g;->a(Landroid/content/pm/ShortcutInfo$Builder;Ljava/lang/CharSequence;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v2}, Lexpo/modules/quickactions/ActionObject;->getTitle()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-static {v4, v5}, LEa/h;->a(Landroid/content/pm/ShortcutInfo$Builder;Ljava/lang/CharSequence;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    const-string v5, "setLongLabel(...)"

    .line 109
    .line 110
    invoke-static {v4, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2}, Lexpo/modules/quickactions/ActionObject;->getIcon()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-direct {p0, v2}, Lexpo/modules/quickactions/a;->v(Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-lez v2, :cond_1

    .line 122
    .line 123
    invoke-direct {p0}, Lexpo/modules/quickactions/a;->s()Landroid/content/Context;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-static {v5, v2}, Landroid/graphics/drawable/Icon;->createWithResource(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-static {v4, v2}, LEa/i;->a(Landroid/content/pm/ShortcutInfo$Builder;Landroid/graphics/drawable/Icon;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 132
    .line 133
    .line 134
    :cond_1
    invoke-static {v4, v3}, LEa/j;->a(Landroid/content/pm/ShortcutInfo$Builder;Landroid/content/Intent;)Landroid/content/pm/ShortcutInfo$Builder;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-static {v2}, LEa/k;->a(Landroid/content/pm/ShortcutInfo$Builder;)Landroid/content/pm/ShortcutInfo;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    if-eqz v2, :cond_0

    .line 143
    .line 144
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_2
    invoke-static {v0, v1}, LEa/l;->a(Landroid/content/pm/ShortcutManager;Ljava/util/List;)Z

    .line 149
    .line 150
    .line 151
    return-void
.end method


# virtual methods
.method public d()LW9/e;
    .locals 9

    .line 1
    const-class v0, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, ".ModuleDefinition"

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v3, "["

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v3, "ExpoModulesCore"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v3, "] "

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Lb3/a;->c(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :try_start_0
    new-instance v1, LW9/d;

    .line 55
    .line 56
    invoke-direct {v1, p0}, LW9/d;-><init>(LW9/c;)V

    .line 57
    .line 58
    .line 59
    const-string v2, "ExpoQuickActions"

    .line 60
    .line 61
    invoke-virtual {v1, v2}, LW9/a;->u(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v2, "setItems"

    .line 65
    .line 66
    const-class v3, LL9/s;

    .line 67
    .line 68
    invoke-static {v0, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    const/4 v4, 0x0

    .line 73
    if-eqz v3, :cond_0

    .line 74
    .line 75
    new-instance v0, LU9/f;

    .line 76
    .line 77
    new-array v3, v4, [Lca/b;

    .line 78
    .line 79
    new-instance v5, Lexpo/modules/quickactions/a$c;

    .line 80
    .line 81
    invoke-direct {v5, p0}, Lexpo/modules/quickactions/a$c;-><init>(Lexpo/modules/quickactions/a;)V

    .line 82
    .line 83
    .line 84
    invoke-direct {v0, v2, v3, v5}, LU9/f;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function2;)V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_1

    .line 88
    .line 89
    :catchall_0
    move-exception v0

    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :cond_0
    invoke-virtual {v1}, LX9/g;->p()Lca/a0;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    sget-object v5, Lca/d;->a:Lca/d;

    .line 97
    .line 98
    new-instance v6, Lkotlin/Pair;

    .line 99
    .line 100
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5}, Lca/d;->a()Ljava/util/Map;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    check-cast v5, Lca/b;

    .line 118
    .line 119
    if-nez v5, :cond_1

    .line 120
    .line 121
    sget-object v5, Lexpo/modules/quickactions/a$d;->q:Lexpo/modules/quickactions/a$d;

    .line 122
    .line 123
    new-instance v6, Lca/b;

    .line 124
    .line 125
    new-instance v7, Lca/P;

    .line 126
    .line 127
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-direct {v7, v0, v4, v5}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 132
    .line 133
    .line 134
    invoke-direct {v6, v7, v3}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 135
    .line 136
    .line 137
    move-object v5, v6

    .line 138
    :cond_1
    filled-new-array {v5}, [Lca/b;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    new-instance v3, Lexpo/modules/quickactions/a$e;

    .line 143
    .line 144
    invoke-direct {v3, p0}, Lexpo/modules/quickactions/a$e;-><init>(Lexpo/modules/quickactions/a;)V

    .line 145
    .line 146
    .line 147
    const-class v5, LMa/D;

    .line 148
    .line 149
    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 150
    .line 151
    invoke-static {v5, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    if-eqz v6, :cond_2

    .line 156
    .line 157
    new-instance v5, LU9/l;

    .line 158
    .line 159
    invoke-direct {v5, v2, v0, v3}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 160
    .line 161
    .line 162
    :goto_0
    move-object v0, v5

    .line 163
    goto :goto_1

    .line 164
    :cond_2
    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 165
    .line 166
    invoke-static {v5, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    if-eqz v6, :cond_3

    .line 171
    .line 172
    new-instance v5, LU9/h;

    .line 173
    .line 174
    invoke-direct {v5, v2, v0, v3}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 175
    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_3
    sget-object v6, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 179
    .line 180
    invoke-static {v5, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v6

    .line 184
    if-eqz v6, :cond_4

    .line 185
    .line 186
    new-instance v5, LU9/i;

    .line 187
    .line 188
    invoke-direct {v5, v2, v0, v3}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 189
    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_4
    sget-object v6, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 193
    .line 194
    invoke-static {v5, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v6

    .line 198
    if-eqz v6, :cond_5

    .line 199
    .line 200
    new-instance v5, LU9/j;

    .line 201
    .line 202
    invoke-direct {v5, v2, v0, v3}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 203
    .line 204
    .line 205
    goto :goto_0

    .line 206
    :cond_5
    const-class v6, Ljava/lang/String;

    .line 207
    .line 208
    invoke-static {v5, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    if-eqz v5, :cond_6

    .line 213
    .line 214
    new-instance v5, LU9/n;

    .line 215
    .line 216
    invoke-direct {v5, v2, v0, v3}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 217
    .line 218
    .line 219
    goto :goto_0

    .line 220
    :cond_6
    new-instance v5, LU9/s;

    .line 221
    .line 222
    invoke-direct {v5, v2, v0, v3}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 223
    .line 224
    .line 225
    goto :goto_0

    .line 226
    :goto_1
    invoke-virtual {v1}, LX9/g;->n()Ljava/util/Map;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    invoke-interface {v3, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    sget-object v0, Lexpo/modules/quickactions/a$b;->q:Lexpo/modules/quickactions/a$b;

    .line 234
    .line 235
    invoke-virtual {v1, v0}, LX9/g;->d(Lab/a;)V

    .line 236
    .line 237
    .line 238
    const-string v0, "isSupported"

    .line 239
    .line 240
    new-array v2, v4, [Lca/b;

    .line 241
    .line 242
    new-instance v3, Lexpo/modules/quickactions/a$f;

    .line 243
    .line 244
    invoke-direct {v3, p0}, Lexpo/modules/quickactions/a$f;-><init>(Lexpo/modules/quickactions/a;)V

    .line 245
    .line 246
    .line 247
    new-instance v4, LU9/s;

    .line 248
    .line 249
    invoke-direct {v4, v0, v2, v3}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v1}, LX9/g;->n()Ljava/util/Map;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-interface {v2, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v1}, LW9/a;->y()Ljava/util/Map;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    sget-object v2, LS9/f;->v:LS9/f;

    .line 264
    .line 265
    new-instance v3, LS9/d;

    .line 266
    .line 267
    new-instance v4, Lexpo/modules/quickactions/a$i;

    .line 268
    .line 269
    invoke-direct {v4}, Lexpo/modules/quickactions/a$i;-><init>()V

    .line 270
    .line 271
    .line 272
    invoke-direct {v3, v2, v4}, LS9/d;-><init>(LS9/f;Lkotlin/jvm/functions/Function1;)V

    .line 273
    .line 274
    .line 275
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v1}, LW9/a;->y()Ljava/util/Map;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    sget-object v2, LS9/f;->q:LS9/f;

    .line 283
    .line 284
    new-instance v3, LS9/a;

    .line 285
    .line 286
    new-instance v4, Lexpo/modules/quickactions/a$g;

    .line 287
    .line 288
    invoke-direct {v4, p0}, Lexpo/modules/quickactions/a$g;-><init>(Lexpo/modules/quickactions/a;)V

    .line 289
    .line 290
    .line 291
    invoke-direct {v3, v2, v4}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 292
    .line 293
    .line 294
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v1}, LW9/a;->y()Ljava/util/Map;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    sget-object v2, LS9/f;->r:LS9/f;

    .line 302
    .line 303
    new-instance v3, LS9/a;

    .line 304
    .line 305
    new-instance v4, Lexpo/modules/quickactions/a$h;

    .line 306
    .line 307
    invoke-direct {v4}, Lexpo/modules/quickactions/a$h;-><init>()V

    .line 308
    .line 309
    .line 310
    invoke-direct {v3, v2, v4}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 311
    .line 312
    .line 313
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    const-string v0, "onQuickAction"

    .line 317
    .line 318
    filled-new-array {v0}, [Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    invoke-virtual {v1, v0}, LX9/g;->g([Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v1}, LW9/a;->w()LW9/e;

    .line 326
    .line 327
    .line 328
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 329
    invoke-static {}, Lb3/a;->f()V

    .line 330
    .line 331
    .line 332
    return-object v0

    .line 333
    :goto_2
    invoke-static {}, Lb3/a;->f()V

    .line 334
    .line 335
    .line 336
    throw v0
.end method
