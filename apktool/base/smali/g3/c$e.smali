.class public final Lg3/c$e;
.super LWc/p;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg3/c;-><init>(LWc/o;LWc/Q;Lxc/J;JII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# direct methods
.method constructor <init>(LWc/o;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LWc/p;-><init>(LWc/o;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public p(LWc/Q;Z)LWc/Y;
    .locals 1

    .line 1
    invoke-virtual {p1}, LWc/Q;->m()LWc/Q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, v0}, LWc/o;->d(LWc/Q;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-super {p0, p1, p2}, LWc/p;->p(LWc/Q;Z)LWc/Y;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
