.class final LIb/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lsb/c;


# static fields
.field public static final a:LIb/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LIb/e;

    .line 2
    .line 3
    invoke-direct {v0}, LIb/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LIb/e;->a:LIb/e;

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

.method private final b()Ljava/lang/Void;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v1, "No methods should be called on this descriptor. Only its presence matters"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 1

    .line 1
    invoke-direct {p0}, LIb/e;->b()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance v0, LMa/g;

    .line 5
    .line 6
    invoke-direct {v0}, LMa/g;-><init>()V

    .line 7
    .line 8
    .line 9
    throw v0
.end method

.method public f()LQb/c;
    .locals 1

    .line 1
    invoke-static {p0}, Lsb/c$a;->a(Lsb/c;)LQb/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getType()Lic/S;
    .locals 1

    .line 1
    invoke-direct {p0}, LIb/e;->b()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance v0, LMa/g;

    .line 5
    .line 6
    invoke-direct {v0}, LMa/g;-><init>()V

    .line 7
    .line 8
    .line 9
    throw v0
.end method

.method public m()Lrb/h0;
    .locals 1

    .line 1
    invoke-direct {p0}, LIb/e;->b()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance v0, LMa/g;

    .line 5
    .line 6
    invoke-direct {v0}, LMa/g;-><init>()V

    .line 7
    .line 8
    .line 9
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[EnhancedType]"

    .line 2
    .line 3
    return-object v0
.end method
