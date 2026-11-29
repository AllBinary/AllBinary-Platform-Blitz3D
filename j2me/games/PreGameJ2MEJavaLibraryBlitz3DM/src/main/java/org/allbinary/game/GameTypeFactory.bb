; jpackage org.allbinary.game
; jclass GameTypeFactory extends Object
; jfield GameTypeFactory NULL_GAME_TYPE_ARRAY NONE SINGLE_PLAYER MULTI_PLAYER BOT
Global GameTypeFactory__sinit% = 0
Global GameTypeFactory__sv_instance% = 0
Function GameTypeFactory__sget_instance%()
    GameTypeFactory__clinit()
    Return GameTypeFactory__sv_instance
    Return 0
End Function
Function GameTypeFactory__sset_instance%(v%)
    GameTypeFactory__clinit()
    GameTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameTypeFactory__clinit%()
    If (GameTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameTypeFactory__sinit = 1
    Object__clinit()
    GameTypeFactory__sv_instance = GameTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function GameTypeFactory__initFields%(this%)
    GameTypeFactory__uset_NULL_GAME_TYPE_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTypeFactory__uset_NONE(this, GameType__new_1(jgetf_NULL_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTypeFactory__uset_SINGLE_PLAYER(this, GameType__new_1(jr_str(jls_da6026011abdaf2b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTypeFactory__uset_MULTI_PLAYER(this, GameType__new_1(jr_str(jls_9382549ed3888bf2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameTypeFactory__uset_BOT(this, GameType__new_1(jr_str(jls_5981dff5678dba0c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameTypeFactory__initFields(this)
    Return 0
End Function
Function GameTypeFactory__new_0%()
    Local this%
    GameTypeFactory__clinit()
    this = jnew(jcid_GameTypeFactory, jsize_GameTypeFactory)
    GameTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameTypeFactory__s_getInstance_0%()
    GameTypeFactory__clinit()
    Return GameTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_5981dff5678dba0c "Artificial Player"
; jstr jls_9382549ed3888bf2 "Multi Player"
; jstr jls_da6026011abdaf2b "Single Player"

