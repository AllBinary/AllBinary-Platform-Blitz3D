; jpackage org.allbinary.input.motion
; jclass AllMotionRecognizer extends MotionRecognizer
; jfield AllMotionRecognizer logUtil motionGestureRecognizer touchButtonProcessing touchButtonRecognizer id lastX lastY
Global AllMotionRecognizer__sinit% = 0
Global AllMotionRecognizer__sv_index% = 0
Function AllMotionRecognizer__sget_index%()
    AllMotionRecognizer__clinit()
    Return AllMotionRecognizer__sv_index
    Return 0
End Function
Function AllMotionRecognizer__sset_index%(v%)
    AllMotionRecognizer__clinit()
    AllMotionRecognizer__sv_index = v
    Return v
    Return 0
End Function
Global AllMotionRecognizer__sv_pointCircularPool% = 0
Function AllMotionRecognizer__sget_pointCircularPool%()
    AllMotionRecognizer__clinit()
    Return AllMotionRecognizer__sv_pointCircularPool
    Return 0
End Function
Function AllMotionRecognizer__sset_pointCircularPool%(v%)
    AllMotionRecognizer__clinit()
    AllMotionRecognizer__sv_pointCircularPool = v
    Return v
    Return 0
End Function
Function AllMotionRecognizer__clinit%()
    If (AllMotionRecognizer__sinit <> 0) Then
        Return 0
    EndIf
    AllMotionRecognizer__sinit = 1
    MotionRecognizer__clinit()
    AllMotionRecognizer__sv_index = 0
    AllMotionRecognizer__sv_pointCircularPool = GPointCircularPool__new_1(40)
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__initFields%(this%)
    AllMotionRecognizer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllMotionRecognizer__uset_touchButtonProcessing(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__init_0%(this%)
    MotionRecognizer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllMotionRecognizer__initFields(this)
    AllMotionRecognizer__uset_id(this, (AllMotionRecognizer__sset_index((AllMotionRecognizer__sget_index() + 1)) - 1))
    AllMotionRecognizer__uset_motionGestureRecognizer(this, MotionGestureRecognizer__new_1(AllMotionRecognizer__uget_id(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllMotionRecognizer__uset_touchButtonRecognizer(this, TouchButtonRecognizer__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__new_0%()
    Local this%
    AllMotionRecognizer__clinit()
    this = jnew(jcid_AllMotionRecognizer, jsize_AllMotionRecognizer)
    AllMotionRecognizer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllMotionRecognizer__m_processStartMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%, l_point%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    If (jm_pressTouchButtonInput_3__hIII(AllMotionRecognizer__uget_touchButtonRecognizer(this), l_x, l_y, l_deviceId) <> 0) Then
        AllMotionRecognizer__uset_touchButtonProcessing(this, 1)
    EndIf
    If (AllMotionRecognizer__uget_touchButtonProcessing(this) = 0) Then
        l_point = jm_getNextInstance_0(AllMotionRecognizer__sget_pointCircularPool())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setX_1__hI(l_point, l_x)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setY_1__hI(l_point, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_processPressedMotionEvent_3__hOII__xCustomGPoint_int_int(AllMotionRecognizer__uget_motionGestureRecognizer(this), l_point, l_deviceId, l_modifiers)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__m_processEndMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%, l_point%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    If (jm_releaseTouchButtonInput_3__hIII(AllMotionRecognizer__uget_touchButtonRecognizer(this), l_x, l_y, l_deviceId) <> 0) Then
    EndIf
    If (AllMotionRecognizer__uget_touchButtonProcessing(this) = 0) Then
        l_point = jm_getNextInstance_0(AllMotionRecognizer__sget_pointCircularPool())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setX_1__hI(l_point, l_x)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setY_1__hI(l_point, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_processReleasedMotionEvent_3__hOII__xCustomGPoint_int_int(AllMotionRecognizer__uget_motionGestureRecognizer(this), l_point, l_deviceId, l_modifiers)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (AllMotionRecognizer__uget_touchButtonProcessing(this) <> 0) Then
        AllMotionRecognizer__uset_touchButtonProcessing(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__m_processDraggedMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%, l_point%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    If (AllMotionRecognizer__uget_touchButtonProcessing(this) <> 0) Then
        jm_pressTouchButtonInput_3__hIII(AllMotionRecognizer__uget_touchButtonRecognizer(this), l_x, l_y, l_deviceId)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (AllMotionRecognizer__uget_touchButtonProcessing(this) = 0) Then
        l_point = jm_getNextInstance_0(AllMotionRecognizer__sget_pointCircularPool())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setX_1__hI(l_point, l_x)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setY_1__hI(l_point, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_processDraggedMotionEvent_3__hOII__xCustomGPoint_int_int(AllMotionRecognizer__uget_motionGestureRecognizer(this), l_point, l_deviceId, l_modifiers)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__m_processMovedMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%, jt_0%, l_point%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    jt_0 = (l_x <> AllMotionRecognizer__uget_lastX(this))
    If Not jt_0 Then
        jt_0 = (l_y <> AllMotionRecognizer__uget_lastY(this))
    EndIf
    If jt_0 Then
        AllMotionRecognizer__uset_lastX(this, l_x)
        AllMotionRecognizer__uset_lastY(this, l_y)
        l_point = jm_getNextInstance_0(AllMotionRecognizer__sget_pointCircularPool())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setX_1__hI(l_point, l_x)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setY_1__hI(l_point, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_processMovedMotionEvent_3__hOII__xCustomGPoint_int_int(AllMotionRecognizer__uget_motionGestureRecognizer(this), l_point, l_deviceId, l_modifiers)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__m_processScrolledMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%, l_point%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    l_point = jm_getNextInstance_0(AllMotionRecognizer__sget_pointCircularPool())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setX_1__hI(l_point, l_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setY_1__hI(l_point, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processScrolledMotionEvent_3__hOII__xCustomGPoint_int_int(AllMotionRecognizer__uget_motionGestureRecognizer(this), l_point, l_deviceId, l_modifiers)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllMotionRecognizer__m_getMotionGestureRecognizer_0%(this%)
    Return AllMotionRecognizer__uget_motionGestureRecognizer(this)
    Return 0
    Return 0
End Function

