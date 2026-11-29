; jpackage org.allbinary.game
; jclass GameMode extends Object
; jfield GameMode name
Global GameMode__sinit% = 0
Global GameMode__sv_NONE% = 0
Function GameMode__sget_NONE%()
    GameMode__clinit()
    Return GameMode__sv_NONE
    Return 0
End Function
Function GameMode__sset_NONE%(v%)
    GameMode__clinit()
    GameMode__sv_NONE = v
    Return v
    Return 0
End Function
Global GameMode__sv_SERVER% = 0
Function GameMode__sget_SERVER%()
    GameMode__clinit()
    Return GameMode__sv_SERVER
    Return 0
End Function
Function GameMode__sset_SERVER%(v%)
    GameMode__clinit()
    GameMode__sv_SERVER = v
    Return v
    Return 0
End Function
Global GameMode__sv_CLIENT% = 0
Function GameMode__sget_CLIENT%()
    GameMode__clinit()
    Return GameMode__sv_CLIENT
    Return 0
End Function
Function GameMode__sset_CLIENT%(v%)
    GameMode__clinit()
    GameMode__sv_CLIENT = v
    Return v
    Return 0
End Function
Function GameMode__clinit%()
    If (GameMode__sinit <> 0) Then
        Return 0
    EndIf
    GameMode__sinit = 1
    Object__clinit()
    GameMode__sv_NONE = GameMode__new_1(jgetf_NULL_STRING(StringUtil__s_getInstance_0()))
    GameMode__sv_SERVER = GameMode__new_1(jr_str(jls_9aa1b03934893d71))
    GameMode__sv_CLIENT = GameMode__new_1(jr_str(jls_577d7068826de925))
    Return 0
    Return 0
End Function
Function GameMode__initFields%(this%)
    GameMode__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMode__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMode__initFields(this)
    jm_setName_1__hS(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMode__new_1%(p_name%)
    Local this%
    GameMode__clinit()
    this = jnew(jcid_GameMode, jsize_GameMode)
    GameMode__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameMode__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    GameMode__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function GameMode__m_getName_0%(this%)
    Return GameMode__uget_name(this)
    Return 0
    Return 0
End Function
Function GameMode__m_toString_0%(this%)
    Return jm_getName_0(this)
    Return 0
    Return 0
End Function
; jstr jls_577d7068826de925 "Client"
; jstr jls_9aa1b03934893d71 "Server"

