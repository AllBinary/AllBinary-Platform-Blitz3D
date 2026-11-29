; jpackage org.allbinary.graphics.form.item
; jclass LimitCommandsVisitor extends Visitor
; jfield LimitCommandsVisitor isNotSmallDisplay
Global LimitCommandsVisitor__sinit% = 0
Function LimitCommandsVisitor__clinit%()
    If (LimitCommandsVisitor__sinit <> 0) Then
        Return 0
    EndIf
    LimitCommandsVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function LimitCommandsVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function LimitCommandsVisitor__init_0%(this%)
    Local l_displayInfo%, jt_0%, jt_1%, jt_2%, jt_3%
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LimitCommandsVisitor__initFields(this)
    l_displayInfo = DisplayInfoSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_3 = this
    jt_0 = (jm_isPortrait_0(l_displayInfo) <> 0)
    If jt_0 Then
        jt_0 = (jm_getLastHeight_0(l_displayInfo) > jgetf_SMALL_WIDTH(ScreenInfo__s_getInstance_0()))
    EndIf
    jt_2 = (jt_0)
    If Not jt_2 Then
        jt_1 = (jm_isPortrait_0(l_displayInfo) = 0)
        If jt_1 Then
            jt_1 = (jm_getLastHeight_0(l_displayInfo) > jgetf_SMALL_HEIGHT(ScreenInfo__s_getInstance_0()))
        EndIf
        jt_2 = (jt_1)
    EndIf
    LimitCommandsVisitor__uset_isNotSmallDisplay(jt_3, jt_2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LimitCommandsVisitor__new_0%()
    Local this%
    LimitCommandsVisitor__clinit()
    this = jnew(jcid_LimitCommandsVisitor, jsize_LimitCommandsVisitor)
    LimitCommandsVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LimitCommandsVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_command%, l_booleanFactory%, jt_0%, jt_1%, jt_2%
    l_anyType = p_anyType
    l_command = l_anyType
    l_booleanFactory = BooleanFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (LimitCommandsVisitor__uget_isNotSmallDisplay(this) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_getPriority_0(l_command) = 1)
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (l_command = jgetf_EXIT_COMMAND(GameCommandsFactory__s_getInstance_0()))
    EndIf
    jt_2 = jt_1
    If Not jt_2 Then
        jt_2 = (l_command = jgetf_EXIT_WITHOUT_PROGRESS_COMMAND(GameCommandsFactory__s_getInstance_0()))
    EndIf
    If jt_2 Then
        Return jgetf_TRUE(l_booleanFactory)
    Else
        Return jgetf_FALSE(l_booleanFactory)
    EndIf
    Return 0
    Return 0
End Function

