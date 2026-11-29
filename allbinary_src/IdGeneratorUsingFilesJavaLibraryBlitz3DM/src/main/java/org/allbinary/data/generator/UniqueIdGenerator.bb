; jpackage org.allbinary.data.generator
; jclass UniqueIdGenerator extends Object implements IdGeneratorInterface
; jfield UniqueIdGenerator logUtil newFile id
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
    UniqueIdGenerator__uset_id(this, 0)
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
    Local l_value%, l_idData%, jt_0%, l_e%, l_commonStrings%
    l_value = p_value
    Repeat
        jm_createNewFile_0(UniqueIdGenerator__uget_newFile(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idData = jm_getInstanceForAbFile_1__hO(DataOutputStreamFactory__s_getInstance_0(), UniqueIdGenerator__uget_newFile(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeLong_1__hI(l_idData, l_value)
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
    UniqueIdGenerator__uset_newFile(this, AbFile__s_createAbFile_1__hS(l_filePathName))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UniqueIdGenerator__m_getNext_0%(this%)
    Local l_idData%, l_idOutData%, l_idFile%, l_idOutFile%, l_idLong%, jt_0%, l_e%, l_commonStrings%
    Local jsave_N73346%
    l_idData = 0
    l_idOutData = 0
    Repeat
        l_idFile = AbFileInputStream__s_createFromAbFile_1__hO(UniqueIdGenerator__uget_newFile(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idData = AbDataInputStream__new_1(l_idFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        UniqueIdGenerator__uset_id(this, jm_readLong_0(l_idData))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idOutFile = AbFileOutputStream__s_createFromAbFile_1__hO(UniqueIdGenerator__uget_newFile(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idOutData = AbDataOutputStream__new_1(l_idOutFile)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeLong_1__hL(l_idOutData, (UniqueIdGenerator__uget_id(this) + 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_idLong = Long__new_1(UniqueIdGenerator__uget_id(this))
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
    jsave_N73346 = jexc
    jexc = 0
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_idData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_1__hO(StreamUtil__s_getInstance_0(), l_idOutData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73346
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

