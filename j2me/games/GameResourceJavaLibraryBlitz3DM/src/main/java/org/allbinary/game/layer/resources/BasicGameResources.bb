; jpackage org.allbinary.game.layer.resources
; jclass BasicGameResources extends Object
; jfield BasicGameResources logUtil RESOURCE RESOURCE_DESTROY
Global BasicGameResources__sinit% = 0
Global BasicGameResources__sv_stringBuffer% = 0
Function BasicGameResources__sget_stringBuffer%()
    BasicGameResources__clinit()
    Return BasicGameResources__sv_stringBuffer
    Return 0
End Function
Function BasicGameResources__sset_stringBuffer%(v%)
    BasicGameResources__clinit()
    BasicGameResources__sv_stringBuffer = v
    Return v
    Return 0
End Function
Function BasicGameResources__clinit%()
    If (BasicGameResources__sinit <> 0) Then
        Return 0
    EndIf
    BasicGameResources__sinit = 1
    Object__clinit()
    BasicGameResources__sv_stringBuffer = StringMaker__new_0()
    Return 0
    Return 0
End Function
Function BasicGameResources__initFields%(this%)
    BasicGameResources__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGameResources__uset_RESOURCE(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGameResources__uset_RESOURCE_DESTROY(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGameResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGameResources__initFields(this)
    Return 0
    Return 0
End Function
Function BasicGameResources__new_0%()
    Local this%
    BasicGameResources__clinit()
    this = jnew(jcid_BasicGameResources, jsize_BasicGameResources)
    BasicGameResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGameResources__m_init_2__pSA%(this%, p_ROOT%, p_SIZE%)
    Local l_ROOT%, l_SIZE%, l_scale%, jt_0%, jt_1%, l_e%, l_commonStrings%
    l_ROOT = p_ROOT
    l_SIZE = p_SIZE
    Repeat
        l_scale = jm_intValue_0(jm_getValue_0(jgetf_SCALE(GameConfigurationCentral__s_getInstance_0())))
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_scale > 1)
        If jt_0 Then
            jt_0 = ((l_scale - 1) < jr_alen(l_SIZE))
        EndIf
        If jt_0 Then
            jm_append_2__hSS(this, l_ROOT, jr_aget(l_SIZE, (l_scale - 1)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jthrow(Exception__new_1(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_cf1a3d63e2b08e50)), l_scale))))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(BasicGameResources__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_INIT(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGameResources__m_append_2__pSS%(this%, p_ROOT%, p_sizeString%)
    Local l_ROOT%, l_sizeString%, l_DESTROY%, l_string%
    l_ROOT = p_ROOT
    l_sizeString = p_sizeString
    l_DESTROY = jr_str(jls_a13602fe448ade02)
    l_string = jm_getString_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(BasicGameResources__sget_stringBuffer(), 0, jm_length_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_ROOT)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_sizeString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGameResources__uset_RESOURCE(this, jm_toString_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(BasicGameResources__sget_stringBuffer(), 0, jm_length_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_ROOT)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_DESTROY)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(BasicGameResources__sget_stringBuffer(), l_sizeString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGameResources__uset_RESOURCE_DESTROY(this, jm_toString_0(BasicGameResources__sget_stringBuffer()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGameResources__m_getString_0%(this%)
    Return jm_getName_0(GameGraphicsResourceUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
; jstr jls_a13602fe448ade02 "_destroy"
; jstr jls_cf1a3d63e2b08e50 "Invalid Value: "

