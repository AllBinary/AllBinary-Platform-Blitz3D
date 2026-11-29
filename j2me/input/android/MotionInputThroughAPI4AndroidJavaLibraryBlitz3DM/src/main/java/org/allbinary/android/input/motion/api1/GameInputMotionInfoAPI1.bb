; jpackage org.allbinary.android.input.motion.api1
; jclass GameInputMotionInfoAPI1 extends GameInputMotionInfo
Global GameInputMotionInfoAPI1__sinit% = 0
Global GameInputMotionInfoAPI1__sv_instance% = 0
Function GameInputMotionInfoAPI1__sget_instance%()
    GameInputMotionInfoAPI1__clinit()
    Return GameInputMotionInfoAPI1__sv_instance
    Return 0
End Function
Function GameInputMotionInfoAPI1__sset_instance%(v%)
    GameInputMotionInfoAPI1__clinit()
    GameInputMotionInfoAPI1__sv_instance = v
    Return v
    Return 0
End Function
Function GameInputMotionInfoAPI1__clinit%()
    If (GameInputMotionInfoAPI1__sinit <> 0) Then
        Return 0
    EndIf
    GameInputMotionInfoAPI1__sinit = 1
    GameInputMotionInfo__clinit()
    GameInputMotionInfoAPI1__sv_instance = GameInputMotionInfoAPI1__new_0()
    Return 0
    Return 0
End Function
Function GameInputMotionInfoAPI1__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInputMotionInfoAPI1__s_getInstance_0%()
    GameInputMotionInfoAPI1__clinit()
    Return GameInputMotionInfoAPI1__sget_instance()
    Return 0
    Return 0
End Function
Function GameInputMotionInfoAPI1__init_0%(this%)
    GameInputMotionInfo__init_2(this, 4, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMotionInfoAPI1__initFields(this)
    Return 0
    Return 0
End Function
Function GameInputMotionInfoAPI1__new_0%()
    Local this%
    GameInputMotionInfoAPI1__clinit()
    this = jnew(jcid_GameInputMotionInfoAPI1, jsize_GameInputMotionInfoAPI1)
    GameInputMotionInfoAPI1__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

