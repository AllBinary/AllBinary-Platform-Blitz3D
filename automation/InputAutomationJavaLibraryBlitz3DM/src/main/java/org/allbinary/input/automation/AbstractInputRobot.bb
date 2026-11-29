; jpackage org.allbinary.input.automation
; jclass AbstractInputRobot extends Object
; jfield AbstractInputRobot logUtil helpSet
Global AbstractInputRobot__sinit% = 0
Function AbstractInputRobot__clinit%()
    If (AbstractInputRobot__sinit <> 0) Then
        Return 0
    EndIf
    AbstractInputRobot__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbstractInputRobot__initFields%(this%)
    AbstractInputRobot__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputRobot__init_1%(this%, p_helpSet%)
    Local l_helpSet%
    l_helpSet = p_helpSet
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbstractInputRobot__initFields(this)
    jm_setHelpSet_1__hO(this, l_helpSet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputRobot__new_1%(p_helpSet%)
    Local this%
    AbstractInputRobot__clinit()
    this = jnew(jcid_AbstractInputRobot, jsize_AbstractInputRobot)
    AbstractInputRobot__init_1(this, p_helpSet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbstractInputRobot__m_getHelpSet_0%(this%)
    Return AbstractInputRobot__uget_helpSet(this)
    Return 0
    Return 0
End Function
Function AbstractInputRobot__m_mouseMove_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    jm_mouseMove_2__hII(this, jgetf_x(l_point), jgetf_y(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(AbstractInputRobot__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_c541dc0c28290150), jr_strOfLong(jgetf_x(l_point))), jr_str(jls_124b91c92029e836)), jr_strOfLong(jgetf_y(l_point))), this, jr_str(jls_98ca9f3370b92010))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputRobot__m_mouseMoveToTarget_3__pOOO%(this%, p_rectangle%, p_x%, p_y%)
    Local l_rectangle%, l_x%, l_y%, l_point%
    l_rectangle = p_rectangle
    l_x = p_x
    l_y = p_y
    l_point = PointHelper__s_getCenterPoint_1__hO(l_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_mouseMove_2__hUU(this, (jgetf_x(l_point) + l_x), (jgetf_y(l_point) + l_y))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(AbstractInputRobot__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_c541dc0c28290150), jr_strOfLong(jgetf_x(l_point))), jr_str(jls_124b91c92029e836)), jr_strOfLong(jgetf_y(l_point))), jr_str(jls_93ba7cbdeaa9bb10)), jr_strOf(l_rectangle)), this, jr_str(jls_50020616f62c20a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputRobot__m_mouseMoveToTarget_1__pO%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    jm_mouseMoveToTarget_3__hOII(this, l_rectangle, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputRobot__m_mouseMove_2__pOO%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputRobot__m_setHelpSet_1__pO%(this%, p_helpSet%)
    Local l_helpSet%
    l_helpSet = p_helpSet
    AbstractInputRobot__uset_helpSet(this, l_helpSet)
    Return 0
    Return 0
End Function
; jstr jls_124b91c92029e836 " y: "
; jstr jls_50020616f62c20a9 "moveMouseToTarget"
; jstr jls_93ba7cbdeaa9bb10 " in the middle of: "
; jstr jls_98ca9f3370b92010 "moveMouse"
; jstr jls_c541dc0c28290150 "Moved Mouse To: x: "

