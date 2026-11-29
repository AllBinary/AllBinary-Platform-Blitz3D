; jpackage org.allbinary.input.motion.gesture.observer
; jclass MotionGestureReceiveInterfaceFactory extends Object
Global MotionGestureReceiveInterfaceFactory__sinit% = 0
Function MotionGestureReceiveInterfaceFactory__clinit%()
    If (MotionGestureReceiveInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    MotionGestureReceiveInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MotionGestureReceiveInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function MotionGestureReceiveInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MotionGestureReceiveInterfaceFactory__initFields(this)
    Return 0
End Function
Function MotionGestureReceiveInterfaceFactory__new_0%()
    Local this%
    MotionGestureReceiveInterfaceFactory__clinit()
    this = jnew(jcid_MotionGestureReceiveInterfaceFactory, jsize_MotionGestureReceiveInterfaceFactory)
    MotionGestureReceiveInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MotionGestureReceiveInterfaceFactory__s_getInstance_0%()
    Local l_configuration%
    MotionGestureReceiveInterfaceFactory__clinit()
    l_configuration = MotionGestureConfigurationFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isExecutingActionsAllowed_0(l_configuration) = 0) Then
        Return NullCompleteMotionGestureReceiver__new_0()
    Else
        Return ResolveCompleteMotionGestureListener__new_0()
    EndIf
    Return 0
    Return 0
End Function

