; jpackage org.allbinary.input.motion
; jclass GestureOnlyMotionRecognizer extends MotionRecognizer
; jfield GestureOnlyMotionRecognizer motionGestureRecognizer id
Global GestureOnlyMotionRecognizer__sinit% = 0
Global GestureOnlyMotionRecognizer__sv_index% = 0
Function GestureOnlyMotionRecognizer__sget_index%()
    GestureOnlyMotionRecognizer__clinit()
    Return GestureOnlyMotionRecognizer__sv_index
    Return 0
End Function
Function GestureOnlyMotionRecognizer__sset_index%(v%)
    GestureOnlyMotionRecognizer__clinit()
    GestureOnlyMotionRecognizer__sv_index = v
    Return v
    Return 0
End Function
Global GestureOnlyMotionRecognizer__sv_pointCircularPool% = 0
Function GestureOnlyMotionRecognizer__sget_pointCircularPool%()
    GestureOnlyMotionRecognizer__clinit()
    Return GestureOnlyMotionRecognizer__sv_pointCircularPool
    Return 0
End Function
Function GestureOnlyMotionRecognizer__sset_pointCircularPool%(v%)
    GestureOnlyMotionRecognizer__clinit()
    GestureOnlyMotionRecognizer__sv_pointCircularPool = v
    Return v
    Return 0
End Function
Function GestureOnlyMotionRecognizer__clinit%()
    If (GestureOnlyMotionRecognizer__sinit <> 0) Then
        Return 0
    EndIf
    GestureOnlyMotionRecognizer__sinit = 1
    MotionRecognizer__clinit()
    GestureOnlyMotionRecognizer__sv_index = 0
    GestureOnlyMotionRecognizer__sv_pointCircularPool = GPointCircularPool__new_1(40)
    Return 0
    Return 0
End Function
Function GestureOnlyMotionRecognizer__initFields%(this%)
    Return 0
    Return 0
End Function
Function GestureOnlyMotionRecognizer__init_0%(this%)
    MotionRecognizer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GestureOnlyMotionRecognizer__initFields(this)
    GestureOnlyMotionRecognizer__uset_id(this, (GestureOnlyMotionRecognizer__sset_index((GestureOnlyMotionRecognizer__sget_index() + 1)) - 1))
    GestureOnlyMotionRecognizer__uset_motionGestureRecognizer(this, MotionGestureRecognizer__new_1(GestureOnlyMotionRecognizer__uget_id(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GestureOnlyMotionRecognizer__new_0%()
    Local this%
    GestureOnlyMotionRecognizer__clinit()
    this = jnew(jcid_GestureOnlyMotionRecognizer, jsize_GestureOnlyMotionRecognizer)
    GestureOnlyMotionRecognizer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GestureOnlyMotionRecognizer__m_processStartMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%, l_point%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    l_point = jm_getNextInstance_0(GestureOnlyMotionRecognizer__sget_pointCircularPool())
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
    jm_processPressedMotionEvent_3__hOII__xCustomGPoint_int_int(GestureOnlyMotionRecognizer__uget_motionGestureRecognizer(this), l_point, l_deviceId, l_modifiers)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GestureOnlyMotionRecognizer__m_processEndMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%, l_point%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    l_point = jm_getNextInstance_0(GestureOnlyMotionRecognizer__sget_pointCircularPool())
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
    jm_processReleasedMotionEvent_3__hOII__xCustomGPoint_int_int(GestureOnlyMotionRecognizer__uget_motionGestureRecognizer(this), l_point, l_deviceId, l_modifiers)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GestureOnlyMotionRecognizer__m_processDraggedMotionEvent_4__pIIII%(this%, p_x%, p_y%, p_deviceId%, p_modifiers%)
    Local l_x%, l_y%, l_deviceId%, l_modifiers%, l_point%
    l_x = p_x
    l_y = p_y
    l_deviceId = p_deviceId
    l_modifiers = p_modifiers
    l_point = jm_getNextInstance_0(GestureOnlyMotionRecognizer__sget_pointCircularPool())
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
    jm_processDraggedMotionEvent_3__hOII__xCustomGPoint_int_int(GestureOnlyMotionRecognizer__uget_motionGestureRecognizer(this), l_point, l_deviceId, l_modifiers)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

