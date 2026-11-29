; jpackage org.allbinary.logic.system.security.crypt.jcehelper
; jclass KeySpecFactory extends Object
; jfield KeySpecFactory DES DESEDE BLOWFISH
Global KeySpecFactory__sinit% = 0
Global KeySpecFactory__sv_instance% = 0
Function KeySpecFactory__sget_instance%()
    KeySpecFactory__clinit()
    Return KeySpecFactory__sv_instance
    Return 0
End Function
Function KeySpecFactory__sset_instance%(v%)
    KeySpecFactory__clinit()
    KeySpecFactory__sv_instance = v
    Return v
    Return 0
End Function
Function KeySpecFactory__clinit%()
    If (KeySpecFactory__sinit <> 0) Then
        Return 0
    EndIf
    KeySpecFactory__sinit = 1
    Object__clinit()
    KeySpecFactory__sv_instance = KeySpecFactory__new_0()
    Return 0
    Return 0
End Function
Function KeySpecFactory__initFields%(this%)
    KeySpecFactory__uset_DES(this, jr_str(jls_80ac4ad5ef5d9317))
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeySpecFactory__uset_DESEDE(this, jr_str(jls_842c020456c108a2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeySpecFactory__uset_BLOWFISH(this, jr_str(jls_df30d7ec6c752a5a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeySpecFactory__s_getInstance_0%()
    KeySpecFactory__clinit()
    Return KeySpecFactory__sget_instance()
    Return 0
    Return 0
End Function
Function KeySpecFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeySpecFactory__initFields(this)
    Return 0
    Return 0
End Function
Function KeySpecFactory__new_0%()
    Local this%
    KeySpecFactory__clinit()
    this = jnew(jcid_KeySpecFactory, jsize_KeySpecFactory)
    KeySpecFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeySpecFactory__m_getInstance_2__pSA%(this%, p_algorithm%, p_keyData%)
    Local l_algorithm%, l_keyData%, l_tsUtil%, jt_0%, l_e%, l_commonStrings%
    l_algorithm = p_algorithm
    l_keyData = p_keyData
    Repeat
        l_tsUtil = TsUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_2__hSS(l_tsUtil, l_algorithm, KeySpecFactory__uget_DES(this)) = 0) Then
            Return DESKeySpec__new_1(l_keyData)
        ElseIf (jm_compareTo_2__hSS(l_tsUtil, l_algorithm, KeySpecFactory__uget_DESEDE(this)) = 0) Then
            Return DESedeKeySpec__new_1(l_keyData)
        Else
            jthrow(RuntimeException__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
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
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(RuntimeException__new_0())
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
; jstr jls_80ac4ad5ef5d9317 "DES"
; jstr jls_842c020456c108a2 "DESede"
; jstr jls_df30d7ec6c752a5a "Blowfish"

