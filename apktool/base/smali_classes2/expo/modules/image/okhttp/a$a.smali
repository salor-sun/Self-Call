.class public final Lexpo/modules/image/okhttp/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ3/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/image/okhttp/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:LHc/z;


# direct methods
.method public constructor <init>(LHc/z;)V
    .locals 1

    .line 1
    const-string v0, "commonClient"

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
    iput-object p1, p0, Lexpo/modules/image/okhttp/a$a;->a:LHc/z;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public c(LJ3/r;)LJ3/n;
    .locals 1

    .line 1
    const-string v0, "multiFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lexpo/modules/image/okhttp/a;

    .line 7
    .line 8
    iget-object v0, p0, Lexpo/modules/image/okhttp/a$a;->a:LHc/z;

    .line 9
    .line 10
    invoke-direct {p1, v0}, Lexpo/modules/image/okhttp/a;-><init>(LHc/z;)V

    .line 11
    .line 12
    .line 13
    return-object p1
.end method

.method public e()V
    .locals 0

    .line 1
    return-void
.end method
