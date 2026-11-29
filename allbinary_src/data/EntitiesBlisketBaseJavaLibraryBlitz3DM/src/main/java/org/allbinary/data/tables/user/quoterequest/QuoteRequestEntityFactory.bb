; jpackage org.allbinary.data.tables.user.quoterequest
; jclass QuoteRequestEntityFactory extends Object
; jfield QuoteRequestEntityFactory logUtil
Global QuoteRequestEntityFactory__sinit% = 0
Global QuoteRequestEntityFactory__sv_instance% = 0
Function QuoteRequestEntityFactory__sget_instance%()
    QuoteRequestEntityFactory__clinit()
    Return QuoteRequestEntityFactory__sv_instance
    Return 0
End Function
Function QuoteRequestEntityFactory__sset_instance%(v%)
    QuoteRequestEntityFactory__clinit()
    QuoteRequestEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function QuoteRequestEntityFactory__clinit%()
    If (QuoteRequestEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    QuoteRequestEntityFactory__sinit = 1
    Object__clinit()
    QuoteRequestEntityFactory__sv_instance = QuoteRequestEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function QuoteRequestEntityFactory__initFields%(this%)
    QuoteRequestEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequestEntityFactory__s_getInstance_0%()
    QuoteRequestEntityFactory__clinit()
    Return QuoteRequestEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function QuoteRequestEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function QuoteRequestEntityFactory__new_0%()
    Local this%
    QuoteRequestEntityFactory__clinit()
    this = jnew(jcid_QuoteRequestEntityFactory, jsize_QuoteRequestEntityFactory)
    QuoteRequestEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function QuoteRequestEntityFactory__m_getQuoteRequestEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return QuoteRequestEntity__new_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(QuoteRequestEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

