; jpackage org.allbinary.logic.io.path
; jclass AbPath extends Object
; jfield AbPath commonSeps abPathData abPathUtil EMPTY_STRING schema path nameP hasSchemaP numberOfSeps
Global AbPath__sinit% = 0
Global AbPath__sv_NETWORK_SEP% = 0
Function AbPath__sget_NETWORK_SEP%()
    AbPath__clinit()
    Return AbPath__sv_NETWORK_SEP
    Return 0
End Function
Function AbPath__sset_NETWORK_SEP%(v%)
    AbPath__clinit()
    AbPath__sv_NETWORK_SEP = v
    Return v
    Return 0
End Function
Function AbPath__clinit%()
    If (AbPath__sinit <> 0) Then
        Return 0
    EndIf
    AbPath__sinit = 1
    Object__clinit()
    AbPath__sv_NETWORK_SEP = jr_str(jls_fb256b96ee496724)
    Return 0
    Return 0
End Function
Function AbPath__initFields%(this%)
    AbPath__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPath__uset_abPathData(this, AbPathData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPath__uset_abPathUtil(this, PathUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPath__uset_EMPTY_STRING(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPath__uset_schema(this, AbPath__uget_EMPTY_STRING(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPath__uset_path(this, AbPath__uget_EMPTY_STRING(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPath__uset_nameP(this, AbPath__uget_EMPTY_STRING(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPath__uset_hasSchemaP(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPath__uset_numberOfSeps(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbPath__s_createAbPath_0%()
    Local l_EMPTY_STRING%, jreturn_N66708%, jt_0%, l_ex%
    AbPath__clinit()
    Repeat
        l_EMPTY_STRING = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jreturn_N66708 = AbPath__new_2(l_EMPTY_STRING, l_EMPTY_STRING)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jreturn_N66708
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_ex = jexc
        jexc = 0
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
Function AbPath__init_2%(this%, p_aPath%, p_name%)
    Local l_aPath%, l_name%, l_stringValidationUtil%
    l_aPath = p_aPath
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPath__initFields(this)
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_aPath) = 0) Then
        AbPath__uset_schema(this, jm_getSchema_1__hS(this, l_aPath))
        If (jexc <> 0) Then
            Return 0
        EndIf
        AbPath__uset_nameP(this, l_name)
        AbPath__uset_path(this, jm_adjustEnd_1__hS(AbPath__uget_abPathUtil(this), jm_adjust_1__hO(AbPath__uget_abPathUtil(this), jm_getPathFromPath_1__hS(this, l_aPath))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_init_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isEmpty_1__hS(l_stringValidationUtil, l_name) = 0) Then
            AbPath__uset_nameP(this, l_name)
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AbPath__new_2%(p_aPath%, p_name%)
    Local this%
    AbPath__clinit()
    this = jnew(jcid_AbPath, jsize_AbPath)
    AbPath__init_2(this, p_aPath, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbPath__m_init_0%(this%)
    AbPath__uset_schema(this, AbPath__uget_EMPTY_STRING(this))
    jm_setPath_1__hS(this, jgetf_SEPARATOR(AbPath__uget_abPathData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPath__uset_nameP(this, AbPath__uget_EMPTY_STRING(this))
    Return 0
    Return 0
End Function
Function AbPath__m_getSchema_1__pS%(this%, p_aPath%)
    Local l_aPath%, l_beginIndex%
    l_aPath = p_aPath
    l_beginIndex = jm_indexOf_1__hS(l_aPath, jgetf_COLON(AbPath__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_beginIndex >= 0) Then
        AbPath__uset_hasSchemaP(this, 1)
        Return jm_substring_2__hII(l_aPath, 0, l_beginIndex)
    EndIf
    AbPath__uset_hasSchemaP(this, 0)
    Return AbPath__uget_EMPTY_STRING(this)
    Return 0
    Return 0
End Function
Function AbPath__m_hasSchema_0%(this%)
    Return AbPath__uget_hasSchemaP(this)
    Return 0
    Return 0
End Function
Function AbPath__m_getPathFromPath_1__pS%(this%, p_aPath%)
    Local l_aPath%, l_filePathData%, l_tempPath%, l_beginIndex%, jt_0%
    l_aPath = p_aPath
    l_filePathData = FilePathData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tempPath = l_aPath
    If (jm_hasSchema_0(this) = 0) Then
        l_tempPath = jm_adjustStart_1__hS(AbPath__uget_abPathUtil(this), l_tempPath)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_beginIndex = jm_indexOf_1__hS(l_tempPath, jgetf_COLON(AbPath__uget_commonSeps(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_beginIndex >= 0) Then
            l_beginIndex = (l_beginIndex + 1)
            Repeat
                jt_0 = (jm_charAt_1__hI(l_tempPath, l_beginIndex) = jgetf_SEPARATORCHAR(AbPath__uget_abPathData(this)))
                If Not jt_0 Then
                    jt_0 = (jm_charAt_1__hI(l_tempPath, l_beginIndex) = jgetf_SEPARATORCHAR(l_filePathData))
                EndIf
                If Not jt_0 Then Exit
                l_beginIndex = (l_beginIndex + 1)
                AbPath__uset_numberOfSeps(this, (AbPath__uget_numberOfSeps(this) + 1))
                If (AbPath__uget_numberOfSeps(this) > 2) Then
                    jthrow(Exception__new_1(jr_str(jls_74ffc70fceceb05c)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_tempPath = jm_substring_2__hII(l_tempPath, l_beginIndex, jm_length_0(l_tempPath))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return l_tempPath
    Return 0
    Return 0
End Function
Function AbPath__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    AbPath__uset_nameP(this, l_name)
    Return 0
    Return 0
End Function
Function AbPath__m_getName_0%(this%)
    Return AbPath__uget_nameP(this)
    Return 0
    Return 0
End Function
Function AbPath__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_hasSchema_0(this) <> 0) Then
        jm_append_1__hS(l_stringBuffer, AbPath__uget_schema(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, AbPath__sget_NETWORK_SEP())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hO(l_stringBuffer, jm_getPath_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, AbPath__uget_nameP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function AbPath__m_toFileSystemString_0%(this%)
    Local l_filePathData%, l_stringBuffer%
    If (jm_hasSchema_0(this) <> 0) Then
        l_filePathData = FilePathData__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, AbPath__uget_schema(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_COLON(AbPath__uget_commonSeps(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_PATH_START(l_filePathData))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, FilePathUtil__s_adjust_1__hO(jm_getPath_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, AbPath__uget_nameP(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_toString_0(l_stringBuffer)
    Else
        Return jr_concat(FilePathUtil__s_adjust_1__hO(jm_getPath_0(this)), AbPath__uget_nameP(this))
    EndIf
    Return 0
    Return 0
End Function
Function AbPath__m_getPath_0%(this%)
    Return AbPath__uget_path(this)
    Return 0
    Return 0
End Function
Function AbPath__m_setPath_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    AbPath__uset_path(this, l_path)
    Return 0
    Return 0
End Function
; jstr jls_74ffc70fceceb05c "Should Not Have More Than Two Seps"
; jstr jls_fb256b96ee496724 ":/"

