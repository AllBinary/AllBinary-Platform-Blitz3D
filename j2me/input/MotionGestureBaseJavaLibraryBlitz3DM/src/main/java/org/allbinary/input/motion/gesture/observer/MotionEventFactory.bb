; jpackage org.allbinary.input.motion.gesture.observer
; jclass MotionEventFactory extends Object implements AllBinaryEventObjectFactoryInterface
; jfield MotionEventFactory source id
Global MotionEventFactory__sinit% = 0
Global MotionEventFactory__sv_index% = 0
Function MotionEventFactory__sget_index%()
    MotionEventFactory__clinit()
    Return MotionEventFactory__sv_index
    Return 0
End Function
Function MotionEventFactory__sset_index%(v%)
    MotionEventFactory__clinit()
    MotionEventFactory__sv_index = v
    Return v
    Return 0
End Function
Function MotionEventFactory__clinit%()
    If (MotionEventFactory__sinit <> 0) Then
        Return 0
    EndIf
    MotionEventFactory__sinit = 1
    Object__clinit()
    MotionEventFactory__sv_index = 0
    Return 0
    Return 0
End Function
Function MotionEventFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionEventFactory__init_2%(this%, p_source%, p_id%)
    Local l_source%, l_id%
    l_source = p_source
    l_id = p_id
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionEventFactory__initFields(this)
    MotionEventFactory__uset_source(this, l_source)
    MotionEventFactory__uset_id(this, l_id)
    MotionEventFactory__sset_index(jm_getId_0(jgetf_LAST_MOTION(TouchMotionGestureFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MotionEventFactory__new_2%(p_source%, p_id%)
    Local this%
    MotionEventFactory__clinit()
    this = jnew(jcid_MotionEventFactory, jsize_MotionEventFactory)
    MotionEventFactory__init_2(this, p_source, p_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionEventFactory__m_getInstance_0%(this%)
    Local l_inputFactory%, l_input%
    l_inputFactory = InputFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_input = jm_getInstanceById_1__hI(l_inputFactory, (MotionEventFactory__sset_index((MotionEventFactory__sget_index() + 1)) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_input = jgetf_NO_INPUT(l_inputFactory)) Then
        Return MotionGestureEvent__new_3(MotionEventFactory__uget_source(this), MotionEventFactory__uget_id(this), jgetf_NO_MOTION(TouchMotionGestureFactory__s_getInstance_0()))
    Else
        Return MotionGestureEvent__new_3(MotionEventFactory__uget_source(this), MotionEventFactory__uget_id(this), l_input)
    EndIf
    Return 0
    Return 0
End Function

