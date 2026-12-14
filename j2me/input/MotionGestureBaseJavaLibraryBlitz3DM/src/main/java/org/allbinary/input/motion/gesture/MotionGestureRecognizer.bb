; jpackage org.allbinary.input.motion.gesture
; jclass MotionGestureRecognizer extends Object
; jfield MotionGestureRecognizer logUtil j2seMath origin previous intermediate line motionGesturesHandler movedMotionGesturesHandler scrolledMotionGesturesHandler motionEventCircularPool
Global MotionGestureRecognizer__sinit% = 0
Function MotionGestureRecognizer__clinit%()
    If (MotionGestureRecognizer__sinit <> 0) Then
        Return 0
    EndIf
    MotionGestureRecognizer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionGestureRecognizer__initFields%(this%)
    MotionGestureRecognizer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureRecognizer__uset_j2seMath(this, J2SEMath__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureRecognizer__uset_origin(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureRecognizer__uset_previous(this, MotionGestureRecognizer__uget_origin(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureRecognizer__uset_intermediate(this, MotionGestureRecognizer__uget_origin(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureRecognizer__uset_line(this, Line__new_2(MotionGestureRecognizer__uget_origin(this), MotionGestureRecognizer__uget_origin(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionGestureRecognizer__init_1%(this%, p_id%)
    Local l_id%, l_motionGesturesHandler%, l_movedMotionGesturesHandler%, l_scrolledMotionGesturesHandler%
    Local jt_0%, l_e%, l_commonStrings%
    l_id = p_id
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureRecognizer__initFields(this)
    MotionGestureRecognizer__uset_motionEventCircularPool(this, MotionEventCircularPool__s_createPool_1__hI(l_id))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_motionGesturesHandler = BasicEventHandler__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_movedMotionGesturesHandler = l_motionGesturesHandler
    l_scrolledMotionGesturesHandler = l_motionGesturesHandler
    Repeat
        l_motionGesturesHandler = BasicMotionGesturesHandler__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_movedMotionGesturesHandler = MovedMotionGesturesHandler__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_scrolledMotionGesturesHandler = ScrolledMotionGesturesHandler__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(MotionGestureRecognizer__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureRecognizer__uset_motionGesturesHandler(this, l_motionGesturesHandler)
    MotionGestureRecognizer__uset_movedMotionGesturesHandler(this, l_movedMotionGesturesHandler)
    MotionGestureRecognizer__uset_scrolledMotionGesturesHandler(this, l_scrolledMotionGesturesHandler)
    Return 0
    Return 0
End Function
Function MotionGestureRecognizer__new_1%(p_id%)
    Local this%
    MotionGestureRecognizer__clinit()
    this = jnew(jcid_MotionGestureRecognizer, jsize_MotionGestureRecognizer)
    MotionGestureRecognizer__init_1(this, p_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionGestureRecognizer__m_processPressedMotionEvent_3__pOII%(this%, p_current%, p_deviceId%, p_button%)
    Local l_current%, l_deviceId%, l_button%, l_event%
    l_current = p_current
    l_deviceId = p_deviceId
    l_button = p_button
    MotionGestureRecognizer__uset_intermediate(this, MotionGestureRecognizer__uget_origin(this))
    MotionGestureRecognizer__uset_previous(this, MotionGestureRecognizer__uget_origin(this))
    l_event = jm_getInstance_1__hU(MotionGestureRecognizer__uget_motionEventCircularPool(this), jgetf_PRESSED(TouchMotionGestureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreviousPoint_1__hO(l_event, MotionGestureRecognizer__uget_previous(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentPoint_1__hO__xGPoint(l_event, l_current)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xMotionGestureEvent(MotionGestureRecognizer__uget_motionGesturesHandler(this), l_event)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function MotionGestureRecognizer__m_processReleasedMotionEvent_3__pOII%(this%, p_current%, p_deviceId%, p_button%)
    Local l_current%, l_deviceId%, l_button%, l_event%
    l_current = p_current
    l_deviceId = p_deviceId
    l_button = p_button
    l_event = jm_getInstance_1__hU(MotionGestureRecognizer__uget_motionEventCircularPool(this), jgetf_RELEASED(TouchMotionGestureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreviousPoint_1__hO(l_event, MotionGestureRecognizer__uget_previous(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentPoint_1__hO__xGPoint(l_event, l_current)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xMotionGestureEvent(MotionGestureRecognizer__uget_motionGesturesHandler(this), l_event)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function MotionGestureRecognizer__m_processDraggedMotionEvent_3__pOII%(this%, p_current%, p_deviceId%, p_buttonMask%)
    Local l_current%, l_deviceId%, l_buttonMask%, jt_0%, l_minimumMotionGesture%, jt_1%, l_gradient%
    Local l_absGradient%, l_conf%, l_touchMotionGestureFactory%, l_newMotionGesture%, l_diagonalToleranceHigher%
    Local l_diagonalToleranceLower%, l_event%
    l_current = p_current
    l_deviceId = p_deviceId
    l_buttonMask = p_buttonMask
    jt_0 = (MotionGestureRecognizer__uget_previous(this) = MotionGestureRecognizer__uget_origin(this))
    If Not jt_0 Then
        jt_0 = (MotionGestureRecognizer__uget_intermediate(this) = MotionGestureRecognizer__uget_origin(this))
    EndIf
    If jt_0 Then
        MotionGestureRecognizer__uset_previous(this, l_current)
        MotionGestureRecognizer__uset_intermediate(this, l_current)
        Return 0
    EndIf
    jm_setP1_1__hO(MotionGestureRecognizer__uget_line(this), MotionGestureRecognizer__uget_previous(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setP2_1__hO__xGPoint(MotionGestureRecognizer__uget_line(this), l_current)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_minimumMotionGesture = jm_getMinimumMotionGesture_0(MotionGestureConfigurationFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = (jm_abs_1__hD(MotionGestureRecognizer__uget_j2seMath(this), jm_getDeltaX_0(MotionGestureRecognizer__uget_line(this))) < l_minimumMotionGesture)
    If jt_1 Then
        jt_1 = (jm_abs_1__hD(MotionGestureRecognizer__uget_j2seMath(this), jm_getDeltaY_0(MotionGestureRecognizer__uget_line(this))) < l_minimumMotionGesture)
    EndIf
    If jt_1 Then
        MotionGestureRecognizer__uset_intermediate(this, l_current)
        Return 0
    EndIf
    l_gradient = jm_getGradient_0(MotionGestureRecognizer__uget_line(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_absGradient = jl2d(jm_abs_1__hD(MotionGestureRecognizer__uget_j2seMath(this), l_gradient))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_conf = MotionGestureConfigurationFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_touchMotionGestureFactory = TouchMotionGestureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newMotionGesture = jgetf_NO_MOTION(l_touchMotionGestureFactory)
    l_diagonalToleranceHigher = 1094713344
    l_diagonalToleranceLower = 1094713344
    If (jm_isDiagonalMotionGestureAllowed_0(l_conf) <> 0) Then
        l_diagonalToleranceHigher = jl2d(((90 - jm_getDiagonalTolerance_0(l_conf))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_diagonalToleranceLower = jl2d(jm_getDiagonalTolerance_0(l_conf))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jf(l_absGradient) > jf(Math__s_tan_1(Math__s_toRadians_1(l_diagonalToleranceHigher)))) Then
        If (jf(jm_getDeltaY_0(MotionGestureRecognizer__uget_line(this))) > jf(0)) Then
            l_newMotionGesture = jgetf_UP(l_touchMotionGestureFactory)
        Else
            l_newMotionGesture = jgetf_DOWN(l_touchMotionGestureFactory)
        EndIf
    Else
        If (jf(l_absGradient) < jf(Math__s_tan_1(Math__s_toRadians_1(l_diagonalToleranceLower)))) Then
            If (jf(jm_getDeltaX_0(MotionGestureRecognizer__uget_line(this))) > jf(0)) Then
                l_newMotionGesture = jgetf_LEFT(l_touchMotionGestureFactory)
            Else
                l_newMotionGesture = jgetf_RIGHT(l_touchMotionGestureFactory)
            EndIf
        Else
            If (jf(l_gradient) > jf(0)) Then
                If (jf(jm_getDeltaX_0(MotionGestureRecognizer__uget_line(this))) > jf(0)) Then
                    l_newMotionGesture = jgetf_DIAGONAL_UP_LEFT(l_touchMotionGestureFactory)
                Else
                    l_newMotionGesture = jgetf_DIAGONAL_DOWN_RIGHT(l_touchMotionGestureFactory)
                EndIf
            Else
                If (jf(jm_getDeltaX_0(MotionGestureRecognizer__uget_line(this))) > jf(0)) Then
                    l_newMotionGesture = jgetf_DIAGONAL_DOWN_LEFT(l_touchMotionGestureFactory)
                Else
                    l_newMotionGesture = jgetf_DIAGONAL_UP_RIGHT(l_touchMotionGestureFactory)
                EndIf
            EndIf
        EndIf
    EndIf
    MotionGestureRecognizer__uset_previous(this, l_current)
    MotionGestureRecognizer__uset_intermediate(this, l_current)
    l_event = jm_getInstance_1__hO__xMotionGestureInput(MotionGestureRecognizer__uget_motionEventCircularPool(this), l_newMotionGesture)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreviousPoint_1__hO(l_event, MotionGestureRecognizer__uget_previous(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentPoint_1__hO__xGPoint(l_event, l_current)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xMotionGestureEvent(MotionGestureRecognizer__uget_motionGesturesHandler(this), l_event)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function MotionGestureRecognizer__m_processMovedMotionEvent_3__pOII%(this%, p_current%, p_deviceId%, p_button%)
    Local l_current%, l_deviceId%, l_button%, l_event%
    l_current = p_current
    l_deviceId = p_deviceId
    l_button = p_button
    l_event = jm_getInstance_1__hU(MotionGestureRecognizer__uget_motionEventCircularPool(this), jgetf_NO_MOTION(TouchMotionGestureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreviousPoint_1__hO(l_event, MotionGestureRecognizer__uget_previous(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentPoint_1__hO__xGPoint(l_event, l_current)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xMotionGestureEvent(MotionGestureRecognizer__uget_movedMotionGesturesHandler(this), l_event)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function MotionGestureRecognizer__m_processScrolledMotionEvent_3__pOII%(this%, p_current%, p_deviceId%, p_button%)
    Local l_current%, l_deviceId%, l_button%, l_touchMotionGestureFactory%, l_newMotionGesture%
    Local l_event%
    l_current = p_current
    l_deviceId = p_deviceId
    l_button = p_button
    l_touchMotionGestureFactory = TouchMotionGestureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newMotionGesture = jgetf_NO_MOTION(l_touchMotionGestureFactory)
    If (l_button > 0) Then
        l_newMotionGesture = jgetf_SCROLL_UP(l_touchMotionGestureFactory)
    ElseIf (l_button < 0) Then
        l_newMotionGesture = jgetf_SCROLL_DOWN(l_touchMotionGestureFactory)
    EndIf
    l_event = jm_getInstance_1__hO__xMotionGestureInput(MotionGestureRecognizer__uget_motionEventCircularPool(this), l_newMotionGesture)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreviousPoint_1__hO(l_event, MotionGestureRecognizer__uget_previous(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentPoint_1__hO__xGPoint(l_event, l_current)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xMotionGestureEvent(MotionGestureRecognizer__uget_scrolledMotionGesturesHandler(this), l_event)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function MotionGestureRecognizer__m_getMotionGesturesHandler_0%(this%)
    Return MotionGestureRecognizer__uget_motionGesturesHandler(this)
    Return 0
    Return 0
End Function

