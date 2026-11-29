; jpackage org.allbinary.input.motion.gesture
; jclass MotionGestureToMotionGestureActionAssociation extends Object
; jfield MotionGestureToMotionGestureActionAssociation list motionGestureAction
Global MotionGestureToMotionGestureActionAssociation__sinit% = 0
Function MotionGestureToMotionGestureActionAssociation__clinit%()
    If (MotionGestureToMotionGestureActionAssociation__sinit <> 0) Then
        Return 0
    EndIf
    MotionGestureToMotionGestureActionAssociation__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionGestureToMotionGestureActionAssociation__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionGestureToMotionGestureActionAssociation__init_2%(this%, p_list%, p_commandAction%)
    Local l_list%, l_commandAction%
    l_list = p_list
    l_commandAction = p_commandAction
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureToMotionGestureActionAssociation__initFields(this)
    MotionGestureToMotionGestureActionAssociation__uset_list(this, l_list)
    MotionGestureToMotionGestureActionAssociation__uset_motionGestureAction(this, l_commandAction)
    Return 0
    Return 0
End Function
Function MotionGestureToMotionGestureActionAssociation__new_2%(p_list%, p_commandAction%)
    Local this%
    MotionGestureToMotionGestureActionAssociation__clinit()
    this = jnew(jcid_MotionGestureToMotionGestureActionAssociation, jsize_MotionGestureToMotionGestureActionAssociation)
    MotionGestureToMotionGestureActionAssociation__init_2(this, p_list, p_commandAction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionGestureToMotionGestureActionAssociation__m_getMotionGesture_0%(this%)
    Return MotionGestureToMotionGestureActionAssociation__uget_list(this)
    Return 0
    Return 0
End Function
Function MotionGestureToMotionGestureActionAssociation__m_setMotionGestures_1__pO%(this%, p_list%)
    Local l_list%
    l_list = p_list
    MotionGestureToMotionGestureActionAssociation__uset_list(this, l_list)
    Return 0
    Return 0
End Function
Function MotionGestureToMotionGestureActionAssociation__m_getCommandAction_0%(this%)
    Return MotionGestureToMotionGestureActionAssociation__uget_motionGestureAction(this)
    Return 0
    Return 0
End Function
Function MotionGestureToMotionGestureActionAssociation__m_setMotionGestureAction_1__pO%(this%, p_commandAction%)
    Local l_commandAction%
    l_commandAction = p_commandAction
    MotionGestureToMotionGestureActionAssociation__uset_motionGestureAction(this, l_commandAction)
    Return 0
    Return 0
End Function
Function MotionGestureToMotionGestureActionAssociation__m_isMotionGestureArrayEquals_1__pO%(this%, p_aList%)
    Local l_aList%, l_size%, l_i%, jfirst_N67100%
    l_aList = p_aList
    l_size = jm_size_0(l_aList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(MotionGestureToMotionGestureActionAssociation__uget_list(this)) <> l_size) Then
        Return 0
    EndIf
    l_i = (l_size - 1)
    jfirst_N67100 = 1
    Repeat
        If (Not jfirst_N67100) Then
            l_i = (l_i - 1)
        EndIf
        jfirst_N67100 = 0
        If (Not (l_i >= 0)) Then
            Exit
        EndIf
        If (jr_aget(jgetf_objectArray(l_aList), l_i) <> jr_aget(jgetf_objectArray(MotionGestureToMotionGestureActionAssociation__uget_list(this)), l_i)) Then
            Return 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function

