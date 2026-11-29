; jpackage org.allbinary.android.input.motion
; jclass BaseGameInputMotionEventProcessor extends MotionEventProcessor
; jfield BaseGameInputMotionEventProcessor commonStrings gameMotionGestureListener
Global BaseGameInputMotionEventProcessor__sinit% = 0
Function BaseGameInputMotionEventProcessor__clinit%()
    If (BaseGameInputMotionEventProcessor__sinit <> 0) Then
        Return 0
    EndIf
    BaseGameInputMotionEventProcessor__sinit = 1
    MotionEventProcessor__clinit()
    Return 0
    Return 0
End Function
Function BaseGameInputMotionEventProcessor__initFields%(this%)
    BaseGameInputMotionEventProcessor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameInputMotionEventProcessor__init_0%(this%)
    MotionEventProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameInputMotionEventProcessor__initFields(this)
    BaseGameInputMotionEventProcessor__uset_gameMotionGestureListener(this, GameMotionGestureListener__new_1(MotionGestureReceiveInterfaceFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListener_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameInputMotionEventProcessor__new_0%()
    Local this%
    BaseGameInputMotionEventProcessor__clinit()
    this = jnew(jcid_BaseGameInputMotionEventProcessor, jsize_BaseGameInputMotionEventProcessor)
    BaseGameInputMotionEventProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseGameInputMotionEventProcessor__m_process_1__pO%(this%, p_motionEvent%)
    Local l_motionEvent%
    l_motionEvent = p_motionEvent
    Return 0
    Return 0
End Function
Function BaseGameInputMotionEventProcessor__m_addListener_0%(this%)
    Local l_motionGesturesHandler%
    l_motionGesturesHandler = BasicMotionGesturesHandler__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(l_motionGesturesHandler, BaseGameInputMotionEventProcessor__uget_gameMotionGestureListener(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

