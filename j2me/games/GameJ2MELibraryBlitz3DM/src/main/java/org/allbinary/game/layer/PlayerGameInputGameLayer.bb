; jpackage org.allbinary.game.layer
; jclass PlayerGameInputGameLayer extends AllBinaryGameLayer implements PlayerGameInputCompositeInterface
; jfield PlayerGameInputGameLayer playerGameInput
Global PlayerGameInputGameLayer__sinit% = 0
Function PlayerGameInputGameLayer__clinit%()
    If (PlayerGameInputGameLayer__sinit <> 0) Then
        Return 0
    EndIf
    PlayerGameInputGameLayer__sinit = 1
    AllBinaryGameLayer__clinit()
    Return 0
    Return 0
End Function
Function PlayerGameInputGameLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function PlayerGameInputGameLayer__init_1%(this%, p_playerInputId%)
    Local l_playerInputId%, l_canvasStrings%
    l_playerInputId = p_playerInputId
    AllBinaryGameLayer__init_3(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), 0, 0), StaticViewPosition__new_3(0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PlayerGameInputGameLayer__initFields(this)
    PlayerGameInputGameLayer__uset_playerGameInput(this, PlayerGameInput__new_3(jm_getGameKeyEventList_0(this), BasicArrayListD__new_0(), l_playerInputId))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvasStrings = CanvasStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(PlayerGameInputGameLayer__uget_logUtil(this), jr_str(jls_2d42c1d4cbce5850), this, jgetf_PAINT(l_canvasStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerGameInputGameLayer__new_1%(p_playerInputId%)
    Local this%
    PlayerGameInputGameLayer__clinit()
    this = jnew(jcid_PlayerGameInputGameLayer, jsize_PlayerGameInputGameLayer)
    PlayerGameInputGameLayer__init_1(this, p_playerInputId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlayerGameInputGameLayer__m_getPlayerGameInput_0%(this%)
    Return PlayerGameInputGameLayer__uget_playerGameInput(this)
    Return 0
    Return 0
End Function
Function PlayerGameInputGameLayer__m_initInputProcessors_0%(this%)
    Return 0
    Return 0
End Function
Function PlayerGameInputGameLayer__m_processInput_1__pO%(this%, p_myManager%)
    Local l_myManager%
    l_myManager = p_myManager
    Return 0
    Return 0
End Function
Function PlayerGameInputGameLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
; jstr jls_2d42c1d4cbce5850 "Danger Danger Danger: Should Not Be Called Except For Testing Input"

