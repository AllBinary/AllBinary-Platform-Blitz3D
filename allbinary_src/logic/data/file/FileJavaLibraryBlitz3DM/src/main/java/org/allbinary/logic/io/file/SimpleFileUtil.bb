; jpackage org.allbinary.logic.io.file
; jclass SimpleFileUtil extends Object
; jfield SimpleFileUtil logUtil NULL_WRITER NULL_READER commonStrings nullUtil streamUtil
Global SimpleFileUtil__sinit% = 0
Global SimpleFileUtil__sv_instance% = 0
Function SimpleFileUtil__sget_instance%()
    SimpleFileUtil__clinit()
    Return SimpleFileUtil__sv_instance
    Return 0
End Function
Function SimpleFileUtil__sset_instance%(v%)
    SimpleFileUtil__clinit()
    SimpleFileUtil__sv_instance = v
    Return v
    Return 0
End Function
Function SimpleFileUtil__clinit%()
    If (SimpleFileUtil__sinit <> 0) Then
        Return 0
    EndIf
    SimpleFileUtil__sinit = 1
    Object__clinit()
    SimpleFileUtil__sv_instance = SimpleFileUtil__new_0()
    Return 0
    Return 0
End Function
Function SimpleFileUtil__initFields%(this%)
    SimpleFileUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleFileUtil__uset_NULL_WRITER(this, SimpleFileUtil__s_nullWriter_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleFileUtil__uset_NULL_READER(this, SimpleFileUtil__s_nullReader_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleFileUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleFileUtil__uset_nullUtil(this, NullUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleFileUtil__uset_streamUtil(this, StreamUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimpleFileUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SimpleFileUtil__initFields(this)
    Return 0
End Function
Function SimpleFileUtil__new_0%()
    Local this%
    SimpleFileUtil__clinit()
    this = jnew(jcid_SimpleFileUtil, jsize_SimpleFileUtil)
    SimpleFileUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimpleFileUtil__s_getInstance_0%()
    SimpleFileUtil__clinit()
    Return SimpleFileUtil__sget_instance()
    Return 0
    Return 0
End Function
Function SimpleFileUtil__s_nullOutputStream_0%()
    SimpleFileUtil__clinit()
    Return NullOutputStream__sget_NULL_OUTPUT_STREAM()
    Return 0
    Return 0
End Function
Function SimpleFileUtil__s_nullWriter_0%()
    SimpleFileUtil__clinit()
    Return NullWriter__sget_NULL_WRITER()
    Return 0
    Return 0
End Function
Function SimpleFileUtil__s_nullReader_0%()
    SimpleFileUtil__clinit()
    Return NullReader__sget_NULL_READER()
    Return 0
    Return 0
End Function
Function SimpleFileUtil__m_loadFileAsList_3__pOIA%(this%, p_inputStream%, p_max%, p_byteArray1%)
    Local l_inputStream%, l_max%, l_byteArray1%
    l_inputStream = p_inputStream
    l_max = p_max
    l_byteArray1 = p_byteArray1
    Return jm_loadFileAsListReturnLine_4__hOIAI(this, l_inputStream, l_max, l_byteArray1, 0)
    Return 0
    Return 0
End Function
Function SimpleFileUtil__m_loadFileAsListReturnLine_4__pOIAI%(this%, p_inputStream%, p_max%, p_byteArray1%, p_includeReturnLine%)
    Local l_inputStream%, l_max%, l_byteArray1%, l_includeReturnLine%, l_stringList%, l_byteArray%
    Local l_outputStream2%, jt_0%, l_e%, l_size%, l_index%, l_startIndex%, l_returnLine%, jt_1%
    Local jt_2%, l_s%
    l_inputStream = p_inputStream
    l_max = p_max
    l_byteArray1 = p_byteArray1
    l_includeReturnLine = p_includeReturnLine
    l_stringList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_inputStream = 0) Then
        Return l_stringList
    EndIf
    l_byteArray = jgetf_NULL_BYTE_ARRAY(SimpleFileUtil__uget_nullUtil(this))
    Repeat
        l_outputStream2 = ByteArrayOutputStream__new_1(l_max)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_byteArray = jm_getByteArray_3__hOOA(SimpleFileUtil__uget_streamUtil(this), l_inputStream, l_outputStream2, l_byteArray1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_close_1__hO__xInputStream(SimpleFileUtil__uget_streamUtil(this), l_inputStream)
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
        jm_close_1__hO__xInputStream(SimpleFileUtil__uget_streamUtil(this), l_inputStream)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(SimpleFileUtil__uget_logUtil(this), jgetf_EXCEPTION(SimpleFileUtil__uget_commonStrings(this)), this, jgetf_ADD(SimpleFileUtil__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_byteArray = 0) Then
        Return l_stringList
    EndIf
    l_size = jr_alen(l_byteArray)
    l_index = 0
    l_startIndex = 0
    l_returnLine = 0
    While (l_index < l_size)
        l_startIndex = l_index
        Repeat
            jt_1 = (l_index < (l_size - 1))
            If jt_1 Then
                jt_1 = (jr_aget(l_byteArray, l_index) <> jr_i8(10))
            EndIf
            If Not jt_1 Then Exit
            l_index = (l_index + 1)
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_includeReturnLine = 0) Then
            jt_2 = (l_index > 0)
            If jt_2 Then
                jt_2 = (jr_aget(l_byteArray, (l_index - 1)) = jr_i8(13))
            EndIf
            If jt_2 Then
                l_returnLine = 1
            Else
                l_returnLine = 0
            EndIf
        EndIf
        l_s = jr_newString3(l_byteArray, l_startIndex, ((((l_index + l_includeReturnLine) - l_returnLine) - l_startIndex)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_stringList, l_s)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_stringList
    Return 0
    Return 0
End Function
Function SimpleFileUtil__m_createStringFromArrayOfStrings_1__pA%(this%, p_stringArray%)
    Local l_stringArray%, l_stringMaker%, l_size%, l_index%, jfirst_N73413%
    l_stringArray = p_stringArray
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_stringArray)
    l_index = 0
    jfirst_N73413 = 1
    Repeat
        If (Not jfirst_N73413) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73413 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringMaker, jr_aget(l_stringArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringMaker)
    Return 0
    Return 0
End Function

