.class public final Ljc/r;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljc/r;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljc/r;

    .line 2
    .line 3
    invoke-direct {v0}, Ljc/r;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ljc/r;->a:Ljc/r;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lic/M0;)Z
    .locals 7

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lic/c;->a:Lic/c;

    .line 7
    .line 8
    sget-object v1, Ljc/s;->a:Ljc/s;

    .line 9
    .line 10
    const/4 v5, 0x4

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x1

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-static/range {v1 .. v6}, Lmc/n;->a(Lmc/o;ZZZILjava/lang/Object;)Lic/u0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {p1}, Lic/L;->c(Lic/S;)Lic/d0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v2, Lic/u0$c$b;->a:Lic/u0$c$b;

    .line 24
    .line 25
    invoke-virtual {v0, v1, p1, v2}, Lic/c;->a(Lic/u0;Lmc/j;Lic/u0$c;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method
