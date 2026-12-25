.class public final LBa/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL9/s;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBa/a$a;
    }
.end annotation


# static fields
.field public static final d:LBa/a$a;


# instance fields
.field private final a:Ljava/util/List;

.field private final b:LL9/s;

.field private final c:Ljava/lang/ref/WeakReference;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LBa/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LBa/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LBa/a;->d:LBa/a$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/util/List;LL9/s;Ljava/lang/ref/WeakReference;)V
    .locals 1

    .line 1
    const-string v0, "granularPermissions"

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
    const-string v0, "contextHolder"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LBa/a;->a:Ljava/util/List;

    .line 20
    .line 21
    iput-object p2, p0, LBa/a;->b:LL9/s;

    .line 22
    .line 23
    iput-object p3, p0, LBa/a;->c:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    return-void
.end method

.method private final i(Landroid/os/Bundle;Ljava/util/List;)Landroid/os/Bundle;
    .locals 7

    .line 1
    iget-object v0, p0, LBa/a;->c:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    const-string v1, "granted"

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    .line 20
    const/16 v4, 0x22

    .line 21
    .line 22
    const-string v5, "accessPrivileges"

    .line 23
    .line 24
    if-ge v3, v4, :cond_2

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    sget-object p2, LDa/a;->r:LDa/a;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sget-object p2, LDa/a;->t:LDa/a;

    .line 32
    .line 33
    :goto_0
    invoke-virtual {p2}, LDa/a;->f()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p1, v5, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_2
    if-eqz v2, :cond_3

    .line 42
    .line 43
    sget-object p2, LDa/a;->r:LDa/a;

    .line 44
    .line 45
    invoke-virtual {p2}, LDa/a;->f()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p1, v5, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-object p1

    .line 53
    :cond_3
    sget-object v2, Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;->AUDIO:Lexpo/modules/medialibrary/next/permissions/enums/GranularPermission;

    .line 54
    .line 55
    invoke-interface {p2, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    const-string v2, "android.permission.READ_MEDIA_AUDIO"

    .line 60
    .line 61
    invoke-static {v0, v2}, LV0/b;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    const/4 v3, 0x0

    .line 66
    const/4 v4, 0x1

    .line 67
    if-nez v2, :cond_4

    .line 68
    .line 69
    move v2, v4

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    move v2, v3

    .line 72
    :goto_1
    const-string v6, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"

    .line 73
    .line 74
    invoke-static {v0, v6}, LV0/b;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_5

    .line 79
    .line 80
    move v3, v4

    .line 81
    :cond_5
    if-eqz p2, :cond_6

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    :cond_6
    if-eqz v3, :cond_7

    .line 86
    .line 87
    invoke-virtual {p1, v1, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 88
    .line 89
    .line 90
    const-string p2, "canAskAgain"

    .line 91
    .line 92
    invoke-virtual {p1, p2, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 93
    .line 94
    .line 95
    sget-object p2, LI9/d;->r:LI9/d;

    .line 96
    .line 97
    invoke-virtual {p2}, LI9/d;->f()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    const-string v0, "status"

    .line 102
    .line 103
    invoke-virtual {p1, v0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    sget-object p2, LDa/a;->s:LDa/a;

    .line 107
    .line 108
    invoke-virtual {p2}, LDa/a;->f()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p1, v5, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    return-object p1

    .line 116
    :cond_7
    sget-object p2, LDa/a;->t:LDa/a;

    .line 117
    .line 118
    invoke-virtual {p2}, LDa/a;->f()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    invoke-virtual {p1, v5, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    return-object p1
.end method


# virtual methods
.method public a(Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LL9/s$a;->i(LL9/s;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b()V
    .locals 0

    .line 1
    invoke-static {p0}, LL9/s$a;->b(LL9/s;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c(I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LL9/s$a;->e(LL9/s;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d(D)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LL9/s$a;->c(LL9/s;D)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e(F)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LL9/s$a;->d(LL9/s;F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public f(Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LL9/s$a;->h(LL9/s;Ljava/util/Map;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public g(Ljava/util/Collection;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LL9/s$a;->g(LL9/s;Ljava/util/Collection;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public h(Lexpo/modules/kotlin/exception/CodedException;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LL9/s$a;->a(LL9/s;Lexpo/modules/kotlin/exception/CodedException;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "code"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LBa/a;->b:LL9/s;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public resolve(Ljava/lang/Object;)V
    .locals 2

    .line 2
    instance-of v0, p1, Landroid/os/Bundle;

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, LBa/a;->b:LL9/s;

    invoke-interface {v0, p1}, LL9/s;->resolve(Ljava/lang/Object;)V

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LBa/a;->b:LL9/s;

    check-cast p1, Landroid/os/Bundle;

    iget-object v1, p0, LBa/a;->a:Ljava/util/List;

    invoke-direct {p0, p1, v1}, LBa/a;->i(Landroid/os/Bundle;Ljava/util/List;)Landroid/os/Bundle;

    move-result-object p1

    invoke-interface {v0, p1}, LL9/s;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public resolve(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LL9/s$a;->f(LL9/s;Ljava/lang/String;)V

    return-void
.end method
