; jpackage org.allbinary.android.input.motion
; jclass GameInputMotionInfo extends Object
; jfield GameInputMotionInfo MAX_API MAX_POINTERS
Global GameInputMotionInfo__sinit% = 0
Function GameInputMotionInfo__clinit%()
    If (GameInputMotionInfo__sinit <> 0) Then
        Return 0
    EndIf
    GameInputMotionInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameInputMotionInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInputMotionInfo__init_2%(this%, p_maxApi%, p_maxPointers%)
    Local l_maxApi%, l_maxPointers%
    l_maxApi = p_maxApi
    l_maxPointers = p_maxPointers
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMotionInfo__initFields(this)
    GameInputMotionInfo__uset_MAX_API(this, l_maxApi)
    GameInputMotionInfo__uset_MAX_POINTERS(this, l_maxPointers)
    Return 0
    Return 0
End Function
Function GameInputMotionInfo__new_2%(p_maxApi%, p_maxPointers%)
    Local this%
    GameInputMotionInfo__clinit()
    this = jnew(jcid_GameInputMotionInfo, jsize_GameInputMotionInfo)
    GameInputMotionInfo__init_2(this, p_maxApi, p_maxPointers)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

