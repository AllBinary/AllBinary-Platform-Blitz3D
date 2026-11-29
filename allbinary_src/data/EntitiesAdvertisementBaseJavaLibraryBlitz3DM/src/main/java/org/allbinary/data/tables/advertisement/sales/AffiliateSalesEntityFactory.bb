; jpackage org.allbinary.data.tables.advertisement.sales
; jclass AffiliateSalesEntityFactory extends Object
Global AffiliateSalesEntityFactory__sinit% = 0
Global AffiliateSalesEntityFactory__sv_CLASSNAME% = 0
Function AffiliateSalesEntityFactory__sget_CLASSNAME%()
    AffiliateSalesEntityFactory__clinit()
    Return AffiliateSalesEntityFactory__sv_CLASSNAME
    Return 0
End Function
Function AffiliateSalesEntityFactory__sset_CLASSNAME%(v%)
    AffiliateSalesEntityFactory__clinit()
    AffiliateSalesEntityFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Function AffiliateSalesEntityFactory__clinit%()
    If (AffiliateSalesEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    AffiliateSalesEntityFactory__sinit = 1
    Object__clinit()
    AffiliateSalesEntityFactory__sv_CLASSNAME = jr_str(jls_4cc19a6f2e4db97f)
    Return 0
    Return 0
End Function
Function AffiliateSalesEntityFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AffiliateSalesEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AffiliateSalesEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AffiliateSalesEntityFactory__new_0%()
    Local this%
    AffiliateSalesEntityFactory__clinit()
    this = jnew(jcid_AffiliateSalesEntityFactory, jsize_AffiliateSalesEntityFactory)
    AffiliateSalesEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AffiliateSalesEntityFactory__s_getInstance_0%()
    Local l_logUtil%, jt_0%, l_e%, l_commonStrings%
    AffiliateSalesEntityFactory__clinit()
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return AffiliateSalesEntity__new_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_2fd05e898fcff9ab), jgetf_GET_INSTANCE(l_commonStrings), l_e)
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
; jstr jls_2fd05e898fcff9ab "AffiliateEntityFactory"
; jstr jls_4cc19a6f2e4db97f "org.allbinary.data.tables.AffiliatesSalesEntity"

