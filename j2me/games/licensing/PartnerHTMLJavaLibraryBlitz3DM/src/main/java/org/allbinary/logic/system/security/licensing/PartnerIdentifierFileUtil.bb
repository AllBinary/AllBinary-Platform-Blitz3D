; jpackage org.allbinary.logic.system.security.licensing
; jclass PartnerIdentifierFileUtil extends Object
; jfield PartnerIdentifierFileUtil logUtil FILE_NAME
Global PartnerIdentifierFileUtil__sinit% = 0
Global PartnerIdentifierFileUtil__sv_instance% = 0
Function PartnerIdentifierFileUtil__sget_instance%()
    PartnerIdentifierFileUtil__clinit()
    Return PartnerIdentifierFileUtil__sv_instance
    Return 0
End Function
Function PartnerIdentifierFileUtil__sset_instance%(v%)
    PartnerIdentifierFileUtil__clinit()
    PartnerIdentifierFileUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PartnerIdentifierFileUtil__clinit%()
    If (PartnerIdentifierFileUtil__sinit <> 0) Then
        Return 0
    EndIf
    PartnerIdentifierFileUtil__sinit = 1
    Object__clinit()
    PartnerIdentifierFileUtil__sv_instance = PartnerIdentifierFileUtil__new_0()
    Return 0
    Return 0
End Function
Function PartnerIdentifierFileUtil__initFields%(this%)
    PartnerIdentifierFileUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PartnerIdentifierFileUtil__uset_FILE_NAME(this, jr_str(jls_57d512a01b5bf891))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PartnerIdentifierFileUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PartnerIdentifierFileUtil__initFields(this)
    Return 0
End Function
Function PartnerIdentifierFileUtil__new_0%()
    Local this%
    PartnerIdentifierFileUtil__clinit()
    this = jnew(jcid_PartnerIdentifierFileUtil, jsize_PartnerIdentifierFileUtil)
    PartnerIdentifierFileUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PartnerIdentifierFileUtil__s_getInstance_0%()
    PartnerIdentifierFileUtil__clinit()
    Return PartnerIdentifierFileUtil__sget_instance()
    Return 0
    Return 0
End Function
Function PartnerIdentifierFileUtil__m_get_0%(this%)
    Local l_resourceUtil%, l_partnerString%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_resourceUtil = ResourceUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_partnerString = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_partnerString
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
        jm_put_4__hSOSU(PartnerIdentifierFileUtil__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_STRING(StringUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_57d512a01b5bf891 "partner.txt"

