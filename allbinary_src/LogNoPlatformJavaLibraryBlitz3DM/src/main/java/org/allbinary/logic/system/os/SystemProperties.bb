; jpackage org.allbinary.logic.system.os
; jclass SystemProperties extends Object
Global SystemProperties__sinit% = 0
Global SystemProperties__sv_instance% = 0
Function SystemProperties__sget_instance%()
    SystemProperties__clinit()
    Return SystemProperties__sv_instance
    Return 0
End Function
Function SystemProperties__sset_instance%(v%)
    SystemProperties__clinit()
    SystemProperties__sv_instance = v
    Return v
    Return 0
End Function
Function SystemProperties__clinit%()
    If (SystemProperties__sinit <> 0) Then
        Return 0
    EndIf
    SystemProperties__sinit = 1
    Object__clinit()
    SystemProperties__sv_instance = SystemProperties__new_0()
    Return 0
    Return 0
End Function
Function SystemProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function SystemProperties__s_getInstance_0%()
    SystemProperties__clinit()
    Return SystemProperties__sget_instance()
    Return 0
    Return 0
End Function
Function SystemProperties__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemProperties__initFields(this)
    Return 0
    Return 0
End Function
Function SystemProperties__new_0%()
    Local this%
    SystemProperties__clinit()
    this = jnew(jcid_SystemProperties, jsize_SystemProperties)
    SystemProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SystemProperties__m_getName_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__m_getArch_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__m_getVersion_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__m_getUserHomePath_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

