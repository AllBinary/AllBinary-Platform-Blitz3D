; jpackage org.allbinary.game.input
; jclass GameKeyFactory extends Object
; jfield GameKeyFactory NONE UP DOWN LEFT RIGHT KEY_POUND KEY_STAR KEY_NUM0 KEY_NUM1 KEY_NUM2 KEY_NUM3 KEY_NUM4 KEY_NUM5 KEY_NUM6 KEY_NUM7 KEY_NUM8 KEY_NUM9 GAME_A GAME_B GAME_C GAME_D FIRE LEVEL_DOWN LEVEL_UP
Global GameKeyFactory__sinit% = 0
Global GameKeyFactory__sv_instance% = 0
Function GameKeyFactory__sget_instance%()
    GameKeyFactory__clinit()
    Return GameKeyFactory__sv_instance
    Return 0
End Function
Function GameKeyFactory__sset_instance%(v%)
    GameKeyFactory__clinit()
    GameKeyFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameKeyFactory__clinit%()
    If (GameKeyFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__sinit = 1
    Object__clinit()
    GameKeyFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GameKeyFactory__initFields%(this%)
    GameKeyFactory__uset_NONE(this, GameKey__new_2((jgetf_MAX(InputFactory__s_getInstance_0()) - 1), jr_str(jls_6adf97f83acf6453)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_UP(this, GameKey__new_2(Canvas__sget_UP(), jgetf_UP(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_DOWN(this, GameKey__new_2(Canvas__sget_DOWN(), jgetf_DOWN(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_LEFT(this, GameKey__new_2(Canvas__sget_LEFT(), jgetf_LEFT(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_RIGHT(this, GameKey__new_2(Canvas__sget_RIGHT(), jgetf_RIGHT(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_POUND(this, GameKey__new_2(Canvas__sget_KEY_POUND(), jr_str(jls_b7759d7f7e254ec4)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_STAR(this, GameKey__new_2(Canvas__sget_KEY_STAR(), jr_str(jls_8ab2630ada18b94a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_NUM0(this, GameKey__new_2(Canvas__sget_KEY_NUM0(), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_NUM1(this, GameKey__new_2(Canvas__sget_KEY_NUM1(), jgetf_ONE(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_NUM2(this, GameKey__new_2(Canvas__sget_KEY_NUM2(), jgetf_TWO(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_NUM3(this, GameKey__new_2(Canvas__sget_KEY_NUM3(), jgetf_THREE(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_NUM4(this, GameKey__new_2(Canvas__sget_KEY_NUM4(), jgetf_FOUR(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_NUM5(this, GameKey__new_2(Canvas__sget_KEY_NUM5(), jgetf_FIVE(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_NUM6(this, GameKey__new_2(Canvas__sget_KEY_NUM6(), jgetf_SIX(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_NUM7(this, GameKey__new_2(Canvas__sget_KEY_NUM7(), jgetf_SEVEN(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_NUM8(this, GameKey__new_2(Canvas__sget_KEY_NUM8(), jgetf_EIGHT(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_KEY_NUM9(this, GameKey__new_2(Canvas__sget_KEY_NUM9(), jgetf_NINE(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_GAME_A(this, GameKey__new_2(Canvas__sget_GAME_A(), jr_str(jls_5e58bbfea6941f40)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_GAME_B(this, GameKey__new_2(Canvas__sget_GAME_B(), jr_str(jls_0c64adea686efbea)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_GAME_C(this, GameKey__new_2(Canvas__sget_GAME_C(), jr_str(jls_46ea92b873b40222)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_GAME_D(this, GameKey__new_2(Canvas__sget_GAME_D(), jr_str(jls_aeea8a52cf04b5e9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_FIRE(this, GameKey__new_2(Canvas__sget_FIRE(), jgetf_FIRE(CommonPhoneStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_LEVEL_DOWN(this, GameKey__new_2((Canvas__sget_KEY_NUM9() + 1), jr_str(jls_6b0e5deeaa48eedf)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyFactory__uset_LEVEL_UP(this, GameKey__new_2((Canvas__sget_KEY_NUM9() + 2), jr_str(jls_3840f3e5a3824acb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameKeyFactory__initFields(this)
    Return 0
End Function
Function GameKeyFactory__new_0%()
    Local this%
    GameKeyFactory__clinit()
    this = jnew(jcid_GameKeyFactory, jsize_GameKeyFactory)
    GameKeyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKeyFactory__s_getInstance_0%()
    GameKeyFactory__clinit()
    If (GameKeyFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        GameKeyFactory__sset_instance(GameKeyFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return GameKeyFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0c64adea686efbea "Game B"
; jstr jls_3840f3e5a3824acb "Cheat Level Down"
; jstr jls_46ea92b873b40222 "Game C"
; jstr jls_5e58bbfea6941f40 "Game A"
; jstr jls_6adf97f83acf6453 "None"
; jstr jls_6b0e5deeaa48eedf "Cheat Level Up"
; jstr jls_8ab2630ada18b94a "STAR"
; jstr jls_aeea8a52cf04b5e9 "Game D"
; jstr jls_b7759d7f7e254ec4 "POUND"

