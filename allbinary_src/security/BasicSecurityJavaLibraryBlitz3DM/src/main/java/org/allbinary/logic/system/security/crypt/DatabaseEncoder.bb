; jpackage org.allbinary.logic.system.security.crypt
; jclass DatabaseEncoder extends Object
Global DatabaseEncoder__sinit% = 0
Function DatabaseEncoder__clinit%()
    If (DatabaseEncoder__sinit <> 0) Then
        Return 0
    EndIf
    DatabaseEncoder__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DatabaseEncoder__initFields%(this%)
    Return 0
    Return 0
End Function
Function DatabaseEncoder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DatabaseEncoder__initFields(this)
    Return 0
    Return 0
End Function
Function DatabaseEncoder__new_0%()
    Local this%
    DatabaseEncoder__clinit()
    this = jnew(jcid_DatabaseEncoder, jsize_DatabaseEncoder)
    DatabaseEncoder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DatabaseEncoder__s_encode_1__pA%(p_value%)
    Local l_value%, l_array%, l_stringBuffer%, l_index%, jfirst_N69125%, jt_0%, l_e%, l_commonStrings%
    DatabaseEncoder__clinit()
    l_value = p_value
    Repeat
        l_array = l_value
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N69125 = 1
        Repeat
            If (Not jfirst_N69125) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N69125 = 0
            If (Not (l_index < jr_alen(l_array))) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(Byte__new_1(jr_aget(l_array, l_index))))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_index < (jr_alen(l_array) - 1)) Then
                jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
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
        PreLogUtil__s_putOE_4__hSSSU(jgetf_EXCEPTION(l_commonStrings), jr_str(jls_ce3d6a3901a236db), jr_str(jls_5b93625023a1c218), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DatabaseEncoder__s_decode_1__pS%(p_value%)
    Local l_value%, l_tokenizer%, l_vector%, l_size%, l_decode%, l_byteOfData%, l_index%, jfirst_N69908%
    Local jt_0%, l_e%, l_commonStrings%
    DatabaseEncoder__clinit()
    l_value = p_value
    Repeat
        l_tokenizer = Tokenizer__new_1(jgetf_SPACE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_vector = jm_getTokensFromString_2__hSO__xString_BasicArrayListD(l_tokenizer, l_value, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_vector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_decode = jr_newArray(l_size)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_byteOfData = 0
        l_index = 0
        jfirst_N69908 = 1
        Repeat
            If (Not jfirst_N69908) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N69908 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_byteOfData = jr_aget(jgetf_objectArray(l_vector), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jr_aset(l_decode, l_index, Byte__s_parseByte_1__hS(l_byteOfData))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_decode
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
        PreLogUtil__s_putSE_4__hSSSU(jgetf_EXCEPTION(l_commonStrings), jr_str(jls_ce3d6a3901a236db), jr_str(jls_5b93625023a1c218), l_e)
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
; jstr jls_5b93625023a1c218 "decode"
; jstr jls_ce3d6a3901a236db "DatabaseEncoder"

