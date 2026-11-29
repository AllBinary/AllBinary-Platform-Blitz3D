; jpackage org.allbinary.android.input.motion
; jclass NoMotionEventProcessor extends MotionEventProcessor
Global NoMotionEventProcessor__sinit% = 0
Global NoMotionEventProcessor__sv_SINGLETON% = 0
Function NoMotionEventProcessor__sget_SINGLETON%()
    NoMotionEventProcessor__clinit()
    Return NoMotionEventProcessor__sv_SINGLETON
    Return 0
End Function
Function NoMotionEventProcessor__sset_SINGLETON%(v%)
    NoMotionEventProcessor__clinit()
    NoMotionEventProcessor__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NoMotionEventProcessor__clinit%()
    If (NoMotionEventProcessor__sinit <> 0) Then
        Return 0
    EndIf
    NoMotionEventProcessor__sinit = 1
    MotionEventProcessor__clinit()
    NoMotionEventProcessor__sv_SINGLETON = MotionEventProcessor__new_0()
    Return 0
    Return 0
End Function
Function NoMotionEventProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoMotionEventProcessor__init_0%(this%)
    MotionEventProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoMotionEventProcessor__initFields(this)
    Return 0
End Function
Function NoMotionEventProcessor__new_0%()
    Local this%
    NoMotionEventProcessor__clinit()
    this = jnew(jcid_NoMotionEventProcessor, jsize_NoMotionEventProcessor)
    NoMotionEventProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoMotionEventProcessor__s_getInstance_0%()
    NoMotionEventProcessor__clinit()
    Return NoMotionEventProcessor__sget_SINGLETON()
    Return 0
    Return 0
End Function

