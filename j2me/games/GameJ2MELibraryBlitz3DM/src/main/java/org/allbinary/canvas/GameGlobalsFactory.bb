; jpackage org.allbinary.canvas
; jclass GameGlobalsFactory extends Object
; jfield GameGlobalsFactory newCanvas newDisplaybleTime point
Global GameGlobalsFactory__sinit% = 0
Global GameGlobalsFactory__sv_instance% = 0
Function GameGlobalsFactory__sget_instance%()
    GameGlobalsFactory__clinit()
    Return GameGlobalsFactory__sv_instance
    Return 0
End Function
Function GameGlobalsFactory__sset_instance%(v%)
    GameGlobalsFactory__clinit()
    GameGlobalsFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameGlobalsFactory__clinit%()
    If (GameGlobalsFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameGlobalsFactory__sinit = 1
    Object__clinit()
    GameGlobalsFactory__sv_instance = GameGlobalsFactory__new_0()
    Return 0
    Return 0
End Function
Function GameGlobalsFactory__initFields%(this%)
    GameGlobalsFactory__uset_newCanvas(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameGlobalsFactory__uset_newDisplaybleTime(this, Integer__sget_MIN_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameGlobalsFactory__uset_point(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameGlobalsFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameGlobalsFactory__initFields(this)
    Return 0
End Function
Function GameGlobalsFactory__new_0%()
    Local this%
    GameGlobalsFactory__clinit()
    this = jnew(jcid_GameGlobalsFactory, jsize_GameGlobalsFactory)
    GameGlobalsFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameGlobalsFactory__s_getInstance_0%()
    GameGlobalsFactory__clinit()
    Return GameGlobalsFactory__sget_instance()
    Return 0
    Return 0
End Function

