; jpackage org.allbinary.content
; jclass CommandUriAction extends Object
; jfield CommandUriAction logUtil
Global CommandUriAction__sinit% = 0
Global CommandUriAction__sv_instance% = 0
Function CommandUriAction__sget_instance%()
    CommandUriAction__clinit()
    Return CommandUriAction__sv_instance
    Return 0
End Function
Function CommandUriAction__sset_instance%(v%)
    CommandUriAction__clinit()
    CommandUriAction__sv_instance = v
    Return v
    Return 0
End Function
Function CommandUriAction__clinit%()
    If (CommandUriAction__sinit <> 0) Then
        Return 0
    EndIf
    CommandUriAction__sinit = 1
    Object__clinit()
    CommandUriAction__sv_instance = CommandUriAction__new_0()
    Return 0
    Return 0
End Function
Function CommandUriAction__initFields%(this%)
    CommandUriAction__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandUriAction__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CommandUriAction__initFields(this)
    Return 0
End Function
Function CommandUriAction__new_0%()
    Local this%
    CommandUriAction__clinit()
    this = jnew(jcid_CommandUriAction, jsize_CommandUriAction)
    CommandUriAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommandUriAction__s_getInstance_0%()
    CommandUriAction__clinit()
    Return CommandUriAction__sget_instance()
    Return 0
    Return 0
End Function
Function CommandUriAction__m_add_2__pOS%(this%, p_command%, p_url%)
    Local l_command%, l_url%
    l_command = p_command
    l_url = p_url
    Return 0
    Return 0
End Function
Function CommandUriAction__m_process_1__pO%(this%, p_command%)
    Local l_command%
    l_command = p_command
    Return 0
    Return 0
End Function

