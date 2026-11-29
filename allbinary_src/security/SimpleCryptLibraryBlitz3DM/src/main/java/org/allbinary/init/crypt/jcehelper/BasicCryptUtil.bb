; jpackage org.allbinary.init.crypt.jcehelper
; jclass BasicCryptUtil extends Object
; jfield BasicCryptUtil logUtil tsUtil XML_START
Global BasicCryptUtil__sinit% = 0
Global BasicCryptUtil__sv_instance% = 0
Function BasicCryptUtil__sget_instance%()
    BasicCryptUtil__clinit()
    Return BasicCryptUtil__sv_instance
    Return 0
End Function
Function BasicCryptUtil__sset_instance%(v%)
    BasicCryptUtil__clinit()
    BasicCryptUtil__sv_instance = v
    Return v
    Return 0
End Function
Function BasicCryptUtil__clinit%()
    If (BasicCryptUtil__sinit <> 0) Then
        Return 0
    EndIf
    BasicCryptUtil__sinit = 1
    Object__clinit()
    BasicCryptUtil__sv_instance = BasicCryptUtil__new_0()
    Return 0
    Return 0
End Function
Function BasicCryptUtil__initFields%(this%)
    BasicCryptUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicCryptUtil__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicCryptUtil__uset_XML_START(this, jr_str(jls_000ae1066d31559d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicCryptUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicCryptUtil__initFields(this)
    Return 0
End Function
Function BasicCryptUtil__new_0%()
    Local this%
    BasicCryptUtil__clinit()
    this = jnew(jcid_BasicCryptUtil, jsize_BasicCryptUtil)
    BasicCryptUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicCryptUtil__s_getInstance_0%()
    BasicCryptUtil__clinit()
    Return BasicCryptUtil__sget_instance()
    Return 0
    Return 0
End Function
Function BasicCryptUtil__m_getDecryptedInputStream_2__pOO%(this%, p_inputStream%, p_cryptInterface%)
    Local l_inputStream%, l_cryptInterface%, l_buffer%, l_ch%, l_decrypted%, l_decryptedString%
    Local l_index%
    l_inputStream = p_inputStream
    l_cryptInterface = p_cryptInterface
    l_buffer = ByteArrayOutputStream__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_ch = 0
    While (1 <> 0)
        l_ch = jm_read_0(l_inputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_ch = ($FFFFFFFF)) Then
            Exit
        EndIf
        jm_write_1__hI(l_buffer, l_ch)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_decrypted = jm_decrypt_1__hU(l_cryptInterface, jm_toByteArray_0(l_buffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_decryptedString = jr_newString1(l_decrypted)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_indexOf_1__hS(l_decryptedString, BasicCryptUtil__uget_XML_START(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_index > 0) Then
        l_decryptedString = jm_substring_1__hI(l_decryptedString, l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ByteArrayInputStream__new_1(jm_getByteArray_1__hS(BasicCryptUtil__uget_tsUtil(this), l_decryptedString))
    Return 0
    Return 0
End Function
; jstr jls_000ae1066d31559d "<?xml"

