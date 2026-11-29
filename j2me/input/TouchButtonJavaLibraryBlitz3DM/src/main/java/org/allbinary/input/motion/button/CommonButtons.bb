; jpackage org.allbinary.input.motion.button
; jclass CommonButtons extends Object
; jfield CommonButtons STANDARD_BUTTON_SIZE NORMAL_BUTTON LARGE_BUTTON
Global CommonButtons__sinit% = 0
Global CommonButtons__sv_instance% = 0
Function CommonButtons__sget_instance%()
    CommonButtons__clinit()
    Return CommonButtons__sv_instance
    Return 0
End Function
Function CommonButtons__sset_instance%(v%)
    CommonButtons__clinit()
    CommonButtons__sv_instance = v
    Return v
    Return 0
End Function
Function CommonButtons__clinit%()
    If (CommonButtons__sinit <> 0) Then
        Return 0
    EndIf
    CommonButtons__sinit = 1
    Object__clinit()
    CommonButtons__sv_instance = CommonButtons__new_0()
    Return 0
    Return 0
End Function
Function CommonButtons__initFields%(this%)
    Return 0
    Return 0
End Function
Function CommonButtons__s_getInstance_0%()
    CommonButtons__clinit()
    Return CommonButtons__sget_instance()
    Return 0
    Return 0
End Function
Function CommonButtons__init_0%(this%)
    Local l_displayInfo%, l_commonButtonSize%, l_totalColumns%, l_totalRows%, l_max%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonButtons__initFields(this)
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonButtonSize = 128
    While (l_commonButtonSize > 64)
        l_totalColumns = jidiv(jm_getLastWidth_0(l_displayInfo), l_commonButtonSize)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalRows = jidiv(jm_getLastHeight_0(l_displayInfo), l_commonButtonSize)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_max = l_totalColumns
        If (l_totalRows > l_max) Then
            l_max = l_totalRows
        EndIf
        If (l_max > 9) Then
            Exit
        EndIf
        l_commonButtonSize = jishr(l_commonButtonSize, 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonButtons__uset_STANDARD_BUTTON_SIZE(this, l_commonButtonSize)
    CommonButtons__uset_NORMAL_BUTTON(this, Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), CommonButtons__uget_STANDARD_BUTTON_SIZE(this), CommonButtons__uget_STANDARD_BUTTON_SIZE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonButtons__uset_LARGE_BUTTON(this, Rectangle__new_3(jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()), jishl(CommonButtons__uget_STANDARD_BUTTON_SIZE(this), 1), jishl(CommonButtons__uget_STANDARD_BUTTON_SIZE(this), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommonButtons__new_0%()
    Local this%
    CommonButtons__clinit()
    this = jnew(jcid_CommonButtons, jsize_CommonButtons)
    CommonButtons__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

