; jpackage org.allbinary.game.input
; jclass GameInputProcessorUtil extends Object
Global GameInputProcessorUtil__sinit% = 0
Function GameInputProcessorUtil__clinit%()
    If (GameInputProcessorUtil__sinit <> 0) Then
        Return 0
    EndIf
    GameInputProcessorUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameInputProcessorUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInputProcessorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameInputProcessorUtil__initFields(this)
    Return 0
End Function
Function GameInputProcessorUtil__new_0%()
    Local this%
    GameInputProcessorUtil__clinit()
    this = jnew(jcid_GameInputProcessorUtil, jsize_GameInputProcessorUtil)
    GameInputProcessorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputProcessorUtil__s_init_1__pA%(p_inputProcessorArray%)
    Local l_inputProcessorArray%, l_noInputProcessor%, l_total%, l_index%, jfirst_N66597%, l_inputProcessorCanBeNull%
    GameInputProcessorUtil__clinit()
    l_inputProcessorArray = p_inputProcessorArray
    l_noInputProcessor = GameInputProcessor__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_total = jgetf_MAX(InputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66597 = 1
    Repeat
        If (Not jfirst_N66597) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66597 = 0
        If (Not (l_index < l_total)) Then
            Exit
        EndIf
        l_inputProcessorCanBeNull = jr_aget(l_inputProcessorArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_inputProcessorCanBeNull = 0) Then
            jr_aset(l_inputProcessorArray, l_index, l_noInputProcessor)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

