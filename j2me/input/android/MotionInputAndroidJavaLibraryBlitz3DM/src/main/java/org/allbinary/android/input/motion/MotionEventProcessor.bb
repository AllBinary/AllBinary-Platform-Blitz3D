; jpackage org.allbinary.android.input.motion
; jclass MotionEventProcessor extends Object
Global MotionEventProcessor__sinit% = 0
Function MotionEventProcessor__clinit%()
    If (MotionEventProcessor__sinit <> 0) Then
        Return 0
    EndIf
    MotionEventProcessor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionEventProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionEventProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MotionEventProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function MotionEventProcessor__new_0%()
    Local this%
    MotionEventProcessor__clinit()
    this = jnew(jcid_MotionEventProcessor, jsize_MotionEventProcessor)
    MotionEventProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionEventProcessor__m_process_1__pO%(this%, p_motionEvent%)
    Local l_motionEvent%
    l_motionEvent = p_motionEvent
    Return 0
    Return 0
End Function

