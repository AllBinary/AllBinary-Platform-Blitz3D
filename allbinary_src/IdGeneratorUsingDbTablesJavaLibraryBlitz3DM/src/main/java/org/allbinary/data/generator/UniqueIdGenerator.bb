; jpackage org.allbinary.data.generator
; jclass UniqueIdGenerator extends Object implements IdGeneratorInterface
; jfield UniqueIdGenerator logUtil idGeneratorEntity name
Global UniqueIdGenerator__sinit% = 0
Global UniqueIdGenerator__sv_EXT% = 0
Function UniqueIdGenerator__sget_EXT%()
    UniqueIdGenerator__clinit()
    Return UniqueIdGenerator__sv_EXT
    Return 0
End Function
Function UniqueIdGenerator__sset_EXT%(v%)
    UniqueIdGenerator__clinit()
    UniqueIdGenerator__sv_EXT = v
    Return v
    Return 0
End Function
Function UniqueIdGenerator__clinit%()
    If (UniqueIdGenerator__sinit <> 0) Then
        Return 0
    EndIf
    UniqueIdGenerator__sinit = 1
    Object__clinit()
    UniqueIdGenerator__sv_EXT = jr_str(jls_4fdb334724866087)
    Return 0
    Return 0
End Function
Function UniqueIdGenerator__initFields%(this%)
    UniqueIdGenerator__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UniqueIdGenerator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UniqueIdGenerator__initFields(this)
    UniqueIdGenerator__uset_idGeneratorEntity(this, IdGeneratorEntityFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UniqueIdGenerator__new_0%()
    Local this%
    UniqueIdGenerator__clinit()
    this = jnew(jcid_UniqueIdGenerator, jsize_UniqueIdGenerator)
    UniqueIdGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UniqueIdGenerator__m_initialize_1__pI%(this%, p_value%)
    Local l_value%, l_vector%, jt_0%, l_e%, l_commonStrings%
    l_value = p_value
    Repeat
        l_vector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, UniqueIdGenerator__uget_name(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_toString_0(Long__s_valueOf_1__hI(l_value)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insert_1__hO(UniqueIdGenerator__uget_idGeneratorEntity(this), l_vector)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_IDLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(UniqueIdGenerator__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_30db597822c6e06c), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UniqueIdGenerator__m_setFile_2__pSS%(this%, p_filePathName%, p_name%)
    Local l_filePathName%, l_name%
    l_filePathName = p_filePathName
    l_name = p_name
    UniqueIdGenerator__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function UniqueIdGenerator__m_getNext_0%(this%)
    Local l_idLong%, l_newValue%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_idLong = jm_get_1__hS(UniqueIdGenerator__uget_idGeneratorEntity(this), UniqueIdGenerator__uget_name(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newValue = Long__s_valueOf_1__hL((jm_longValue_0(l_idLong) + 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_2__hSO(UniqueIdGenerator__uget_idGeneratorEntity(this), UniqueIdGenerator__uget_name(this), l_newValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_idLong)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_IDLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(UniqueIdGenerator__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_8aa07233233e2a38), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_902b0d55fddef6f8)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_30db597822c6e06c "initialize"
; jstr jls_4fdb334724866087 ".unq"
; jstr jls_8aa07233233e2a38 "getNext"
; jstr jls_902b0d55fddef6f8 "Error"

