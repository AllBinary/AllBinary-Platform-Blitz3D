; jpackage org.allbinary.logic.system.security
; jclass AbCryptUtil extends Object
; jfield AbCryptUtil streamUtil
Global AbCryptUtil__sinit% = 0
Global AbCryptUtil__sv_instance% = 0
Function AbCryptUtil__sget_instance%()
    AbCryptUtil__clinit()
    Return AbCryptUtil__sv_instance
    Return 0
End Function
Function AbCryptUtil__sset_instance%(v%)
    AbCryptUtil__clinit()
    AbCryptUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AbCryptUtil__clinit%()
    If (AbCryptUtil__sinit <> 0) Then
        Return 0
    EndIf
    AbCryptUtil__sinit = 1
    Object__clinit()
    AbCryptUtil__sv_instance = AbCryptUtil__new_0()
    Return 0
    Return 0
End Function
Function AbCryptUtil__initFields%(this%)
    AbCryptUtil__uset_streamUtil(this, StreamUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbCryptUtil__s_getInstance_0%()
    AbCryptUtil__clinit()
    Return AbCryptUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AbCryptUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbCryptUtil__initFields(this)
    Return 0
    Return 0
End Function
Function AbCryptUtil__new_0%()
    Local this%
    AbCryptUtil__clinit()
    this = jnew(jcid_AbCryptUtil, jsize_AbCryptUtil)
    AbCryptUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbCryptUtil__m_decrypt_2__pOS%(this%, p_inputStream%, p_key%)
    Local l_inputStream%, l_key%, l_outputStream%, l_abCrypt%, jsave_N68465%
    l_inputStream = p_inputStream
    l_key = p_key
    l_outputStream = 0
    Repeat
        l_outputStream = jm_get_3__hOOA(AbCryptUtil__uget_streamUtil(this), l_inputStream, ByteArrayOutputStream__new_0(), jr_newArray(16384))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_abCrypt = AbCrypt__new_1(jgetf_DESEDE(KeySpecFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_init_1__hS(l_abCrypt, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_decrypt_1__hU(l_abCrypt, jm_toByteArray_0(l_outputStream))
        Exit
    Forever
    jsave_N68465 = jexc
    jexc = 0
    jm_close_1__hO(AbCryptUtil__uget_streamUtil(this), l_outputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_1__hO(AbCryptUtil__uget_streamUtil(this), l_inputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N68465
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

