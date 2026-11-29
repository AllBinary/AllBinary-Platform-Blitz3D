; jpackage org.allbinary.logic.communication.http.request.session
; jclass WeblisketSessionData extends Object
Global WeblisketSessionData__sinit% = 0
Global WeblisketSessionData__sv_INVALIDATESESSION% = 0
Function WeblisketSessionData__sget_INVALIDATESESSION%()
    WeblisketSessionData__clinit()
    Return WeblisketSessionData__sv_INVALIDATESESSION
    Return 0
End Function
Function WeblisketSessionData__sset_INVALIDATESESSION%(v%)
    WeblisketSessionData__clinit()
    WeblisketSessionData__sv_INVALIDATESESSION = v
    Return v
    Return 0
End Function
Global WeblisketSessionData__sv_ATTEMPTS% = 0
Function WeblisketSessionData__sget_ATTEMPTS%()
    WeblisketSessionData__clinit()
    Return WeblisketSessionData__sv_ATTEMPTS
    Return 0
End Function
Function WeblisketSessionData__sset_ATTEMPTS%(v%)
    WeblisketSessionData__clinit()
    WeblisketSessionData__sv_ATTEMPTS = v
    Return v
    Return 0
End Function
Global WeblisketSessionData__sv_TIMEOUT% = 0
Function WeblisketSessionData__sget_TIMEOUT%()
    WeblisketSessionData__clinit()
    Return WeblisketSessionData__sv_TIMEOUT
    Return 0
End Function
Function WeblisketSessionData__sset_TIMEOUT%(v%)
    WeblisketSessionData__clinit()
    WeblisketSessionData__sv_TIMEOUT = v
    Return v
    Return 0
End Function
Global WeblisketSessionData__sv_REMOVABLEUSERNAME% = 0
Function WeblisketSessionData__sget_REMOVABLEUSERNAME%()
    WeblisketSessionData__clinit()
    Return WeblisketSessionData__sv_REMOVABLEUSERNAME
    Return 0
End Function
Function WeblisketSessionData__sset_REMOVABLEUSERNAME%(v%)
    WeblisketSessionData__clinit()
    WeblisketSessionData__sv_REMOVABLEUSERNAME = v
    Return v
    Return 0
End Function
Global WeblisketSessionData__sv_REMOVABLEPASSWORD% = 0
Function WeblisketSessionData__sget_REMOVABLEPASSWORD%()
    WeblisketSessionData__clinit()
    Return WeblisketSessionData__sv_REMOVABLEPASSWORD
    Return 0
End Function
Function WeblisketSessionData__sset_REMOVABLEPASSWORD%(v%)
    WeblisketSessionData__clinit()
    WeblisketSessionData__sv_REMOVABLEPASSWORD = v
    Return v
    Return 0
End Function
Global WeblisketSessionData__sv_REMOVABLENEWPASSWORD% = 0
Function WeblisketSessionData__sget_REMOVABLENEWPASSWORD%()
    WeblisketSessionData__clinit()
    Return WeblisketSessionData__sv_REMOVABLENEWPASSWORD
    Return 0
End Function
Function WeblisketSessionData__sset_REMOVABLENEWPASSWORD%(v%)
    WeblisketSessionData__clinit()
    WeblisketSessionData__sv_REMOVABLENEWPASSWORD = v
    Return v
    Return 0
End Function
Global WeblisketSessionData__sv_REMOVABLEREENTERNEWPASSWORD% = 0
Function WeblisketSessionData__sget_REMOVABLEREENTERNEWPASSWORD%()
    WeblisketSessionData__clinit()
    Return WeblisketSessionData__sv_REMOVABLEREENTERNEWPASSWORD
    Return 0
End Function
Function WeblisketSessionData__sset_REMOVABLEREENTERNEWPASSWORD%(v%)
    WeblisketSessionData__clinit()
    WeblisketSessionData__sv_REMOVABLEREENTERNEWPASSWORD = v
    Return v
    Return 0
End Function
Global WeblisketSessionData__sv_AUTHENTICATED% = 0
Function WeblisketSessionData__sget_AUTHENTICATED%()
    WeblisketSessionData__clinit()
    Return WeblisketSessionData__sv_AUTHENTICATED
    Return 0
End Function
Function WeblisketSessionData__sset_AUTHENTICATED%(v%)
    WeblisketSessionData__clinit()
    WeblisketSessionData__sv_AUTHENTICATED = v
    Return v
    Return 0
End Function
Function WeblisketSessionData__clinit%()
    If (WeblisketSessionData__sinit <> 0) Then
        Return 0
    EndIf
    WeblisketSessionData__sinit = 1
    Object__clinit()
    WeblisketSessionData__sv_INVALIDATESESSION = jr_str(jls_3a27283dba2c25bd)
    WeblisketSessionData__sv_ATTEMPTS = jr_str(jls_48cd895c62f6051d)
    WeblisketSessionData__sv_TIMEOUT = jr_str(jls_e5daa5fbf96c7365)
    WeblisketSessionData__sv_REMOVABLEUSERNAME = jr_str(jls_22095e47b82c2188)
    WeblisketSessionData__sv_REMOVABLEPASSWORD = jr_str(jls_3abcb8ab8b47c36c)
    WeblisketSessionData__sv_REMOVABLENEWPASSWORD = jr_str(jls_ae1b4f831b4103e9)
    WeblisketSessionData__sv_REMOVABLEREENTERNEWPASSWORD = jr_str(jls_681a441eeb06959e)
    WeblisketSessionData__sv_AUTHENTICATED = jr_str(jls_b1b4cba6e51767ab)
    Return 0
    Return 0
End Function
Function WeblisketSessionData__initFields%(this%)
    Return 0
    Return 0
End Function
Function WeblisketSessionData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeblisketSessionData__initFields(this)
    Return 0
    Return 0
End Function
Function WeblisketSessionData__new_0%()
    Local this%
    WeblisketSessionData__clinit()
    this = jnew(jcid_WeblisketSessionData, jsize_WeblisketSessionData)
    WeblisketSessionData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_22095e47b82c2188 "SESSION_REMOVABLE_USER_NAME"
; jstr jls_3a27283dba2c25bd "SESSION_INVALIDATE_SESSION"
; jstr jls_3abcb8ab8b47c36c "SESSION_REMOVABLE_PASSWORD"
; jstr jls_48cd895c62f6051d "SESSION_ATTEMPTS"
; jstr jls_681a441eeb06959e "SESSION_REMOVABLE_REENTER_NEW_PASSWORD"
; jstr jls_ae1b4f831b4103e9 "SESSION_REMOVABLE_NEW_PASSWORD"
; jstr jls_b1b4cba6e51767ab "SESSION_AUTHENTICATED"
; jstr jls_e5daa5fbf96c7365 "SESSION_TIMEOUT"

