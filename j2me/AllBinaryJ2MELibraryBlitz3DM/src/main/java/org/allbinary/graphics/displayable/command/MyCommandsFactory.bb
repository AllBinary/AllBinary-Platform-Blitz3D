; jpackage org.allbinary.graphics.displayable.command
; jclass MyCommandsFactory extends Object
; jfield MyCommandsFactory NO_COMMAND GAUGE_CHANGE SET_DISPLAYABLE PAUSE_COMMAND RESUME_COMMAND
Global MyCommandsFactory__sinit% = 0
Global MyCommandsFactory__sv_instance% = 0
Function MyCommandsFactory__sget_instance%()
    MyCommandsFactory__clinit()
    Return MyCommandsFactory__sv_instance
    Return 0
End Function
Function MyCommandsFactory__sset_instance%(v%)
    MyCommandsFactory__clinit()
    MyCommandsFactory__sv_instance = v
    Return v
    Return 0
End Function
Function MyCommandsFactory__clinit%()
    If (MyCommandsFactory__sinit <> 0) Then
        Return 0
    EndIf
    MyCommandsFactory__sinit = 1
    Object__clinit()
    MyCommandsFactory__sv_instance = MyCommandsFactory__new_0()
    Return 0
    Return 0
End Function
Function MyCommandsFactory__initFields%(this%)
    MyCommandsFactory__uset_NO_COMMAND(this, Command__new_4(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), ($FFFFFFFF), ($FFFFFFFF)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCommandsFactory__uset_GAUGE_CHANGE(this, Command__new_4(jr_str(jls_2a4a33e523951cbb), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_ITEM(), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCommandsFactory__uset_SET_DISPLAYABLE(this, Command__new_4(jr_str(jls_b9987a246a537f4f), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCommandsFactory__uset_PAUSE_COMMAND(this, Command__new_4(jr_str(jls_105b296a83f9c105), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCommandsFactory__uset_RESUME_COMMAND(this, Command__new_4(jr_str(jls_f1cefec9e2196c67), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), Command__sget_SCREEN(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCommandsFactory__s_getInstance_0%()
    MyCommandsFactory__clinit()
    Return MyCommandsFactory__sget_instance()
    Return 0
    Return 0
End Function
Function MyCommandsFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCommandsFactory__initFields(this)
    Return 0
    Return 0
End Function
Function MyCommandsFactory__new_0%()
    Local this%
    MyCommandsFactory__clinit()
    this = jnew(jcid_MyCommandsFactory, jsize_MyCommandsFactory)
    MyCommandsFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_105b296a83f9c105 "Pause"
; jstr jls_2a4a33e523951cbb "GAUGE_CHANGE"
; jstr jls_b9987a246a537f4f "Display"
; jstr jls_f1cefec9e2196c67 "Resume"

