; jpackage org.allbinary.logic.system.security.licensing
; jclass LicensingException extends Exception
Global LicensingException__sinit% = 0
Global LicensingException__sv_serialVersionUID% = 0
Function LicensingException__sget_serialVersionUID%()
    LicensingException__clinit()
    Return LicensingException__sv_serialVersionUID
    Return 0
End Function
Function LicensingException__sset_serialVersionUID%(v%)
    LicensingException__clinit()
    LicensingException__sv_serialVersionUID = v
    Return v
    Return 0
End Function
Function LicensingException__clinit%()
    If (LicensingException__sinit <> 0) Then
        Return 0
    EndIf
    LicensingException__sinit = 1
    Exception__clinit()
    LicensingException__sv_serialVersionUID = 1
    Return 0
    Return 0
End Function
Function LicensingException__initFields%(this%)
    Return 0
    Return 0
End Function
Function LicensingException__init_0%(this%)
    Exception__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicensingException__initFields(this)
    Return 0
    Return 0
End Function
Function LicensingException__new_0%()
    Local this%
    LicensingException__clinit()
    this = jnew(jcid_LicensingException, jsize_LicensingException)
    LicensingException__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicensingException__init_1%(this%, p_msg%)
    Local l_msg%
    l_msg = p_msg
    Exception__init_1(this, l_msg)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicensingException__initFields(this)
    Return 0
    Return 0
End Function
Function LicensingException__new_1%(p_msg%)
    Local this%
    LicensingException__clinit()
    this = jnew(jcid_LicensingException, jsize_LicensingException)
    LicensingException__init_1(this, p_msg)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

