; jpackage org.allbinary.game.configuration
; jclass GameConfigurationTextInput extends Object
; jfield GameConfigurationTextInput label text
Global GameConfigurationTextInput__sinit% = 0
Global GameConfigurationTextInput__sv_hashtable% = 0
Function GameConfigurationTextInput__sget_hashtable%()
    GameConfigurationTextInput__clinit()
    Return GameConfigurationTextInput__sv_hashtable
    Return 0
End Function
Function GameConfigurationTextInput__sset_hashtable%(v%)
    GameConfigurationTextInput__clinit()
    GameConfigurationTextInput__sv_hashtable = v
    Return v
    Return 0
End Function
Global GameConfigurationTextInput__sv_SIMULATOR_IP% = 0
Function GameConfigurationTextInput__sget_SIMULATOR_IP%()
    GameConfigurationTextInput__clinit()
    Return GameConfigurationTextInput__sv_SIMULATOR_IP
    Return 0
End Function
Function GameConfigurationTextInput__sset_SIMULATOR_IP%(v%)
    GameConfigurationTextInput__clinit()
    GameConfigurationTextInput__sv_SIMULATOR_IP = v
    Return v
    Return 0
End Function
Global GameConfigurationTextInput__sv_SIMULATOR_PORT% = 0
Function GameConfigurationTextInput__sget_SIMULATOR_PORT%()
    GameConfigurationTextInput__clinit()
    Return GameConfigurationTextInput__sv_SIMULATOR_PORT
    Return 0
End Function
Function GameConfigurationTextInput__sset_SIMULATOR_PORT%(v%)
    GameConfigurationTextInput__clinit()
    GameConfigurationTextInput__sv_SIMULATOR_PORT = v
    Return v
    Return 0
End Function
Function GameConfigurationTextInput__clinit%()
    If (GameConfigurationTextInput__sinit <> 0) Then
        Return 0
    EndIf
    GameConfigurationTextInput__sinit = 1
    Object__clinit()
    GameConfigurationTextInput__sv_hashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    GameConfigurationTextInput__sv_SIMULATOR_IP = GameConfigurationTextInput__new_2(jr_str(jls_e8407fc3ad26c6de), jr_str(jls_cc9d4028d80b7d9c))
    GameConfigurationTextInput__sv_SIMULATOR_PORT = GameConfigurationTextInput__new_2(jr_str(jls_10a4a4cc5d9513a4), jr_str(jls_bcff3f632fd16ff0))
    Return 0
    Return 0
End Function
Function GameConfigurationTextInput__initFields%(this%)
    GameConfigurationTextInput__uset_label(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationTextInput__uset_text(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationTextInput__init_2%(this%, p_label%, p_text%)
    Local l_label%, l_text%
    l_label = p_label
    l_text = p_text
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameConfigurationTextInput__initFields(this)
    jm_setText_1__hS(this, l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLabel_1__hS(this, l_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hOO(GameConfigurationTextInput__sget_hashtable(), jm_getLabel_0(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationTextInput__new_2%(p_label%, p_text%)
    Local this%
    GameConfigurationTextInput__clinit()
    this = jnew(jcid_GameConfigurationTextInput, jsize_GameConfigurationTextInput)
    GameConfigurationTextInput__init_2(this, p_label, p_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameConfigurationTextInput__s_update_1__pO%(p_textField%)
    Local l_textField%, l_anyType%, l_gameConfigurationTextInput%
    GameConfigurationTextInput__clinit()
    l_textField = p_textField
    l_anyType = jm_getLabel_0(l_textField)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameConfigurationTextInput = jm_get_1__hO__xAny(GameConfigurationTextInput__sget_hashtable(), l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(l_gameConfigurationTextInput, jm_getString_0(l_textField))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameConfigurationTextInput__m_setText_1__pS%(this%, p_text%)
    Local l_text%
    l_text = p_text
    GameConfigurationTextInput__uset_text(this, l_text)
    Return 0
    Return 0
End Function
Function GameConfigurationTextInput__m_getText_0%(this%)
    Return GameConfigurationTextInput__uget_text(this)
    Return 0
    Return 0
End Function
Function GameConfigurationTextInput__m_setLabel_1__pS%(this%, p_label%)
    Local l_label%
    l_label = p_label
    GameConfigurationTextInput__uset_label(this, l_label)
    Return 0
    Return 0
End Function
Function GameConfigurationTextInput__m_getLabel_0%(this%)
    Return GameConfigurationTextInput__uget_label(this)
    Return 0
    Return 0
End Function
Function GameConfigurationTextInput__s_getHashtable_0%()
    GameConfigurationTextInput__clinit()
    Return GameConfigurationTextInput__sget_hashtable()
    Return 0
    Return 0
End Function
; jstr jls_10a4a4cc5d9513a4 "Port: "
; jstr jls_bcff3f632fd16ff0 "8010"
; jstr jls_cc9d4028d80b7d9c "192.168.1.3"
; jstr jls_e8407fc3ad26c6de "IP: "

