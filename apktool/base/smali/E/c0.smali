.class public abstract LE/c0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LG/W0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LE/c0$a;->r:LE/c0$a;

    .line 2
    .line 3
    invoke-static {v0}, LG/H;->j(Lab/a;)LG/W0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LE/c0;->a:LG/W0;

    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic a(Ly0/R0;LB0/h;)Ly0/R0;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LE/c0;->c(Ly0/R0;LB0/h;)Ly0/R0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b()LG/W0;
    .locals 1

    .line 1
    sget-object v0, LE/c0;->a:LG/W0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final c(Ly0/R0;LB0/h;)Ly0/R0;
    .locals 27

    .line 1
    invoke-virtual/range {p0 .. p0}, Ly0/R0;->j()LB0/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const v25, 0x3ffdf

    .line 9
    .line 10
    .line 11
    const/16 v26, 0x0

    .line 12
    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    const-wide/16 v4, 0x0

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v8, 0x0

    .line 20
    const/4 v10, 0x0

    .line 21
    const-wide/16 v11, 0x0

    .line 22
    .line 23
    const/4 v13, 0x0

    .line 24
    const/4 v14, 0x0

    .line 25
    const/4 v15, 0x0

    .line 26
    const-wide/16 v16, 0x0

    .line 27
    .line 28
    const/16 v18, 0x0

    .line 29
    .line 30
    const/16 v19, 0x0

    .line 31
    .line 32
    const/16 v20, 0x0

    .line 33
    .line 34
    const/16 v21, 0x0

    .line 35
    .line 36
    const-wide/16 v22, 0x0

    .line 37
    .line 38
    const/16 v24, 0x0

    .line 39
    .line 40
    move-object/from16 v1, p0

    .line 41
    .line 42
    move-object/from16 v9, p1

    .line 43
    .line 44
    invoke-static/range {v1 .. v26}, Ly0/R0;->c(Ly0/R0;JJLB0/r;LB0/p;LB0/q;LB0/h;Ljava/lang/String;JLI0/a;LI0/p;LE0/e;JLI0/j;La0/w0;LI0/i;LI0/k;JLI0/q;ILjava/lang/Object;)Ly0/R0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method
