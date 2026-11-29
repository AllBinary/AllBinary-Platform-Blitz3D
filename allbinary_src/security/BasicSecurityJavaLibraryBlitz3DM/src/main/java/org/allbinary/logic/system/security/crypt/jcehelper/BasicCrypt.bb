; jpackage org.allbinary.logic.system.security.crypt.jcehelper
; jclass BasicCrypt extends Object implements CryptInterface
; jfield BasicCrypt byteUtil key
Global BasicCrypt__sinit% = 0
Function BasicCrypt__clinit%()
    If (BasicCrypt__sinit <> 0) Then
        Return 0
    EndIf
    BasicCrypt__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicCrypt__initFields%(this%)
    BasicCrypt__uset_byteUtil(this, ByteUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicCrypt__init_1%(this%, p_keyAsString%)
    Local l_keyAsString%, l_key%, jt_0%, l_e%, l_commonStrings%
    l_keyAsString = p_keyAsString
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicCrypt__initFields(this)
    l_key = jgetf_NULL_BYTE_ARRAY(NullUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_key = jm_getByteArray_1__hS(TsUtil__s_getInstance_0(), l_keyAsString)
        If (jexc <> 0) Then
            Exit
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
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_0d588d742dfa58ee), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicCrypt__uset_key(this, l_key)
    Return 0
    Return 0
End Function
Function BasicCrypt__new_1%(p_keyAsString%)
    Local this%
    BasicCrypt__clinit()
    this = jnew(jcid_BasicCrypt, jsize_BasicCrypt)
    BasicCrypt__init_1(this, p_keyAsString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicCrypt__m_encrypt_1__pA%(this%, p_array%)
    Local l_array%, jt_0%, l_e%
    l_array = p_array
    Repeat
        Return jm_mutilate_1__hA(this, l_array)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jr_str(jls_8d1ed60732e4dea1), this, jr_str(jls_53c82eba31f6d416), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_BYTE_ARRAY(NullUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicCrypt__m_decrypt_1__pA%(this%, p_array%)
    Local l_array%, jt_0%, l_e%
    l_array = p_array
    Repeat
        Return jm_mutilate_1__hA(this, l_array)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jr_str(jls_5bab3f834aac0bf1), this, jr_str(jls_9a2d8ce3ffdcdf21), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_BYTE_ARRAY(NullUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicCrypt__m_mutilate_1__pA%(this%, p_array%)
    Local l_array%, l_value%, l_index%, jfirst_N67760%
    l_array = p_array
    l_value = 0
    l_index = 0
    jfirst_N67760 = 1
    Repeat
        If (Not jfirst_N67760) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67760 = 0
        If (Not (l_index < jr_alen(BasicCrypt__uget_key(this)))) Then
            Exit
        EndIf
        l_value = jr_aget(BasicCrypt__uget_key(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_array = jm_xor_2__hAI(BasicCrypt__uget_byteUtil(this), l_array, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_array
    Return 0
    Return 0
End Function
; jstr jls_0d588d742dfa58ee "AbCrypt(alg,key)"
; jstr jls_53c82eba31f6d416 "encrypt"
; jstr jls_5bab3f834aac0bf1 "decrypt Failed"
; jstr jls_8d1ed60732e4dea1 "Encrypt Failed"
; jstr jls_9a2d8ce3ffdcdf21 "decrypt"

