; jpackage org.allbinary.logic.communication.http
; jclass AcceptableResponseFactory extends Object
; jfield AcceptableResponseFactory HTML WML VXML
Global AcceptableResponseFactory__sinit% = 0
Global AcceptableResponseFactory__sv_instance% = 0
Function AcceptableResponseFactory__sget_instance%()
    AcceptableResponseFactory__clinit()
    Return AcceptableResponseFactory__sv_instance
    Return 0
End Function
Function AcceptableResponseFactory__sset_instance%(v%)
    AcceptableResponseFactory__clinit()
    AcceptableResponseFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AcceptableResponseFactory__clinit%()
    If (AcceptableResponseFactory__sinit <> 0) Then
        Return 0
    EndIf
    AcceptableResponseFactory__sinit = 1
    Object__clinit()
    AcceptableResponseFactory__sv_instance = AcceptableResponseFactory__new_0()
    Return 0
    Return 0
End Function
Function AcceptableResponseFactory__initFields%(this%)
    AcceptableResponseFactory__uset_HTML(this, AcceptableResponse__new_3(jr_str(jls_6ffaad09c30216c3), jr_str(jls_fc35fdc70d5fc69d), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AcceptableResponseFactory__uset_WML(this, AcceptableResponse__new_3(jr_str(jls_e8009d01edfc439d), jr_str(jls_e01e06393909f25b), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AcceptableResponseFactory__uset_VXML(this, AcceptableResponse__new_3(jr_str(jls_fdfab7ef61563c14), jr_str(jls_f83e2948d5533870), 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AcceptableResponseFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AcceptableResponseFactory__initFields(this)
    Return 0
End Function
Function AcceptableResponseFactory__new_0%()
    Local this%
    AcceptableResponseFactory__clinit()
    this = jnew(jcid_AcceptableResponseFactory, jsize_AcceptableResponseFactory)
    AcceptableResponseFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AcceptableResponseFactory__s_getInstance_0%()
    AcceptableResponseFactory__clinit()
    Return AcceptableResponseFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_6ffaad09c30216c3 "text/html"
; jstr jls_e01e06393909f25b "wml"
; jstr jls_e8009d01edfc439d "text/wml"
; jstr jls_f83e2948d5533870 "vxml"
; jstr jls_fc35fdc70d5fc69d "html"
; jstr jls_fdfab7ef61563c14 "text/vxml"

