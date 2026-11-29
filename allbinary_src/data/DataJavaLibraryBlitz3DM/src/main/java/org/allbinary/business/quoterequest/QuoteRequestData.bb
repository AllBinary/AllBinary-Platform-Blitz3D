; jpackage org.allbinary.business.quoterequest
; jclass QuoteRequestData extends Object
; jfield QuoteRequestData ID PROJECT_INFO CUSTOMER_COMMENTS BUDGET TIMEFRAME COMMENTS
Global QuoteRequestData__sinit% = 0
Global QuoteRequestData__sv_instance% = 0
Function QuoteRequestData__sget_instance%()
    QuoteRequestData__clinit()
    Return QuoteRequestData__sv_instance
    Return 0
End Function
Function QuoteRequestData__sset_instance%(v%)
    QuoteRequestData__clinit()
    QuoteRequestData__sv_instance = v
    Return v
    Return 0
End Function
Function QuoteRequestData__clinit%()
    If (QuoteRequestData__sinit <> 0) Then
        Return 0
    EndIf
    QuoteRequestData__sinit = 1
    Object__clinit()
    QuoteRequestData__sv_instance = QuoteRequestData__new_0()
    Return 0
    Return 0
End Function
Function QuoteRequestData__initFields%(this%)
    QuoteRequestData__uset_ID(this, jr_str(jls_e573ab88f9778dcc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestData__uset_PROJECT_INFO(this, jr_str(jls_1ec3da04d785ce8a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestData__uset_CUSTOMER_COMMENTS(this, jr_str(jls_e9f8162228c6aa25))
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestData__uset_BUDGET(this, jr_str(jls_1c664d948e7cc644))
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestData__uset_TIMEFRAME(this, jr_str(jls_38a73f9509e2e6ad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestData__uset_COMMENTS(this, jr_str(jls_70cac78c5405bd55))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequestData__s_getInstance_0%()
    QuoteRequestData__clinit()
    Return QuoteRequestData__sget_instance()
    Return 0
    Return 0
End Function
Function QuoteRequestData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestData__initFields(this)
    Return 0
    Return 0
End Function
Function QuoteRequestData__new_0%()
    Local this%
    QuoteRequestData__clinit()
    this = jnew(jcid_QuoteRequestData, jsize_QuoteRequestData)
    QuoteRequestData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1c664d948e7cc644 "QUOTEREQUEST_BUDGET"
; jstr jls_1ec3da04d785ce8a "QUOTEREQUEST_PROJECT_INFO"
; jstr jls_38a73f9509e2e6ad "QUOTEREQUEST_TIMEFRAME"
; jstr jls_70cac78c5405bd55 "QUOTEREQUEST_COMMENTS"
; jstr jls_e573ab88f9778dcc "QUOTEREQUEST_ID"
; jstr jls_e9f8162228c6aa25 "QUOTEREQUEST_CUSTOMER_COMMENTS"

