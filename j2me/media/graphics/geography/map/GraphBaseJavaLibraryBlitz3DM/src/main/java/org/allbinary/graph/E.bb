; jpackage org.allbinary.graph
; jclass E extends Object
Global E__sinit% = 0
Global E__sv_e% = 0
Function E__sget_e%()
    E__clinit()
    Return E__sv_e
    Return 0
End Function
Function E__sset_e%(v%)
    E__clinit()
    E__sv_e = v
    Return v
    Return 0
End Function
Function E__clinit%()
    If (E__sinit <> 0) Then
        Return 0
    EndIf
    E__sinit = 1
    Object__clinit()
    E__sv_e = E__new_0()
    Return 0
    Return 0
End Function
Function E__initFields%(this%)
    Return 0
    Return 0
End Function
Function E__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return E__initFields(this)
    Return 0
End Function
Function E__new_0%()
    Local this%
    E__clinit()
    this = jnew(jcid_E, jsize_E)
    E__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function E__m_newInstance_0%(this%)
    Return E__sget_e()
    Return 0
    Return 0
End Function

