; jpackage org.allbinary.game.layer.capital.event
; jclass CapitalEventHandlerFactory extends Object
Global CapitalEventHandlerFactory__sinit% = 0
Global CapitalEventHandlerFactory__sv_capitalEventHandlerArray% = 0
Function CapitalEventHandlerFactory__sget_capitalEventHandlerArray%()
    CapitalEventHandlerFactory__clinit()
    Return CapitalEventHandlerFactory__sv_capitalEventHandlerArray
    Return 0
End Function
Function CapitalEventHandlerFactory__sset_capitalEventHandlerArray%(v%)
    CapitalEventHandlerFactory__clinit()
    CapitalEventHandlerFactory__sv_capitalEventHandlerArray = v
    Return v
    Return 0
End Function
Function CapitalEventHandlerFactory__clinit%()
    Local l_index%, jfirst_N67645%
    If (CapitalEventHandlerFactory__sinit <> 0) Then
        Return 0
    EndIf
    CapitalEventHandlerFactory__sinit = 1
    Object__clinit()
    CapitalEventHandlerFactory__sv_capitalEventHandlerArray = jr_newArray(10)
    l_index = (jr_alen(CapitalEventHandlerFactory__sget_capitalEventHandlerArray()) - 1)
    jfirst_N67645 = 1
    Repeat
        If (Not jfirst_N67645) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67645 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(CapitalEventHandlerFactory__sget_capitalEventHandlerArray(), l_index, CapitalEventHandler__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CapitalEventHandlerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CapitalEventHandlerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CapitalEventHandlerFactory__initFields(this)
    Return 0
End Function
Function CapitalEventHandlerFactory__new_0%()
    Local this%
    CapitalEventHandlerFactory__clinit()
    this = jnew(jcid_CapitalEventHandlerFactory, jsize_CapitalEventHandlerFactory)
    CapitalEventHandlerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CapitalEventHandlerFactory__s_getInstance_1__pO%(p_groupInterface%)
    Local l_groupInterface%, l_groupId%
    CapitalEventHandlerFactory__clinit()
    l_groupInterface = p_groupInterface
    l_groupId = jm_getGroupId_0(l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_aget(CapitalEventHandlerFactory__sget_capitalEventHandlerArray(), l_groupId)
    Return 0
    Return 0
End Function
Function CapitalEventHandlerFactory__s_removeAll_0%()
    Local l_index%, jfirst_N67944%
    CapitalEventHandlerFactory__clinit()
    l_index = (jr_alen(CapitalEventHandlerFactory__sget_capitalEventHandlerArray()) - 1)
    jfirst_N67944 = 1
    Repeat
        If (Not jfirst_N67944) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67944 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeAllListeners_0(jr_aget(CapitalEventHandlerFactory__sget_capitalEventHandlerArray(), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

