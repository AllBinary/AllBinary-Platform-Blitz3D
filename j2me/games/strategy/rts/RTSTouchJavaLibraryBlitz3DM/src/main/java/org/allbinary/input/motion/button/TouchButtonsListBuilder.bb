; jpackage org.allbinary.input.motion.button
; jclass TouchButtonsListBuilder extends BaseTouchInput
; jfield TouchButtonsListBuilder baseTouchInputList
Global TouchButtonsListBuilder__sinit% = 0
Function TouchButtonsListBuilder__clinit%()
    If (TouchButtonsListBuilder__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonsListBuilder__sinit = 1
    BaseTouchInput__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonsListBuilder__initFields%(this%)
    TouchButtonsListBuilder__uset_baseTouchInputList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonsListBuilder__init_0%(this%)
    BaseTouchInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TouchButtonsListBuilder__initFields(this)
    Return 0
End Function
Function TouchButtonsListBuilder__new_0%()
    Local this%
    TouchButtonsListBuilder__clinit()
    this = jnew(jcid_TouchButtonsListBuilder, jsize_TouchButtonsListBuilder)
    TouchButtonsListBuilder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonsListBuilder__m_addList_1__pO%(this%, p_list%)
    Local l_list%, l_size%, l_baseTouchInput%, l_index%, jfirst_N66811%
    l_list = p_list
    l_size = jm_size_0(TouchButtonsListBuilder__uget_baseTouchInputList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_baseTouchInput = 0
    l_index = 0
    jfirst_N66811 = 1
    Repeat
        If (Not jfirst_N66811) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66811 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_baseTouchInput = jm_get_1__hI(TouchButtonsListBuilder__uget_baseTouchInputList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAllList_1__hU(l_list, jm_getList_0(l_baseTouchInput))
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
Function TouchButtonsListBuilder__m_add_1__pO%(this%, p_baseTouchInput%)
    Local l_baseTouchInput%
    l_baseTouchInput = p_baseTouchInput
    jm_add_1__hO__xBaseTouchInput(TouchButtonsListBuilder__uget_baseTouchInputList(this), l_baseTouchInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

