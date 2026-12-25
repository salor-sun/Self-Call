.class public interface abstract LU1/E;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LU1/E;

.field public static final b:LU1/E;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LU1/C;

    .line 2
    .line 3
    invoke-direct {v0}, LU1/C;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LU1/E;->a:LU1/E;

    .line 7
    .line 8
    new-instance v0, LU1/D;

    .line 9
    .line 10
    invoke-direct {v0}, LU1/D;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LU1/E;->b:LU1/E;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;ZZ)Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, LU1/E;->a:LU1/E;

    .line 2
    .line 3
    invoke-interface {v0, p0, p1, p2}, LU1/E;->b(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, LU1/N;->o(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public abstract b(Ljava/lang/String;ZZ)Ljava/util/List;
.end method
