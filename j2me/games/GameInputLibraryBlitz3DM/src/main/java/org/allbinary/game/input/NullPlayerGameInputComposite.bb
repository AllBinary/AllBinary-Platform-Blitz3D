; jpackage org.allbinary.game.input
; jclass NullPlayerGameInputComposite extends Object implements PlayerGameInputCompositeInterface
Global NullPlayerGameInputComposite__sinit% = 0
Global NullPlayerGameInputComposite__sv_NULL_PLAYER_GAME_INPUT_COMPOSITE% = 0
Function NullPlayerGameInputComposite__sget_NULL_PLAYER_GAME_INPUT_COMPOSITE%()
    NullPlayerGameInputComposite__clinit()
    Return NullPlayerGameInputComposite__sv_NULL_PLAYER_GAME_INPUT_COMPOSITE
    Return 0
End Function
Function NullPlayerGameInputComposite__sset_NULL_PLAYER_GAME_INPUT_COMPOSITE%(v%)
    NullPlayerGameInputComposite__clinit()
    NullPlayerGameInputComposite__sv_NULL_PLAYER_GAME_INPUT_COMPOSITE = v
    Return v
    Return 0
End Function
Function NullPlayerGameInputComposite__clinit%()
    If (NullPlayerGameInputComposite__sinit <> 0) Then
        Return 0
    EndIf
    NullPlayerGameInputComposite__sinit = 1
    Object__clinit()
    NullPlayerGameInputComposite__sv_NULL_PLAYER_GAME_INPUT_COMPOSITE = NullPlayerGameInputComposite__new_0()
    Return 0
    Return 0
End Function
Function NullPlayerGameInputComposite__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullPlayerGameInputComposite__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullPlayerGameInputComposite__initFields(this)
    Return 0
End Function
Function NullPlayerGameInputComposite__new_0%()
    Local this%
    NullPlayerGameInputComposite__clinit()
    this = jnew(jcid_NullPlayerGameInputComposite, jsize_NullPlayerGameInputComposite)
    NullPlayerGameInputComposite__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullPlayerGameInputComposite__m_getName_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function NullPlayerGameInputComposite__m_processInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%
    l_layerManager = p_layerManager
    Return 0
    Return 0
End Function
Function NullPlayerGameInputComposite__m_initInputProcessors_0%(this%)
    Return 0
    Return 0
End Function
Function NullPlayerGameInputComposite__m_getPlayerGameInput_0%(this%)
    Return NoPlayerGameInput__s_getInstance_0()
    Return 0
    Return 0
End Function

