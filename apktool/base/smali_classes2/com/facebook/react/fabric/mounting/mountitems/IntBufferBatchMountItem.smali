.class public final Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/fabric/mounting/mountitems/BatchMountItem;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u000b\u0008\u0001\u0018\u0000 #2\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001fR\u001c\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010 R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u001eR\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010\u001e\u00a8\u0006$"
    }
    d2 = {
        "Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;",
        "Lcom/facebook/react/fabric/mounting/mountitems/BatchMountItem;",
        "",
        "surfaceId",
        "",
        "intBuffer",
        "",
        "",
        "objBuffer",
        "commitNumber",
        "<init>",
        "(I[I[Ljava/lang/Object;I)V",
        "",
        "reason",
        "LMa/D;",
        "beginMarkers",
        "(Ljava/lang/String;)V",
        "endMarkers",
        "()V",
        "Lcom/facebook/react/fabric/mounting/MountingManager;",
        "mountingManager",
        "execute",
        "(Lcom/facebook/react/fabric/mounting/MountingManager;)V",
        "getSurfaceId",
        "()I",
        "",
        "isBatchEmpty",
        "()Z",
        "toString",
        "()Ljava/lang/String;",
        "I",
        "[I",
        "[Ljava/lang/Object;",
        "intBufferLen",
        "objBufferLen",
        "Companion",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;

.field public static final INSTRUCTION_CREATE:I = 0x2

.field public static final INSTRUCTION_DELETE:I = 0x4

.field public static final INSTRUCTION_FLAG_MULTIPLE:I = 0x1

.field public static final INSTRUCTION_INSERT:I = 0x8

.field public static final INSTRUCTION_REMOVE:I = 0x10

.field public static final INSTRUCTION_UPDATE_EVENT_EMITTER:I = 0x100

.field public static final INSTRUCTION_UPDATE_LAYOUT:I = 0x80

.field public static final INSTRUCTION_UPDATE_OVERFLOW_INSET:I = 0x400

.field public static final INSTRUCTION_UPDATE_PADDING:I = 0x200

.field public static final INSTRUCTION_UPDATE_PROPS:I = 0x20

.field public static final INSTRUCTION_UPDATE_STATE:I = 0x40

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final commitNumber:I

.field private final intBuffer:[I

.field private final intBufferLen:I

.field private final objBuffer:[Ljava/lang/Object;

.field private final objBufferLen:I

.field private final surfaceId:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->Companion:Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;

    .line 8
    .line 9
    const-class v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "getSimpleName(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(I[I[Ljava/lang/Object;I)V
    .locals 1

    .line 1
    const-string v0, "intBuffer"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "objBuffer"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput p1, p0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->surfaceId:I

    .line 15
    .line 16
    iput-object p2, p0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 17
    .line 18
    iput-object p3, p0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBuffer:[Ljava/lang/Object;

    .line 19
    .line 20
    iput p4, p0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->commitNumber:I

    .line 21
    .line 22
    array-length p1, p2

    .line 23
    iput p1, p0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBufferLen:I

    .line 24
    .line 25
    array-length p1, p3

    .line 26
    iput p1, p0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBufferLen:I

    .line 27
    .line 28
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private final beginMarkers(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "IntBufferBatchMountItem::"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    invoke-static {v0, v1, p1}, LE6/a;->c(JLjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget p1, p0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->commitNumber:I

    .line 24
    .line 25
    if-lez p1, :cond_0

    .line 26
    .line 27
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->FABRIC_BATCH_EXECUTION_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-static {v0, v1, p1}, Lcom/facebook/react/bridge/ReactMarker;->logFabricMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method private final endMarkers()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->commitNumber:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/facebook/react/bridge/ReactMarkerConstants;->FABRIC_BATCH_EXECUTION_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v1, v2, v0}, Lcom/facebook/react/bridge/ReactMarker;->logFabricMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1}, LE6/a;->i(J)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public execute(Lcom/facebook/react/fabric/mounting/MountingManager;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "mountingManager"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v2, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->surfaceId:I

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Lcom/facebook/react/fabric/mounting/MountingManager;->getSurfaceManager(I)Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    sget-object v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->TAG:Ljava/lang/String;

    .line 19
    .line 20
    iget v2, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->surfaceId:I

    .line 21
    .line 22
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, "Skipping batch of MountItems; no SurfaceMountingManager found for [%d]."

    .line 31
    .line 32
    invoke-static {v1, v3, v2}, Lk4/a;->o(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    invoke-virtual {v3}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->isStopped()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    sget-object v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->TAG:Ljava/lang/String;

    .line 43
    .line 44
    iget v2, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->surfaceId:I

    .line 45
    .line 46
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const-string v3, "Skipping batch of MountItems; was stopped [%d]."

    .line 55
    .line 56
    invoke-static {v1, v3, v2}, Lk4/a;->o(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    invoke-static {}, LQ5/b;->i()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    sget-object v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->TAG:Ljava/lang/String;

    .line 67
    .line 68
    iget v2, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->surfaceId:I

    .line 69
    .line 70
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    const-string v4, "Executing IntBufferBatchMountItem on surface [%d]"

    .line 75
    .line 76
    invoke-static {v1, v4, v2}, Lk4/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    const-string v1, "mountViews"

    .line 80
    .line 81
    invoke-direct {v0, v1}, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->beginMarkers(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const/4 v1, 0x0

    .line 85
    move v2, v1

    .line 86
    move v4, v2

    .line 87
    :goto_0
    iget v5, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBufferLen:I

    .line 88
    .line 89
    if-ge v2, v5, :cond_12

    .line 90
    .line 91
    iget-object v5, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 92
    .line 93
    add-int/lit8 v6, v2, 0x1

    .line 94
    .line 95
    aget v7, v5, v2

    .line 96
    .line 97
    and-int/lit8 v12, v7, -0x2

    .line 98
    .line 99
    const/4 v13, 0x1

    .line 100
    and-int/2addr v7, v13

    .line 101
    if-eqz v7, :cond_3

    .line 102
    .line 103
    add-int/lit8 v2, v2, 0x2

    .line 104
    .line 105
    aget v5, v5, v6

    .line 106
    .line 107
    move v6, v2

    .line 108
    move v2, v5

    .line 109
    goto :goto_1

    .line 110
    :cond_3
    move v2, v13

    .line 111
    :goto_1
    const-string v5, "numInstructions"

    .line 112
    .line 113
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    filled-new-array {v5, v7}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    sget-object v7, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->Companion:Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;

    .line 122
    .line 123
    invoke-static {v7, v12}, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;->access$nameForInstructionString(Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    new-instance v8, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v9, "IntBufferBatchMountItem::mountInstructions::"

    .line 133
    .line 134
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    const-wide/16 v14, 0x0

    .line 145
    .line 146
    const/4 v9, 0x2

    .line 147
    invoke-static {v14, v15, v7, v5, v9}, LE6/a;->d(JLjava/lang/String;[Ljava/lang/String;I)V

    .line 148
    .line 149
    .line 150
    move v10, v1

    .line 151
    move/from16 v16, v4

    .line 152
    .line 153
    :goto_2
    if-ge v10, v2, :cond_11

    .line 154
    .line 155
    if-eq v12, v9, :cond_e

    .line 156
    .line 157
    const/4 v4, 0x4

    .line 158
    if-eq v12, v4, :cond_d

    .line 159
    .line 160
    const/16 v4, 0x8

    .line 161
    .line 162
    if-eq v12, v4, :cond_c

    .line 163
    .line 164
    const/16 v4, 0x10

    .line 165
    .line 166
    if-eq v12, v4, :cond_b

    .line 167
    .line 168
    const/16 v4, 0x20

    .line 169
    .line 170
    if-eq v12, v4, :cond_a

    .line 171
    .line 172
    const/16 v4, 0x40

    .line 173
    .line 174
    if-eq v12, v4, :cond_9

    .line 175
    .line 176
    const/16 v4, 0x80

    .line 177
    .line 178
    if-eq v12, v4, :cond_8

    .line 179
    .line 180
    const/16 v4, 0x100

    .line 181
    .line 182
    if-eq v12, v4, :cond_6

    .line 183
    .line 184
    const/16 v4, 0x200

    .line 185
    .line 186
    if-eq v12, v4, :cond_5

    .line 187
    .line 188
    const/16 v4, 0x400

    .line 189
    .line 190
    if-ne v12, v4, :cond_4

    .line 191
    .line 192
    iget-object v4, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 193
    .line 194
    add-int/lit8 v5, v6, 0x1

    .line 195
    .line 196
    move-object v7, v4

    .line 197
    aget v4, v7, v6

    .line 198
    .line 199
    add-int/lit8 v8, v6, 0x2

    .line 200
    .line 201
    aget v5, v7, v5

    .line 202
    .line 203
    add-int/lit8 v11, v6, 0x3

    .line 204
    .line 205
    aget v8, v7, v8

    .line 206
    .line 207
    add-int/lit8 v17, v6, 0x4

    .line 208
    .line 209
    aget v11, v7, v11

    .line 210
    .line 211
    add-int/lit8 v18, v6, 0x5

    .line 212
    .line 213
    aget v6, v7, v17

    .line 214
    .line 215
    move v7, v8

    .line 216
    move v8, v6

    .line 217
    move v6, v7

    .line 218
    move v7, v11

    .line 219
    invoke-virtual/range {v3 .. v8}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->updateOverflowInset(IIIII)V

    .line 220
    .line 221
    .line 222
    :goto_3
    move/from16 v17, v10

    .line 223
    .line 224
    move/from16 v6, v18

    .line 225
    .line 226
    move/from16 v18, v9

    .line 227
    .line 228
    goto/16 :goto_8

    .line 229
    .line 230
    :cond_4
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 231
    .line 232
    new-instance v2, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 235
    .line 236
    .line 237
    const-string v3, "Invalid type argument to IntBufferBatchMountItem: "

    .line 238
    .line 239
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    const-string v3, " at index: "

    .line 246
    .line 247
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    throw v1

    .line 261
    :cond_5
    iget-object v4, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 262
    .line 263
    add-int/lit8 v5, v6, 0x1

    .line 264
    .line 265
    move-object v7, v4

    .line 266
    aget v4, v7, v6

    .line 267
    .line 268
    add-int/lit8 v8, v6, 0x2

    .line 269
    .line 270
    aget v5, v7, v5

    .line 271
    .line 272
    add-int/lit8 v11, v6, 0x3

    .line 273
    .line 274
    aget v8, v7, v8

    .line 275
    .line 276
    add-int/lit8 v17, v6, 0x4

    .line 277
    .line 278
    aget v11, v7, v11

    .line 279
    .line 280
    add-int/lit8 v18, v6, 0x5

    .line 281
    .line 282
    aget v6, v7, v17

    .line 283
    .line 284
    move v7, v8

    .line 285
    move v8, v6

    .line 286
    move v6, v7

    .line 287
    move v7, v11

    .line 288
    invoke-virtual/range {v3 .. v8}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->updatePadding(IIIII)V

    .line 289
    .line 290
    .line 291
    goto :goto_3

    .line 292
    :cond_6
    iget-object v4, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBuffer:[Ljava/lang/Object;

    .line 293
    .line 294
    add-int/lit8 v5, v16, 0x1

    .line 295
    .line 296
    aget-object v4, v4, v16

    .line 297
    .line 298
    check-cast v4, Lcom/facebook/react/fabric/events/EventEmitterWrapper;

    .line 299
    .line 300
    if-eqz v4, :cond_7

    .line 301
    .line 302
    iget-object v7, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 303
    .line 304
    add-int/lit8 v8, v6, 0x1

    .line 305
    .line 306
    aget v6, v7, v6

    .line 307
    .line 308
    invoke-virtual {v3, v6, v4}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->updateEventEmitter(ILcom/facebook/react/fabric/events/EventEmitterWrapper;)V

    .line 309
    .line 310
    .line 311
    move/from16 v16, v5

    .line 312
    .line 313
    move v6, v8

    .line 314
    :goto_4
    move/from16 v18, v9

    .line 315
    .line 316
    move/from16 v17, v10

    .line 317
    .line 318
    goto/16 :goto_8

    .line 319
    .line 320
    :cond_7
    move/from16 v16, v5

    .line 321
    .line 322
    goto :goto_4

    .line 323
    :cond_8
    iget-object v4, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 324
    .line 325
    add-int/lit8 v5, v6, 0x1

    .line 326
    .line 327
    move-object v7, v4

    .line 328
    aget v4, v7, v6

    .line 329
    .line 330
    add-int/lit8 v8, v6, 0x2

    .line 331
    .line 332
    aget v5, v7, v5

    .line 333
    .line 334
    add-int/lit8 v11, v6, 0x3

    .line 335
    .line 336
    aget v8, v7, v8

    .line 337
    .line 338
    add-int/lit8 v17, v6, 0x4

    .line 339
    .line 340
    aget v11, v7, v11

    .line 341
    .line 342
    add-int/lit8 v18, v6, 0x5

    .line 343
    .line 344
    aget v17, v7, v17

    .line 345
    .line 346
    add-int/lit8 v19, v6, 0x6

    .line 347
    .line 348
    aget v18, v7, v18

    .line 349
    .line 350
    add-int/lit8 v20, v6, 0x7

    .line 351
    .line 352
    aget v19, v7, v19

    .line 353
    .line 354
    add-int/lit8 v21, v6, 0x8

    .line 355
    .line 356
    aget v6, v7, v20

    .line 357
    .line 358
    move/from16 v7, v18

    .line 359
    .line 360
    move/from16 v18, v9

    .line 361
    .line 362
    move v9, v7

    .line 363
    move v7, v11

    .line 364
    move v11, v6

    .line 365
    move v6, v8

    .line 366
    move/from16 v8, v17

    .line 367
    .line 368
    move/from16 v17, v10

    .line 369
    .line 370
    move/from16 v10, v19

    .line 371
    .line 372
    invoke-virtual/range {v3 .. v11}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->updateLayout(IIIIIIII)V

    .line 373
    .line 374
    .line 375
    move/from16 v6, v21

    .line 376
    .line 377
    goto/16 :goto_8

    .line 378
    .line 379
    :cond_9
    move/from16 v18, v9

    .line 380
    .line 381
    move/from16 v17, v10

    .line 382
    .line 383
    iget-object v4, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 384
    .line 385
    add-int/lit8 v5, v6, 0x1

    .line 386
    .line 387
    aget v4, v4, v6

    .line 388
    .line 389
    iget-object v6, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBuffer:[Ljava/lang/Object;

    .line 390
    .line 391
    add-int/lit8 v7, v16, 0x1

    .line 392
    .line 393
    aget-object v6, v6, v16

    .line 394
    .line 395
    check-cast v6, Lcom/facebook/react/uimanager/l0;

    .line 396
    .line 397
    invoke-virtual {v3, v4, v6}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->updateState(ILcom/facebook/react/uimanager/l0;)V

    .line 398
    .line 399
    .line 400
    :goto_5
    move v6, v5

    .line 401
    move/from16 v16, v7

    .line 402
    .line 403
    goto/16 :goto_8

    .line 404
    .line 405
    :cond_a
    move/from16 v18, v9

    .line 406
    .line 407
    move/from16 v17, v10

    .line 408
    .line 409
    iget-object v4, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 410
    .line 411
    add-int/lit8 v5, v6, 0x1

    .line 412
    .line 413
    aget v4, v4, v6

    .line 414
    .line 415
    iget-object v6, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBuffer:[Ljava/lang/Object;

    .line 416
    .line 417
    add-int/lit8 v7, v16, 0x1

    .line 418
    .line 419
    aget-object v6, v6, v16

    .line 420
    .line 421
    check-cast v6, Lcom/facebook/react/bridge/ReadableMap;

    .line 422
    .line 423
    invoke-virtual {v3, v4, v6}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->updateProps(ILcom/facebook/react/bridge/ReadableMap;)V

    .line 424
    .line 425
    .line 426
    goto :goto_5

    .line 427
    :cond_b
    move/from16 v18, v9

    .line 428
    .line 429
    move/from16 v17, v10

    .line 430
    .line 431
    iget-object v4, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 432
    .line 433
    add-int/lit8 v5, v6, 0x1

    .line 434
    .line 435
    aget v7, v4, v6

    .line 436
    .line 437
    add-int/lit8 v8, v6, 0x2

    .line 438
    .line 439
    aget v5, v4, v5

    .line 440
    .line 441
    add-int/lit8 v6, v6, 0x3

    .line 442
    .line 443
    aget v4, v4, v8

    .line 444
    .line 445
    invoke-virtual {v3, v7, v5, v4}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->removeViewAt(III)V

    .line 446
    .line 447
    .line 448
    goto/16 :goto_8

    .line 449
    .line 450
    :cond_c
    move/from16 v18, v9

    .line 451
    .line 452
    move/from16 v17, v10

    .line 453
    .line 454
    iget-object v4, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 455
    .line 456
    add-int/lit8 v5, v6, 0x1

    .line 457
    .line 458
    aget v7, v4, v6

    .line 459
    .line 460
    add-int/lit8 v8, v6, 0x2

    .line 461
    .line 462
    aget v5, v4, v5

    .line 463
    .line 464
    add-int/lit8 v6, v6, 0x3

    .line 465
    .line 466
    aget v4, v4, v8

    .line 467
    .line 468
    invoke-virtual {v3, v5, v7, v4}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->addViewAt(III)V

    .line 469
    .line 470
    .line 471
    goto :goto_8

    .line 472
    :cond_d
    move/from16 v18, v9

    .line 473
    .line 474
    move/from16 v17, v10

    .line 475
    .line 476
    iget-object v4, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 477
    .line 478
    add-int/lit8 v5, v6, 0x1

    .line 479
    .line 480
    aget v4, v4, v6

    .line 481
    .line 482
    invoke-virtual {v3, v4}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->deleteView(I)V

    .line 483
    .line 484
    .line 485
    move v6, v5

    .line 486
    goto :goto_8

    .line 487
    :cond_e
    move/from16 v18, v9

    .line 488
    .line 489
    move/from16 v17, v10

    .line 490
    .line 491
    iget-object v4, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBuffer:[Ljava/lang/Object;

    .line 492
    .line 493
    add-int/lit8 v5, v16, 0x1

    .line 494
    .line 495
    aget-object v4, v4, v16

    .line 496
    .line 497
    check-cast v4, Ljava/lang/String;

    .line 498
    .line 499
    if-nez v4, :cond_f

    .line 500
    .line 501
    const-string v4, ""

    .line 502
    .line 503
    :cond_f
    invoke-static {v4}, Lcom/facebook/react/fabric/mounting/mountitems/FabricNameComponentMapping;->getFabricComponentName(Ljava/lang/String;)Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    iget-object v7, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 508
    .line 509
    add-int/lit8 v8, v6, 0x1

    .line 510
    .line 511
    move v9, v5

    .line 512
    aget v5, v7, v6

    .line 513
    .line 514
    iget-object v10, v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBuffer:[Ljava/lang/Object;

    .line 515
    .line 516
    add-int/lit8 v11, v16, 0x2

    .line 517
    .line 518
    aget-object v9, v10, v9

    .line 519
    .line 520
    check-cast v9, Lcom/facebook/react/bridge/ReadableMap;

    .line 521
    .line 522
    add-int/lit8 v19, v16, 0x3

    .line 523
    .line 524
    aget-object v11, v10, v11

    .line 525
    .line 526
    check-cast v11, Lcom/facebook/react/uimanager/l0;

    .line 527
    .line 528
    add-int/lit8 v16, v16, 0x4

    .line 529
    .line 530
    aget-object v10, v10, v19

    .line 531
    .line 532
    check-cast v10, Lcom/facebook/react/fabric/events/EventEmitterWrapper;

    .line 533
    .line 534
    add-int/lit8 v19, v6, 0x2

    .line 535
    .line 536
    aget v6, v7, v8

    .line 537
    .line 538
    if-ne v6, v13, :cond_10

    .line 539
    .line 540
    move-object v6, v9

    .line 541
    move v9, v13

    .line 542
    :goto_6
    move-object v8, v10

    .line 543
    move-object v7, v11

    .line 544
    goto :goto_7

    .line 545
    :cond_10
    move-object v6, v9

    .line 546
    move v9, v1

    .line 547
    goto :goto_6

    .line 548
    :goto_7
    invoke-virtual/range {v3 .. v9}, Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;->createView(Ljava/lang/String;ILcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/uimanager/l0;Lcom/facebook/react/fabric/events/EventEmitterWrapper;Z)V

    .line 549
    .line 550
    .line 551
    move/from16 v6, v19

    .line 552
    .line 553
    :goto_8
    add-int/lit8 v10, v17, 0x1

    .line 554
    .line 555
    move/from16 v9, v18

    .line 556
    .line 557
    goto/16 :goto_2

    .line 558
    .line 559
    :cond_11
    invoke-static {v14, v15}, LE6/a;->i(J)V

    .line 560
    .line 561
    .line 562
    move v2, v6

    .line 563
    move/from16 v4, v16

    .line 564
    .line 565
    goto/16 :goto_0

    .line 566
    .line 567
    :cond_12
    invoke-direct {v0}, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->endMarkers()V

    .line 568
    .line 569
    .line 570
    return-void
.end method

.method public getSurfaceId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->surfaceId:I

    .line 2
    .line 3
    return v0
.end method

.method public isBatchEmpty()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBufferLen:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, ""

    .line 4
    .line 5
    const-string v0, "format(...)"

    .line 6
    .line 7
    :try_start_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    sget-object v5, Lbb/I;->a:Lbb/I;

    .line 13
    .line 14
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 15
    .line 16
    const-string v6, "IntBufferBatchMountItem [surface:%d]:\n"

    .line 17
    .line 18
    iget v7, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->surfaceId:I

    .line 19
    .line 20
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    const/4 v8, 0x1

    .line 29
    invoke-static {v7, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    invoke-static {v5, v6, v7}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-static {v5, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v6, 0x0

    .line 45
    :cond_0
    iget v7, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBufferLen:I

    .line 46
    .line 47
    if-ge v5, v7, :cond_11

    .line 48
    .line 49
    iget-object v7, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 50
    .line 51
    add-int/lit8 v9, v5, 0x1

    .line 52
    .line 53
    aget v10, v7, v5

    .line 54
    .line 55
    and-int/lit8 v11, v10, -0x2

    .line 56
    .line 57
    and-int/2addr v10, v8

    .line 58
    if-eqz v10, :cond_1

    .line 59
    .line 60
    add-int/lit8 v5, v5, 0x2

    .line 61
    .line 62
    aget v7, v7, v9
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    move v9, v5

    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception v0

    .line 67
    goto/16 :goto_5

    .line 68
    .line 69
    :cond_1
    move v7, v8

    .line 70
    :goto_0
    move v5, v9

    .line 71
    const/4 v9, 0x0

    .line 72
    :goto_1
    if-ge v9, v7, :cond_0

    .line 73
    .line 74
    const/4 v10, 0x3

    .line 75
    const/4 v12, 0x2

    .line 76
    if-eq v11, v12, :cond_f

    .line 77
    .line 78
    const/4 v13, 0x4

    .line 79
    if-eq v11, v13, :cond_e

    .line 80
    .line 81
    const/16 v13, 0x8

    .line 82
    .line 83
    if-eq v11, v13, :cond_d

    .line 84
    .line 85
    const/16 v14, 0x10

    .line 86
    .line 87
    if-eq v11, v14, :cond_c

    .line 88
    .line 89
    const/16 v10, 0x20

    .line 90
    .line 91
    const-string v14, "<hidden>"

    .line 92
    .line 93
    const-string v15, "<null>"

    .line 94
    .line 95
    if-eq v11, v10, :cond_9

    .line 96
    .line 97
    const/16 v10, 0x40

    .line 98
    .line 99
    if-eq v11, v10, :cond_6

    .line 100
    .line 101
    const/16 v10, 0x80

    .line 102
    .line 103
    if-eq v11, v10, :cond_5

    .line 104
    .line 105
    const/16 v10, 0x100

    .line 106
    .line 107
    if-eq v11, v10, :cond_4

    .line 108
    .line 109
    const/16 v10, 0x200

    .line 110
    .line 111
    if-eq v11, v10, :cond_3

    .line 112
    .line 113
    const/16 v10, 0x400

    .line 114
    .line 115
    if-ne v11, v10, :cond_2

    .line 116
    .line 117
    :try_start_1
    sget-object v10, Lbb/I;->a:Lbb/I;

    .line 118
    .line 119
    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 120
    .line 121
    const-string v13, "UPDATE OVERFLOWINSET [%d]: left:%d top:%d right:%d bottom:%d\n"

    .line 122
    .line 123
    iget-object v14, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 124
    .line 125
    add-int/lit8 v15, v5, 0x1

    .line 126
    .line 127
    aget v14, v14, v5

    .line 128
    .line 129
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object v14

    .line 133
    iget-object v3, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 134
    .line 135
    add-int/lit8 v16, v5, 0x2

    .line 136
    .line 137
    aget v3, v3, v15

    .line 138
    .line 139
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    iget-object v15, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 144
    .line 145
    add-int/lit8 v17, v5, 0x3

    .line 146
    .line 147
    aget v15, v15, v16

    .line 148
    .line 149
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object v15

    .line 153
    iget-object v8, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 154
    .line 155
    add-int/lit8 v18, v5, 0x4

    .line 156
    .line 157
    aget v8, v8, v17

    .line 158
    .line 159
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    iget-object v12, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 164
    .line 165
    add-int/lit8 v5, v5, 0x5

    .line 166
    .line 167
    aget v12, v12, v18

    .line 168
    .line 169
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object v12

    .line 173
    filled-new-array {v14, v3, v15, v8, v12}, [Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    const/4 v8, 0x5

    .line 178
    invoke-static {v3, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    invoke-static {v10, v13, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    invoke-static {v3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    goto/16 :goto_4

    .line 193
    .line 194
    :cond_2
    sget-object v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->TAG:Ljava/lang/String;

    .line 195
    .line 196
    new-instance v3, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 199
    .line 200
    .line 201
    const-string v6, "String so far: "

    .line 202
    .line 203
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-static {v0, v3}, Lk4/a;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 217
    .line 218
    new-instance v3, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 221
    .line 222
    .line 223
    const-string v4, "Invalid type argument to IntBufferBatchMountItem: "

    .line 224
    .line 225
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    const-string v4, " at index: "

    .line 232
    .line 233
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    invoke-direct {v0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    throw v0

    .line 247
    :cond_3
    sget-object v3, Lbb/I;->a:Lbb/I;

    .line 248
    .line 249
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 250
    .line 251
    const-string v8, "UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n"

    .line 252
    .line 253
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 254
    .line 255
    add-int/lit8 v12, v5, 0x1

    .line 256
    .line 257
    aget v10, v10, v5

    .line 258
    .line 259
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 260
    .line 261
    .line 262
    move-result-object v10

    .line 263
    iget-object v13, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 264
    .line 265
    add-int/lit8 v14, v5, 0x2

    .line 266
    .line 267
    aget v12, v13, v12

    .line 268
    .line 269
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 270
    .line 271
    .line 272
    move-result-object v12

    .line 273
    iget-object v13, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 274
    .line 275
    add-int/lit8 v15, v5, 0x3

    .line 276
    .line 277
    aget v13, v13, v14

    .line 278
    .line 279
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 280
    .line 281
    .line 282
    move-result-object v13

    .line 283
    iget-object v14, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 284
    .line 285
    add-int/lit8 v18, v5, 0x4

    .line 286
    .line 287
    aget v14, v14, v15

    .line 288
    .line 289
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 290
    .line 291
    .line 292
    move-result-object v14

    .line 293
    iget-object v15, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 294
    .line 295
    add-int/lit8 v5, v5, 0x5

    .line 296
    .line 297
    aget v15, v15, v18

    .line 298
    .line 299
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 300
    .line 301
    .line 302
    move-result-object v15

    .line 303
    filled-new-array {v10, v12, v13, v14, v15}, [Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v10

    .line 307
    const/4 v12, 0x5

    .line 308
    invoke-static {v10, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    invoke-static {v3, v8, v10}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    invoke-static {v3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    goto/16 :goto_4

    .line 323
    .line 324
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 325
    .line 326
    sget-object v3, Lbb/I;->a:Lbb/I;

    .line 327
    .line 328
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 329
    .line 330
    const-string v8, "UPDATE EVENTEMITTER [%d]\n"

    .line 331
    .line 332
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 333
    .line 334
    add-int/lit8 v12, v5, 0x1

    .line 335
    .line 336
    aget v5, v10, v5

    .line 337
    .line 338
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 339
    .line 340
    .line 341
    move-result-object v5

    .line 342
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    const/4 v10, 0x1

    .line 347
    invoke-static {v5, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v5

    .line 351
    invoke-static {v3, v8, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-static {v3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    :goto_2
    move v5, v12

    .line 362
    goto/16 :goto_4

    .line 363
    .line 364
    :cond_5
    sget-object v3, Lbb/I;->a:Lbb/I;

    .line 365
    .line 366
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 367
    .line 368
    const-string v8, "UPDATE LAYOUT [%d]->[%d]: x:%d y:%d w:%d h:%d displayType:%d layoutDirection:%d\n"

    .line 369
    .line 370
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 371
    .line 372
    add-int/lit8 v12, v5, 0x1

    .line 373
    .line 374
    aget v10, v10, v5

    .line 375
    .line 376
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 377
    .line 378
    .line 379
    move-result-object v17

    .line 380
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 381
    .line 382
    add-int/lit8 v14, v5, 0x2

    .line 383
    .line 384
    aget v10, v10, v12

    .line 385
    .line 386
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 387
    .line 388
    .line 389
    move-result-object v18

    .line 390
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 391
    .line 392
    add-int/lit8 v12, v5, 0x3

    .line 393
    .line 394
    aget v10, v10, v14

    .line 395
    .line 396
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 397
    .line 398
    .line 399
    move-result-object v19

    .line 400
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 401
    .line 402
    add-int/lit8 v14, v5, 0x4

    .line 403
    .line 404
    aget v10, v10, v12

    .line 405
    .line 406
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 407
    .line 408
    .line 409
    move-result-object v20

    .line 410
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 411
    .line 412
    add-int/lit8 v12, v5, 0x5

    .line 413
    .line 414
    aget v10, v10, v14

    .line 415
    .line 416
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 417
    .line 418
    .line 419
    move-result-object v21

    .line 420
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 421
    .line 422
    add-int/lit8 v14, v5, 0x6

    .line 423
    .line 424
    aget v10, v10, v12

    .line 425
    .line 426
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 427
    .line 428
    .line 429
    move-result-object v22

    .line 430
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 431
    .line 432
    add-int/lit8 v12, v5, 0x7

    .line 433
    .line 434
    aget v10, v10, v14

    .line 435
    .line 436
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 437
    .line 438
    .line 439
    move-result-object v23

    .line 440
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 441
    .line 442
    add-int/lit8 v5, v5, 0x8

    .line 443
    .line 444
    aget v10, v10, v12

    .line 445
    .line 446
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 447
    .line 448
    .line 449
    move-result-object v24

    .line 450
    filled-new-array/range {v17 .. v24}, [Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v10

    .line 454
    invoke-static {v10, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object v10

    .line 458
    invoke-static {v3, v8, v10}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v3

    .line 462
    invoke-static {v3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 466
    .line 467
    .line 468
    goto/16 :goto_4

    .line 469
    .line 470
    :cond_6
    iget-object v3, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBuffer:[Ljava/lang/Object;

    .line 471
    .line 472
    add-int/lit8 v8, v6, 0x1

    .line 473
    .line 474
    aget-object v3, v3, v6

    .line 475
    .line 476
    check-cast v3, Lcom/facebook/react/uimanager/l0;

    .line 477
    .line 478
    sget-boolean v6, Lcom/facebook/react/fabric/FabricUIManager;->IS_DEVELOPMENT_ENVIRONMENT:Z

    .line 479
    .line 480
    if-eqz v6, :cond_8

    .line 481
    .line 482
    if-eqz v3, :cond_7

    .line 483
    .line 484
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v14

    .line 488
    if-nez v14, :cond_8

    .line 489
    .line 490
    :cond_7
    move-object v14, v15

    .line 491
    :cond_8
    sget-object v3, Lbb/I;->a:Lbb/I;

    .line 492
    .line 493
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 494
    .line 495
    const-string v6, "UPDATE STATE [%d]: %s\n"

    .line 496
    .line 497
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 498
    .line 499
    add-int/lit8 v13, v5, 0x1

    .line 500
    .line 501
    aget v5, v10, v5

    .line 502
    .line 503
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 504
    .line 505
    .line 506
    move-result-object v5

    .line 507
    filled-new-array {v5, v14}, [Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    invoke-static {v5, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v5

    .line 515
    invoke-static {v3, v6, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v3

    .line 519
    invoke-static {v3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 523
    .line 524
    .line 525
    :goto_3
    move v6, v8

    .line 526
    move v5, v13

    .line 527
    goto/16 :goto_4

    .line 528
    .line 529
    :cond_9
    iget-object v3, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBuffer:[Ljava/lang/Object;

    .line 530
    .line 531
    add-int/lit8 v8, v6, 0x1

    .line 532
    .line 533
    aget-object v3, v3, v6

    .line 534
    .line 535
    sget-boolean v6, Lcom/facebook/react/fabric/FabricUIManager;->IS_DEVELOPMENT_ENVIRONMENT:Z

    .line 536
    .line 537
    if-eqz v6, :cond_b

    .line 538
    .line 539
    if-eqz v3, :cond_a

    .line 540
    .line 541
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v14

    .line 545
    if-nez v14, :cond_b

    .line 546
    .line 547
    :cond_a
    move-object v14, v15

    .line 548
    :cond_b
    sget-object v3, Lbb/I;->a:Lbb/I;

    .line 549
    .line 550
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 551
    .line 552
    const-string v6, "UPDATE PROPS [%d]: %s\n"

    .line 553
    .line 554
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 555
    .line 556
    add-int/lit8 v13, v5, 0x1

    .line 557
    .line 558
    aget v5, v10, v5

    .line 559
    .line 560
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 561
    .line 562
    .line 563
    move-result-object v5

    .line 564
    filled-new-array {v5, v14}, [Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v5

    .line 568
    invoke-static {v5, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v5

    .line 572
    invoke-static {v3, v6, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 573
    .line 574
    .line 575
    move-result-object v3

    .line 576
    invoke-static {v3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 580
    .line 581
    .line 582
    goto :goto_3

    .line 583
    :cond_c
    sget-object v3, Lbb/I;->a:Lbb/I;

    .line 584
    .line 585
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 586
    .line 587
    const-string v8, "REMOVE [%d]->[%d] @%d\n"

    .line 588
    .line 589
    iget-object v12, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 590
    .line 591
    add-int/lit8 v13, v5, 0x1

    .line 592
    .line 593
    aget v12, v12, v5

    .line 594
    .line 595
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 596
    .line 597
    .line 598
    move-result-object v12

    .line 599
    iget-object v14, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 600
    .line 601
    add-int/lit8 v15, v5, 0x2

    .line 602
    .line 603
    aget v13, v14, v13

    .line 604
    .line 605
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 606
    .line 607
    .line 608
    move-result-object v13

    .line 609
    iget-object v14, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 610
    .line 611
    add-int/lit8 v5, v5, 0x3

    .line 612
    .line 613
    aget v14, v14, v15

    .line 614
    .line 615
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 616
    .line 617
    .line 618
    move-result-object v14

    .line 619
    filled-new-array {v12, v13, v14}, [Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v12

    .line 623
    invoke-static {v12, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object v10

    .line 627
    invoke-static {v3, v8, v10}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v3

    .line 631
    invoke-static {v3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 635
    .line 636
    .line 637
    goto/16 :goto_4

    .line 638
    .line 639
    :cond_d
    sget-object v3, Lbb/I;->a:Lbb/I;

    .line 640
    .line 641
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 642
    .line 643
    const-string v8, "INSERT [%d]->[%d] @%d\n"

    .line 644
    .line 645
    iget-object v12, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 646
    .line 647
    add-int/lit8 v13, v5, 0x1

    .line 648
    .line 649
    aget v12, v12, v5

    .line 650
    .line 651
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 652
    .line 653
    .line 654
    move-result-object v12

    .line 655
    iget-object v14, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 656
    .line 657
    add-int/lit8 v15, v5, 0x2

    .line 658
    .line 659
    aget v13, v14, v13

    .line 660
    .line 661
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 662
    .line 663
    .line 664
    move-result-object v13

    .line 665
    iget-object v14, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 666
    .line 667
    add-int/lit8 v5, v5, 0x3

    .line 668
    .line 669
    aget v14, v14, v15

    .line 670
    .line 671
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 672
    .line 673
    .line 674
    move-result-object v14

    .line 675
    filled-new-array {v12, v13, v14}, [Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v12

    .line 679
    invoke-static {v12, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 680
    .line 681
    .line 682
    move-result-object v10

    .line 683
    invoke-static {v3, v8, v10}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v3

    .line 687
    invoke-static {v3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 688
    .line 689
    .line 690
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 691
    .line 692
    .line 693
    goto :goto_4

    .line 694
    :cond_e
    sget-object v3, Lbb/I;->a:Lbb/I;

    .line 695
    .line 696
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 697
    .line 698
    const-string v8, "DELETE [%d]\n"

    .line 699
    .line 700
    iget-object v10, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 701
    .line 702
    add-int/lit8 v12, v5, 0x1

    .line 703
    .line 704
    aget v5, v10, v5

    .line 705
    .line 706
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 707
    .line 708
    .line 709
    move-result-object v5

    .line 710
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v5

    .line 714
    const/4 v13, 0x1

    .line 715
    invoke-static {v5, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 716
    .line 717
    .line 718
    move-result-object v5

    .line 719
    invoke-static {v3, v8, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v3

    .line 723
    invoke-static {v3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 727
    .line 728
    .line 729
    goto/16 :goto_2

    .line 730
    .line 731
    :cond_f
    move v13, v8

    .line 732
    iget-object v3, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBuffer:[Ljava/lang/Object;

    .line 733
    .line 734
    aget-object v3, v3, v6

    .line 735
    .line 736
    check-cast v3, Ljava/lang/String;

    .line 737
    .line 738
    if-nez v3, :cond_10

    .line 739
    .line 740
    move-object v3, v2

    .line 741
    :cond_10
    invoke-static {v3}, Lcom/facebook/react/fabric/mounting/mountitems/FabricNameComponentMapping;->getFabricComponentName(Ljava/lang/String;)Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v3

    .line 745
    add-int/lit8 v6, v6, 0x4

    .line 746
    .line 747
    sget-object v8, Lbb/I;->a:Lbb/I;

    .line 748
    .line 749
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 750
    .line 751
    const-string v12, "CREATE [%d] - layoutable:%d - %s\n"

    .line 752
    .line 753
    iget-object v14, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 754
    .line 755
    add-int/lit8 v15, v5, 0x1

    .line 756
    .line 757
    aget v14, v14, v5

    .line 758
    .line 759
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 760
    .line 761
    .line 762
    move-result-object v14

    .line 763
    iget-object v13, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 764
    .line 765
    add-int/lit8 v5, v5, 0x2

    .line 766
    .line 767
    aget v13, v13, v15

    .line 768
    .line 769
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 770
    .line 771
    .line 772
    move-result-object v13

    .line 773
    filled-new-array {v14, v13, v3}, [Ljava/lang/Object;

    .line 774
    .line 775
    .line 776
    move-result-object v3

    .line 777
    invoke-static {v3, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 778
    .line 779
    .line 780
    move-result-object v3

    .line 781
    invoke-static {v8, v12, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-result-object v3

    .line 785
    invoke-static {v3, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 789
    .line 790
    .line 791
    :goto_4
    add-int/lit8 v9, v9, 0x1

    .line 792
    .line 793
    const/4 v8, 0x1

    .line 794
    goto/16 :goto_1

    .line 795
    .line 796
    :cond_11
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    const-string v3, "toString(...)"

    .line 801
    .line 802
    invoke-static {v0, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 803
    .line 804
    .line 805
    return-object v0

    .line 806
    :goto_5
    sget-object v3, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->TAG:Ljava/lang/String;

    .line 807
    .line 808
    const-string v4, "Caught exception trying to print"

    .line 809
    .line 810
    invoke-static {v3, v4, v0}, Lk4/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 811
    .line 812
    .line 813
    new-instance v0, Ljava/lang/StringBuilder;

    .line 814
    .line 815
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 816
    .line 817
    .line 818
    const/4 v3, 0x0

    .line 819
    :goto_6
    iget v4, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBufferLen:I

    .line 820
    .line 821
    if-ge v3, v4, :cond_12

    .line 822
    .line 823
    iget-object v4, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->intBuffer:[I

    .line 824
    .line 825
    aget v4, v4, v3

    .line 826
    .line 827
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 828
    .line 829
    .line 830
    const-string v4, ", "

    .line 831
    .line 832
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 833
    .line 834
    .line 835
    add-int/lit8 v3, v3, 0x1

    .line 836
    .line 837
    goto :goto_6

    .line 838
    :cond_12
    sget-object v3, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->TAG:Ljava/lang/String;

    .line 839
    .line 840
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 841
    .line 842
    .line 843
    move-result-object v0

    .line 844
    invoke-static {v3, v0}, Lk4/a;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 845
    .line 846
    .line 847
    const/4 v3, 0x0

    .line 848
    :goto_7
    iget v0, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBufferLen:I

    .line 849
    .line 850
    if-ge v3, v0, :cond_14

    .line 851
    .line 852
    sget-object v0, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->TAG:Ljava/lang/String;

    .line 853
    .line 854
    iget-object v4, v1, Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;->objBuffer:[Ljava/lang/Object;

    .line 855
    .line 856
    aget-object v4, v4, v3

    .line 857
    .line 858
    if-eqz v4, :cond_13

    .line 859
    .line 860
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 861
    .line 862
    .line 863
    move-result-object v4

    .line 864
    goto :goto_8

    .line 865
    :cond_13
    const-string v4, "null"

    .line 866
    .line 867
    :goto_8
    invoke-static {v0, v4}, Lk4/a;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 868
    .line 869
    .line 870
    add-int/lit8 v3, v3, 0x1

    .line 871
    .line 872
    goto :goto_7

    .line 873
    :cond_14
    return-object v2
.end method
