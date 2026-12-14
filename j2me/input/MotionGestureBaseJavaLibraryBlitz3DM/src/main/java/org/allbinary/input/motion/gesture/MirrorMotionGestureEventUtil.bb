; jpackage org.allbinary.input.motion.gesture
; jclass MirrorMotionGestureEventUtil extends Object
; jfield MirrorMotionGestureEventUtil motionEventCircularPool
Global MirrorMotionGestureEventUtil__sinit% = 0
Global MirrorMotionGestureEventUtil__sv_instance% = 0
Function MirrorMotionGestureEventUtil__sget_instance%()
    MirrorMotionGestureEventUtil__clinit()
    Return MirrorMotionGestureEventUtil__sv_instance
    Return 0
End Function
Function MirrorMotionGestureEventUtil__sset_instance%(v%)
    MirrorMotionGestureEventUtil__clinit()
    MirrorMotionGestureEventUtil__sv_instance = v
    Return v
    Return 0
End Function
Function MirrorMotionGestureEventUtil__clinit%()
    If (MirrorMotionGestureEventUtil__sinit <> 0) Then
        Return 0
    EndIf
    MirrorMotionGestureEventUtil__sinit = 1
    Object__clinit()
    MirrorMotionGestureEventUtil__sv_instance = MirrorMotionGestureEventUtil__new_0()
    Return 0
    Return 0
End Function
Function MirrorMotionGestureEventUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function MirrorMotionGestureEventUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorMotionGestureEventUtil__initFields(this)
    MirrorMotionGestureEventUtil__uset_motionEventCircularPool(this, MotionEventCircularPool__s_createPool_1__hI(Integer__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MirrorMotionGestureEventUtil__new_0%()
    Local this%
    MirrorMotionGestureEventUtil__clinit()
    this = jnew(jcid_MirrorMotionGestureEventUtil, jsize_MirrorMotionGestureEventUtil)
    MirrorMotionGestureEventUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorMotionGestureEventUtil__m_mirrorVerticle_2__pOI%(this%, p_motionGestureEvent%, p_halfWidth%)
    Local l_motionGestureEvent%, l_halfWidth%, l_event%, l_previousNewX%, l_currentNewX%, l_pointFactory%
    Local l_mirroredPreviousPoint%, l_mirroredCurrentPoint%
    l_motionGestureEvent = p_motionGestureEvent
    l_halfWidth = p_halfWidth
    l_event = jm_getInstance_1__hU(MirrorMotionGestureEventUtil__uget_motionEventCircularPool(this), jm_getMotionGesture_0(l_motionGestureEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_previousNewX = jm_getNewX_2__hII(this, jm_getX_0(jm_getPreviousPoint_0(l_motionGestureEvent)), l_halfWidth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_currentNewX = jm_getNewX_2__hII(this, jm_getX_0(jm_getCurrentPoint_0(l_motionGestureEvent)), l_halfWidth)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_mirroredPreviousPoint = jm_createXY_2__hII(l_pointFactory, l_previousNewX, jm_getY_0(jm_getPreviousPoint_0(l_motionGestureEvent)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_mirroredCurrentPoint = jm_createXY_2__hII(l_pointFactory, l_currentNewX, jm_getY_0(jm_getCurrentPoint_0(l_motionGestureEvent)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreviousPoint_1__hO__xGPoint(l_event, l_mirroredPreviousPoint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCurrentPoint_1__hO__xGPoint(l_event, l_mirroredCurrentPoint)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_event
    Return 0
    Return 0
End Function
Function MirrorMotionGestureEventUtil__m_getNewX_2__pII%(this%, p_x%, p_halfWidth%)
    Local l_x%, l_halfWidth%, l_newX%
    l_x = p_x
    l_halfWidth = p_halfWidth
    l_newX = 0
    If (l_x > l_halfWidth) Then
        l_newX = (l_halfWidth - ((l_x - l_halfWidth)))
    Else
        l_newX = (l_halfWidth + ((l_halfWidth - l_x)))
    EndIf
    Return l_newX
    Return 0
    Return 0
End Function
Function MirrorMotionGestureEventUtil__s_getInstance_0%()
    MirrorMotionGestureEventUtil__clinit()
    Return MirrorMotionGestureEventUtil__sget_instance()
    Return 0
    Return 0
End Function

