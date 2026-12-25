.class public final Lexpo/modules/quickactions/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le9/i;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "activityContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Le9/i;->a(Landroid/app/Activity;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v0, 0x19

    .line 7
    .line 8
    if-lt p2, v0, :cond_1

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    const-string v0, "shortcut"

    .line 19
    .line 20
    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const-string v0, "null cannot be cast to non-null type android.content.pm.ShortcutManager"

    .line 25
    .line 26
    invoke-static {p2, v0}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p2}, LEa/f;->a(Ljava/lang/Object;)Landroid/content/pm/ShortcutManager;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    sget-object v0, LEa/p;->a:LEa/p;

    .line 34
    .line 35
    invoke-static {p2}, LEa/o;->a(Landroid/content/pm/ShortcutManager;)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {v0, p2}, LEa/p;->d(Ljava/lang/Number;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    sget-object p2, LEa/p;->a:LEa/p;

    .line 55
    .line 56
    sget-object v0, Lexpo/modules/quickactions/a;->d:Lexpo/modules/quickactions/a$a;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Lexpo/modules/quickactions/a$a;->a(Landroid/content/Intent;)Lexpo/modules/quickactions/ActionObject;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p2, p1}, LEa/p;->c(Lexpo/modules/quickactions/ActionObject;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method
