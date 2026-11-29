; jpackage org.allbinary.android.input.motion
; jclass GameInputMotionEventProcessorFactory extends Object
Global GameInputMotionEventProcessorFactory__sinit% = 0
Function GameInputMotionEventProcessorFactory__clinit%()
    If (GameInputMotionEventProcessorFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameInputMotionEventProcessorFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInputMotionEventProcessorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameInputMotionEventProcessorFactory__initFields(this)
    Return 0
End Function
Function GameInputMotionEventProcessorFactory__new_0%()
    Local this%
    GameInputMotionEventProcessorFactory__clinit()
    this = jnew(jcid_GameInputMotionEventProcessorFactory, jsize_GameInputMotionEventProcessorFactory)
    GameInputMotionEventProcessorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputMotionEventProcessorFactory__s_getInstance_0%()
    Local l_SDK_VERSION%
    GameInputMotionEventProcessorFactory__clinit()
    l_SDK_VERSION = jm_getVersion_0(AndroidInfoFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_SDK_VERSION <= 4) Then
        Return GameInputMotionEventProcessorAPI1__s_getInstance_0()
    Else
        Return GameInputMotionEventProcessorAPI5__s_getInstance_0()
    EndIf
    Return 0
    Return 0
End Function

