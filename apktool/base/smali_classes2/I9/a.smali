.class public interface abstract LI9/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static varargs g(LI9/a;Lb9/d;[Ljava/lang/String;)V
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, "E_NO_PERMISSIONS"

    .line 4
    .line 5
    const-string p2, "Permissions module is null. Are you sure all the installed Expo modules are properly linked?"

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, Lb9/d;->reject(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1, p2}, LI9/a;->h(Lb9/d;[Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static varargs i(LI9/a;LL9/s;[Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, LI9/a$b;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LI9/a$b;-><init>(LL9/s;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0, p2}, LI9/a;->k(LI9/a;Lb9/d;[Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static varargs j(LI9/a;LL9/s;[Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, LI9/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LI9/a$a;-><init>(LL9/s;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0, p2}, LI9/a;->g(LI9/a;Lb9/d;[Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static varargs k(LI9/a;Lb9/d;[Ljava/lang/String;)V
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, "E_NO_PERMISSIONS"

    .line 4
    .line 5
    const-string p2, "Permissions module is null. Are you sure all the installed Expo modules are properly linked?"

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, Lb9/d;->reject(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1, p2}, LI9/a;->b(Lb9/d;[Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public varargs abstract a([Ljava/lang/String;)Z
.end method

.method public varargs abstract b(Lb9/d;[Ljava/lang/String;)V
.end method

.method public abstract f(Ljava/lang/String;)Z
.end method

.method public varargs abstract h(Lb9/d;[Ljava/lang/String;)V
.end method
