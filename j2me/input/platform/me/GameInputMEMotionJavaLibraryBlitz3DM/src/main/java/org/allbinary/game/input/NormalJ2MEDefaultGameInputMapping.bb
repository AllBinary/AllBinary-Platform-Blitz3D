; jpackage org.allbinary.game.input
; jclass NormalJ2MEDefaultGameInputMapping extends PersistentInputMapping
Global NormalJ2MEDefaultGameInputMapping__sinit% = 0
Function NormalJ2MEDefaultGameInputMapping__clinit%()
    If (NormalJ2MEDefaultGameInputMapping__sinit <> 0) Then
        Return 0
    EndIf
    NormalJ2MEDefaultGameInputMapping__sinit = 1
    PersistentInputMapping__clinit()
    Return 0
    Return 0
End Function
Function NormalJ2MEDefaultGameInputMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function NormalJ2MEDefaultGameInputMapping__init_0%(this%)
    Local l_inputToGameKeyMapping%, l_gameKeyFactory%
    PersistentInputMapping__init_1(this, jgetf_DEFAULT_INPUT_MAPPING_RECORD_ID(GamePersistanceStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NormalJ2MEDefaultGameInputMapping__initFields(this)
    l_inputToGameKeyMapping = jm_getInputMapping_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameKeyFactory = GameKeyFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf_KEY_NUM2(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf_KEY_NUM4(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf_KEY_NUM6(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf_KEY_NUM8(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM1(l_gameKeyFactory), jgetf_GAME_A(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM3(l_gameKeyFactory), jgetf_GAME_B(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM7(l_gameKeyFactory), jgetf_GAME_C(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM9(l_gameKeyFactory), jgetf_GAME_D(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEVEL_DOWN(l_gameKeyFactory), jgetf_LEVEL_DOWN(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEVEL_UP(l_gameKeyFactory), jgetf_LEVEL_UP(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_UP(l_gameKeyFactory), jgetf_UP(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_DOWN(l_gameKeyFactory), jgetf_DOWN(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_LEFT(l_gameKeyFactory), jgetf_LEFT(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_RIGHT(l_gameKeyFactory), jgetf_RIGHT(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_POUND(l_gameKeyFactory), jgetf_KEY_POUND(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_STAR(l_gameKeyFactory), jgetf_KEY_STAR(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM1(l_gameKeyFactory), jgetf_KEY_NUM1(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM3(l_gameKeyFactory), jgetf_KEY_NUM3(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM5(l_gameKeyFactory), jgetf_KEY_NUM5(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM7(l_gameKeyFactory), jgetf_KEY_NUM7(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM9(l_gameKeyFactory), jgetf_KEY_NUM9(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM0(l_gameKeyFactory), jgetf_KEY_NUM0(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hUU(l_inputToGameKeyMapping, jgetf_KEY_NUM1(l_gameKeyFactory), jgetf_FIRE(l_gameKeyFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NormalJ2MEDefaultGameInputMapping__new_0%()
    Local this%
    NormalJ2MEDefaultGameInputMapping__clinit()
    this = jnew(jcid_NormalJ2MEDefaultGameInputMapping, jsize_NormalJ2MEDefaultGameInputMapping)
    NormalJ2MEDefaultGameInputMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

