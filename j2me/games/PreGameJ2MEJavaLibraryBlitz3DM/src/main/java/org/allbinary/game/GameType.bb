; jpackage org.allbinary.game
; jclass GameType extends Object
; jfield GameType name
Global GameType__sinit% = 0
Function GameType__clinit%()
    If (GameType__sinit <> 0) Then
        Return 0
    EndIf
    GameType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameType__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameType__initFields(this)
    GameType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function GameType__new_1%(p_name%)
    Local this%
    GameType__clinit()
    this = jnew(jcid_GameType, jsize_GameType)
    GameType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameType__m_toString_0%(this%)
    Return GameType__uget_name(this)
    Return 0
    Return 0
End Function

