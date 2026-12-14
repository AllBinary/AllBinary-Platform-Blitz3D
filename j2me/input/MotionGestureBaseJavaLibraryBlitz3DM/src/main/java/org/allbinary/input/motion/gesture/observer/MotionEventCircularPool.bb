; jpackage org.allbinary.input.motion.gesture.observer
; jclass MotionEventCircularPool extends Object
; jfield MotionEventCircularPool MIN eventPool
Global MotionEventCircularPool__sinit% = 0
Function MotionEventCircularPool__clinit%()
    If (MotionEventCircularPool__sinit <> 0) Then
        Return 0
    EndIf
    MotionEventCircularPool__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionEventCircularPool__initFields%(this%)
    MotionEventCircularPool__uset_MIN(this, jm_getId_0(jgetf_LAST_MOTION(TouchMotionGestureFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionEventCircularPool__uset_eventPool(this, AllBinaryEventCircularPool__new_1((((jgetf_MAX(InputFactory__s_getInstance_0()) - 1)) - MotionEventCircularPool__uget_MIN(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionEventCircularPool__s_createPool_1__pI%(p_id%)
    Local l_id%
    MotionEventCircularPool__clinit()
    l_id = p_id
    Return MotionEventCircularPool__new_1(l_id)
    Return 0
    Return 0
End Function
Function MotionEventCircularPool__init_1%(this%, p_id%)
    Local l_id%
    l_id = p_id
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionEventCircularPool__initFields(this)
    jm_initAllBinaryEventCircularPool_1__hO__xMotionEventFactory(MotionEventCircularPool__uget_eventPool(this), MotionEventFactory__new_2(MotionEventCircularPool__uget_eventPool(this), l_id))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionEventCircularPool__new_1%(p_id%)
    Local this%
    MotionEventCircularPool__clinit()
    this = jnew(jcid_MotionEventCircularPool, jsize_MotionEventCircularPool)
    MotionEventCircularPool__init_1(this, p_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionEventCircularPool__m_getInstance_1__pO%(this%, p_motionGestureInput%)
    Local l_motionGestureInput%
    l_motionGestureInput = p_motionGestureInput
    Return jm_getInstance_1__hI(MotionEventCircularPool__uget_eventPool(this), (jm_getId_0(l_motionGestureInput) - MotionEventCircularPool__uget_MIN(this)))
    Return 0
    Return 0
End Function

