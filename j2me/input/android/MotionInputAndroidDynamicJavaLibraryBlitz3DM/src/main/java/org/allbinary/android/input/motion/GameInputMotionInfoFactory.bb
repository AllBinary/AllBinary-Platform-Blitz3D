; jpackage org.allbinary.android.input.motion
; jclass GameInputMotionInfoFactory extends Object
Global GameInputMotionInfoFactory__sinit% = 0
Function GameInputMotionInfoFactory__clinit%()
    If (GameInputMotionInfoFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameInputMotionInfoFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameInputMotionInfoFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInputMotionInfoFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameInputMotionInfoFactory__initFields(this)
    Return 0
End Function
Function GameInputMotionInfoFactory__new_0%()
    Local this%
    GameInputMotionInfoFactory__clinit()
    this = jnew(jcid_GameInputMotionInfoFactory, jsize_GameInputMotionInfoFactory)
    GameInputMotionInfoFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputMotionInfoFactory__s_getInstance_0%()
    Local l_SDK_VERSION%
    GameInputMotionInfoFactory__clinit()
    l_SDK_VERSION = jm_getVersion_0(AndroidInfoFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_SDK_VERSION <= 4) Then
        Return GameInputMotionInfoAPI1__s_getInstance_0()
    Else
        Return GameInputMotionInfoAPI5__s_getInstance_0()
    EndIf
    Return 0
    Return 0
End Function

