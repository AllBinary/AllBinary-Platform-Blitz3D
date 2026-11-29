; jpackage org.allbinary.android.input.motion.api5
; jclass GameInputMotionInfoAPI5 extends GameInputMotionInfo
Global GameInputMotionInfoAPI5__sinit% = 0
Global GameInputMotionInfoAPI5__sv_instance% = 0
Function GameInputMotionInfoAPI5__sget_instance%()
    GameInputMotionInfoAPI5__clinit()
    Return GameInputMotionInfoAPI5__sv_instance
    Return 0
End Function
Function GameInputMotionInfoAPI5__sset_instance%(v%)
    GameInputMotionInfoAPI5__clinit()
    GameInputMotionInfoAPI5__sv_instance = v
    Return v
    Return 0
End Function
Function GameInputMotionInfoAPI5__clinit%()
    If (GameInputMotionInfoAPI5__sinit <> 0) Then
        Return 0
    EndIf
    GameInputMotionInfoAPI5__sinit = 1
    GameInputMotionInfo__clinit()
    GameInputMotionInfoAPI5__sv_instance = GameInputMotionInfoAPI5__new_0()
    Return 0
    Return 0
End Function
Function GameInputMotionInfoAPI5__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameInputMotionInfoAPI5__s_getInstance_0%()
    GameInputMotionInfoAPI5__clinit()
    Return GameInputMotionInfoAPI5__sget_instance()
    Return 0
    Return 0
End Function
Function GameInputMotionInfoAPI5__init_0%(this%)
    GameInputMotionInfo__init_2(this, Integer__sget_MAX_VALUE(), 10)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputMotionInfoAPI5__initFields(this)
    Return 0
    Return 0
End Function
Function GameInputMotionInfoAPI5__new_0%()
    Local this%
    GameInputMotionInfoAPI5__clinit()
    this = jnew(jcid_GameInputMotionInfoAPI5, jsize_GameInputMotionInfoAPI5)
    GameInputMotionInfoAPI5__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

