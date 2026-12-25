.class public final Lr7/d;
.super Ln7/e;
.source "SourceFile"

# interfaces
.implements Lp7/s;


# static fields
.field private static final k:Ln7/a$g;

.field private static final l:Ln7/a$a;

.field private static final m:Ln7/a;

.field public static final synthetic n:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ln7/a$g;

    .line 2
    .line 3
    invoke-direct {v0}, Ln7/a$g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr7/d;->k:Ln7/a$g;

    .line 7
    .line 8
    new-instance v1, Lr7/c;

    .line 9
    .line 10
    invoke-direct {v1}, Lr7/c;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lr7/d;->l:Ln7/a$a;

    .line 14
    .line 15
    new-instance v2, Ln7/a;

    .line 16
    .line 17
    const-string v3, "ClientTelemetry.API"

    .line 18
    .line 19
    invoke-direct {v2, v3, v1, v0}, Ln7/a;-><init>(Ljava/lang/String;Ln7/a$a;Ln7/a$g;)V

    .line 20
    .line 21
    .line 22
    sput-object v2, Lr7/d;->m:Ln7/a;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lp7/t;)V
    .locals 2

    .line 1
    sget-object v0, Lr7/d;->m:Ln7/a;

    .line 2
    .line 3
    sget-object v1, Ln7/e$a;->c:Ln7/e$a;

    .line 4
    .line 5
    invoke-direct {p0, p1, v0, p2, v1}, Ln7/e;-><init>(Landroid/content/Context;Ln7/a;Ln7/a$d;Ln7/e$a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lp7/q;)LA7/f;
    .locals 2

    .line 1
    invoke-static {}, Lo7/n;->a()Lo7/n$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lv7/d;->a:Lm7/c;

    .line 6
    .line 7
    filled-new-array {v1}, [Lm7/c;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Lo7/n$a;->d([Lm7/c;)Lo7/n$a;

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lo7/n$a;->c(Z)Lo7/n$a;

    .line 16
    .line 17
    .line 18
    new-instance v1, Lr7/b;

    .line 19
    .line 20
    invoke-direct {v1, p1}, Lr7/b;-><init>(Lp7/q;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lo7/n$a;->b(Lo7/l;)Lo7/n$a;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lo7/n$a;->a()Lo7/n;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1}, Ln7/e;->c(Lo7/n;)LA7/f;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
