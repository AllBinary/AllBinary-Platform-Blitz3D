; jpackage org.allbinary.input.motion.gesture.configuration
; jclass MotionGestureConfiguration extends Object
; jfield MotionGestureConfiguration diagonalMotionGestureAllowed diagonalTolerance minimumMotionGesture button color executingActions mouseButtonMask activeCommands
Global MotionGestureConfiguration__sinit% = 0
Function MotionGestureConfiguration__clinit%()
    If (MotionGestureConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    MotionGestureConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__initFields%(this%)
    MotionGestureConfiguration__uset_diagonalMotionGestureAllowed(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureConfiguration__uset_diagonalTolerance(this, 7)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureConfiguration__uset_minimumMotionGesture(this, 9)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureConfiguration__uset_button(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureConfiguration__uset_color(this, jgetf_BLUE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureConfiguration__uset_executingActions(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureConfiguration__uset_mouseButtonMask(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureConfiguration__uset_activeCommands(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureConfiguration__initFields(this)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__new_0%()
    Local this%
    MotionGestureConfiguration__clinit()
    this = jnew(jcid_MotionGestureConfiguration, jsize_MotionGestureConfiguration)
    MotionGestureConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionGestureConfiguration__m_addMotionGestureAction_2__pOO%(this%, p_list%, p_commandAction%)
    Local l_list%, l_commandAction%
    l_list = p_list
    l_commandAction = p_commandAction
    jm_add_1__hO__xMotionGestureToMotionGestureActionAssociation(MotionGestureConfiguration__uget_activeCommands(this), MotionGestureToMotionGestureActionAssociation__new_2(l_list, l_commandAction))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_clearMotionGestureAction_0%(this%)
    jm_clear_0(MotionGestureConfiguration__uget_activeCommands(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_getAssociateCommandActionsList_0%(this%)
    Return MotionGestureConfiguration__uget_activeCommands(this)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_isDiagonalMotionGestureAllowed_0%(this%)
    Return MotionGestureConfiguration__uget_diagonalMotionGestureAllowed(this)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_isExecutingActionsAllowed_0%(this%)
    Return MotionGestureConfiguration__uget_executingActions(this)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_setExecutingActionsAllowed_1__pZ%(this%, p_executingActionAllowed%)
    Local l_executingActionAllowed%
    l_executingActionAllowed = p_executingActionAllowed
    MotionGestureConfiguration__uset_executingActions(this, l_executingActionAllowed)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_setDiagonalMotionGestureAllowed_1__pZ%(this%, p_diagonalMotionGestureAllowed%)
    Local l_diagonalMotionGestureAllowed%
    l_diagonalMotionGestureAllowed = p_diagonalMotionGestureAllowed
    MotionGestureConfiguration__uset_diagonalMotionGestureAllowed(this, l_diagonalMotionGestureAllowed)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_getDiagonalTolerance_0%(this%)
    Return MotionGestureConfiguration__uget_diagonalTolerance(this)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_setDiagonalTolerance_1__pI%(this%, p_diagonalTolerance%)
    Local l_diagonalTolerance%
    l_diagonalTolerance = p_diagonalTolerance
    MotionGestureConfiguration__uset_diagonalTolerance(this, l_diagonalTolerance)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_getMinimumMotionGesture_0%(this%)
    Return MotionGestureConfiguration__uget_minimumMotionGesture(this)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_setMinimumMotionGesture_1__pI%(this%, p_minimumMotionGesture%)
    Local l_minimumMotionGesture%
    l_minimumMotionGesture = p_minimumMotionGesture
    MotionGestureConfiguration__uset_minimumMotionGesture(this, l_minimumMotionGesture)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_getButton_0%(this%)
    Return MotionGestureConfiguration__uget_button(this)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_setButton_1__pS%(this%, p_button%)
    Local l_button%
    l_button = p_button
    MotionGestureConfiguration__uset_button(this, l_button)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_getColor_0%(this%)
    Return MotionGestureConfiguration__uget_color(this)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_setColor_1__pO%(this%, p_color%)
    Local l_color%
    l_color = p_color
    MotionGestureConfiguration__uset_color(this, l_color)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_getMouseButtonMask_0%(this%)
    Return MotionGestureConfiguration__uget_mouseButtonMask(this)
    Return 0
    Return 0
End Function
Function MotionGestureConfiguration__m_setMouseButtonMask_1__pI%(this%, p_mouseButtonMask%)
    Local l_mouseButtonMask%
    l_mouseButtonMask = p_mouseButtonMask
    MotionGestureConfiguration__uset_mouseButtonMask(this, l_mouseButtonMask)
    Return 0
    Return 0
End Function

