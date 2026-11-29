; jpackage org.allbinary.game.configuration.feature
; jclass MultiPlayerGameFeatureFactory extends Object
Global MultiPlayerGameFeatureFactory__sinit% = 0
Global MultiPlayerGameFeatureFactory__sv_instance% = 0
Function MultiPlayerGameFeatureFactory__sget_instance%()
    MultiPlayerGameFeatureFactory__clinit()
    Return MultiPlayerGameFeatureFactory__sv_instance
    Return 0
End Function
Function MultiPlayerGameFeatureFactory__sset_instance%(v%)
    MultiPlayerGameFeatureFactory__clinit()
    MultiPlayerGameFeatureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function MultiPlayerGameFeatureFactory__clinit%()
    If (MultiPlayerGameFeatureFactory__sinit <> 0) Then
        Return 0
    EndIf
    MultiPlayerGameFeatureFactory__sinit = 1
    Object__clinit()
    MultiPlayerGameFeatureFactory__sv_instance = MultiPlayerGameFeatureFactory__new_0()
    Return 0
    Return 0
End Function
Function MultiPlayerGameFeatureFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultiPlayerGameFeatureFactory__s_getInstance_0%()
    MultiPlayerGameFeatureFactory__clinit()
    Return MultiPlayerGameFeatureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function MultiPlayerGameFeatureFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiPlayerGameFeatureFactory__initFields(this)
    Return 0
    Return 0
End Function
Function MultiPlayerGameFeatureFactory__new_0%()
    Local this%
    MultiPlayerGameFeatureFactory__clinit()
    this = jnew(jcid_MultiPlayerGameFeatureFactory, jsize_MultiPlayerGameFeatureFactory)
    MultiPlayerGameFeatureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultiPlayerGameFeatureFactory__m_addCommands_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_gameCommandsFactory%, l_canvas%
    l_anyType = p_anyType
    l_gameCommandsFactory = GameCommandsFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvas = l_anyType
    jm_addCommand_1__hU(l_canvas, jgetf_QUIT_COMMAND(l_gameCommandsFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

