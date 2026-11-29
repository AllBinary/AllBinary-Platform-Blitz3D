; jpackage org.allbinary.logic.communication.http.request
; jclass AbeHttpRequestInfoData extends Object
; jfield AbeHttpRequestInfoData HTTP_USER_AGENT REMOTE_ADDRESS REMOTE_HOST REMOTE_HOST_BY_ADDRESS REMOTE_PORT REQUEST_FILE_PATH
Global AbeHttpRequestInfoData__sinit% = 0
Global AbeHttpRequestInfoData__sv_instance% = 0
Function AbeHttpRequestInfoData__sget_instance%()
    AbeHttpRequestInfoData__clinit()
    Return AbeHttpRequestInfoData__sv_instance
    Return 0
End Function
Function AbeHttpRequestInfoData__sset_instance%(v%)
    AbeHttpRequestInfoData__clinit()
    AbeHttpRequestInfoData__sv_instance = v
    Return v
    Return 0
End Function
Function AbeHttpRequestInfoData__clinit%()
    If (AbeHttpRequestInfoData__sinit <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfoData__sinit = 1
    Object__clinit()
    AbeHttpRequestInfoData__sv_instance = AbeHttpRequestInfoData__new_0()
    Return 0
    Return 0
End Function
Function AbeHttpRequestInfoData__initFields%(this%)
    AbeHttpRequestInfoData__uset_HTTP_USER_AGENT(this, jr_str(jls_fbb136fb8c616e6a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfoData__uset_REMOTE_ADDRESS(this, jr_str(jls_63f40a64d2c06a86))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfoData__uset_REMOTE_HOST(this, jr_str(jls_a67e1f65247d5659))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfoData__uset_REMOTE_HOST_BY_ADDRESS(this, jr_str(jls_e72a3e755b72200f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfoData__uset_REMOTE_PORT(this, jr_str(jls_4b3669dfc3f71ce9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfoData__uset_REQUEST_FILE_PATH(this, jr_str(jls_ddb303950d681d61))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeHttpRequestInfoData__s_getInstance_0%()
    AbeHttpRequestInfoData__clinit()
    Return AbeHttpRequestInfoData__sget_instance()
    Return 0
    Return 0
End Function
Function AbeHttpRequestInfoData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfoData__initFields(this)
    Return 0
    Return 0
End Function
Function AbeHttpRequestInfoData__new_0%()
    Local this%
    AbeHttpRequestInfoData__clinit()
    this = jnew(jcid_AbeHttpRequestInfoData, jsize_AbeHttpRequestInfoData)
    AbeHttpRequestInfoData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_4b3669dfc3f71ce9 "REMOTE_PORT"
; jstr jls_63f40a64d2c06a86 "REMOTE_ADDRESS"
; jstr jls_a67e1f65247d5659 "REMOTE_HOST"
; jstr jls_ddb303950d681d61 "REQUEST_FILE_PATH"
; jstr jls_e72a3e755b72200f "REMOTE_HOST_BY_ADDRESS"
; jstr jls_fbb136fb8c616e6a "HTTP_USER_AGENT"

