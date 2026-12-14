; jpackage org.allbinary.input.motion.gesture.observer
; jclass MotionGestureEvent extends AllBinaryEventObject
; jfield MotionGestureEvent motionGesture id previousPoint currentPoint commonLabels
Global MotionGestureEvent__sinit% = 0
Global MotionGestureEvent__sv_PREVIOUS% = 0
Function MotionGestureEvent__sget_PREVIOUS%()
    MotionGestureEvent__clinit()
    Return MotionGestureEvent__sv_PREVIOUS
    Return 0
End Function
Function MotionGestureEvent__sset_PREVIOUS%(v%)
    MotionGestureEvent__clinit()
    MotionGestureEvent__sv_PREVIOUS = v
    Return v
    Return 0
End Function
Global MotionGestureEvent__sv_HASHCODE% = 0
Function MotionGestureEvent__sget_HASHCODE%()
    MotionGestureEvent__clinit()
    Return MotionGestureEvent__sv_HASHCODE
    Return 0
End Function
Function MotionGestureEvent__sset_HASHCODE%(v%)
    MotionGestureEvent__clinit()
    MotionGestureEvent__sv_HASHCODE = v
    Return v
    Return 0
End Function
Function MotionGestureEvent__clinit%()
    If (MotionGestureEvent__sinit <> 0) Then
        Return 0
    EndIf
    MotionGestureEvent__sinit = 1
    AllBinaryEventObject__clinit()
    MotionGestureEvent__sv_PREVIOUS = jr_str(jls_84cb7555c9375861)
    MotionGestureEvent__sv_HASHCODE = jr_str(jls_d6bb59e47f8454be)
    Return 0
    Return 0
End Function
Function MotionGestureEvent__initFields%(this%)
    MotionGestureEvent__uset_motionGesture(this, jgetf_NO_MOTION(TouchMotionGestureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureEvent__uset_previousPoint(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureEvent__uset_currentPoint(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureEvent__uset_commonLabels(this, CommonLabels__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionGestureEvent__init_3%(this%, p_source%, p_id%, p_motionGesture%)
    Local l_source%, l_id%, l_motionGesture%
    l_source = p_source
    l_id = p_id
    l_motionGesture = p_motionGesture
    AllBinaryEventObject__init_1(this, l_source)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionGestureEvent__initFields(this)
    MotionGestureEvent__uset_id(this, l_id)
    jm_setMotionGesture_1__hO__xMotionGestureInput(this, l_motionGesture)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionGestureEvent__new_3%(p_source%, p_id%, p_motionGesture%)
    Local this%
    MotionGestureEvent__clinit()
    this = jnew(jcid_MotionGestureEvent, jsize_MotionGestureEvent)
    MotionGestureEvent__init_3(this, p_source, p_id, p_motionGesture)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionGestureEvent__m_getMotionGesture_0%(this%)
    Return MotionGestureEvent__uget_motionGesture(this)
    Return 0
    Return 0
End Function
Function MotionGestureEvent__m_setMotionGesture_1__pO%(this%, p_motionGesture%)
    Local l_motionGesture%
    l_motionGesture = p_motionGesture
    MotionGestureEvent__uset_motionGesture(this, l_motionGesture)
    Return 0
    Return 0
End Function
Function MotionGestureEvent__m_getPreviousPoint_0%(this%)
    Return MotionGestureEvent__uget_previousPoint(this)
    Return 0
    Return 0
End Function
Function MotionGestureEvent__m_setPreviousPoint_1__pO%(this%, p_previousPoint%)
    Local l_previousPoint%
    l_previousPoint = p_previousPoint
    MotionGestureEvent__uset_previousPoint(this, l_previousPoint)
    Return 0
    Return 0
End Function
Function MotionGestureEvent__m_getCurrentPoint_0%(this%)
    Return MotionGestureEvent__uget_currentPoint(this)
    Return 0
    Return 0
End Function
Function MotionGestureEvent__m_setCurrentPoint_1__pO%(this%, p_currentPoint%)
    Local l_currentPoint%
    l_currentPoint = p_currentPoint
    MotionGestureEvent__uset_currentPoint(this, l_currentPoint)
    Return 0
    Return 0
End Function
Function MotionGestureEvent__m_toString_0%(this%)
    Local l_stringBuffer%, l_stringUtil%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, MotionGestureEvent__uget_motionGesture(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CURRENT(MotionGestureEvent__uget_commonLabels(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, MotionGestureEvent__uget_currentPoint(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, MotionGestureEvent__sget_PREVIOUS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(l_stringUtil, MotionGestureEvent__uget_previousPoint(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, MotionGestureEvent__sget_HASHCODE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function MotionGestureEvent__m_getId_0%(this%)
    Return MotionGestureEvent__uget_id(this)
    Return 0
    Return 0
End Function
; jstr jls_84cb7555c9375861 " Previous: "
; jstr jls_d6bb59e47f8454be " hashcode: "

