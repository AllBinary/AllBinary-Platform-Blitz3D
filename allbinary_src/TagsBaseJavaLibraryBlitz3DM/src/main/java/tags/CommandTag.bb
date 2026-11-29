; jpackage tags
; jclass CommandTag extends CustomTagSupport
; jfield CommandTag tagStrings command
Global CommandTag__sinit% = 0
Function CommandTag__clinit%()
    If (CommandTag__sinit <> 0) Then
        Return 0
    EndIf
    CommandTag__sinit = 1
    CustomTagSupport__clinit()
    Return 0
    Return 0
End Function
Function CommandTag__initFields%(this%)
    CommandTag__uset_tagStrings(this, TagStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandTag__init_0%(this%)
    CustomTagSupport__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandTag__initFields(this)
    Return 0
    Return 0
End Function
Function CommandTag__new_0%()
    Local this%
    CommandTag__clinit()
    this = jnew(jcid_CommandTag, jsize_CommandTag)
    CommandTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommandTag__m_setCommand_1__pS%(this%, p_command%)
    Local l_command%
    l_command = p_command
    CommandTag__uset_command(this, l_command)
    Return 0
    Return 0
End Function
Function CommandTag__m_getCommand_0%(this%)
    Return CommandTag__uget_command(this)
    Return 0
    Return 0
End Function

