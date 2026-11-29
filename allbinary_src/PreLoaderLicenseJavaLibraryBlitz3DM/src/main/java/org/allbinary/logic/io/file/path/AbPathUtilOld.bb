; jpackage org.allbinary.logic.io.file.path
; jclass AbPathUtilOld extends Object
; jfield AbPathUtilOld logUtil abPathData filePathData
Global AbPathUtilOld__sinit% = 0
Global AbPathUtilOld__sv_instance% = 0
Function AbPathUtilOld__sget_instance%()
    AbPathUtilOld__clinit()
    Return AbPathUtilOld__sv_instance
    Return 0
End Function
Function AbPathUtilOld__sset_instance%(v%)
    AbPathUtilOld__clinit()
    AbPathUtilOld__sv_instance = v
    Return v
    Return 0
End Function
Global AbPathUtilOld__sv_MIN% = 0
Function AbPathUtilOld__sget_MIN%()
    AbPathUtilOld__clinit()
    Return AbPathUtilOld__sv_MIN
    Return 0
End Function
Function AbPathUtilOld__sset_MIN%(v%)
    AbPathUtilOld__clinit()
    AbPathUtilOld__sv_MIN = v
    Return v
    Return 0
End Function
Function AbPathUtilOld__clinit%()
    If (AbPathUtilOld__sinit <> 0) Then
        Return 0
    EndIf
    AbPathUtilOld__sinit = 1
    Object__clinit()
    AbPathUtilOld__sv_instance = AbPathUtilOld__new_0()
    AbPathUtilOld__sv_MIN = 4
    Return 0
    Return 0
End Function
Function AbPathUtilOld__initFields%(this%)
    AbPathUtilOld__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPathUtilOld__uset_abPathData(this, AbPathData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPathUtilOld__uset_filePathData(this, FilePathData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbPathUtilOld__s_getInstance_0%()
    AbPathUtilOld__clinit()
    Return AbPathUtilOld__sget_instance()
    Return 0
    Return 0
End Function
Function AbPathUtilOld__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPathUtilOld__initFields(this)
    Return 0
    Return 0
End Function
Function AbPathUtilOld__new_0%()
    Local this%
    AbPathUtilOld__clinit()
    this = jnew(jcid_AbPathUtilOld, jsize_AbPathUtilOld)
    AbPathUtilOld__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbPathUtilOld__m_getExtension_1__pO%(this%, p_abFilePath%)
    Local l_abFilePath%
    l_abFilePath = p_abFilePath
    Return jm_getExtension_1__hS(this, jm_toString_0(l_abFilePath))
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_getExtension_1__pO%(this%, p_abPath%)
    Local l_abPath%
    l_abPath = p_abPath
    Return jm_getExtension_1__hS(this, jm_toString_0(l_abPath))
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_getExtension_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_beginIndex%, l_extension%
    l_filePath = p_filePath
    If (jm_length_0(l_filePath) < AbPathUtilOld__sget_MIN()) Then
        jthrow(Exception__new_1(jr_str(jls_5be4d82b06d45158)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_beginIndex = (jm_length_0(l_filePath) - AbPathUtilOld__sget_MIN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_extension = jm_substring_1__hI(l_filePath, (l_beginIndex + 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(AbPathUtilOld__uget_logUtil(this), jr_concat(jr_str(jls_264fcdcc5d5f7080), l_extension), this, jr_str(jls_05305930b8b313cd))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_extension
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_getWithoutExtension_1__pO%(this%, p_abFilePath%)
    Local l_abFilePath%
    l_abFilePath = p_abFilePath
    Return jm_getWithoutExtension_1__hS(this, jm_toString_0(l_abFilePath))
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_getWithoutExtension_1__pO%(this%, p_abPath%)
    Local l_abPath%
    l_abPath = p_abPath
    Return jm_getWithoutExtension_1__hS(this, jm_toString_0(l_abPath))
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_getWithoutExtension_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_endIndex%, l_pathWithoutExtension%
    l_filePath = p_filePath
    If (jm_length_0(l_filePath) < AbPathUtilOld__sget_MIN()) Then
        jthrow(Exception__new_1(jr_str(jls_5be4d82b06d45158)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_endIndex = (jm_length_0(l_filePath) - AbPathUtilOld__sget_MIN())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathWithoutExtension = jm_substring_2__hII(l_filePath, 0, l_endIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(AbPathUtilOld__uget_logUtil(this), jr_concat(jr_str(jls_da504ef1f9ad665e), l_pathWithoutExtension), this, jr_str(jls_e3e1055b33a8d261))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_pathWithoutExtension
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_isValid_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    If (jm_isValidStart_1__hS(this, l_path) <> 0) Then
        If (jm_isValidEnd_1__hS(this, l_path) <> 0) Then
            Return 1
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_isValidStart_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    If (jm_charAt_1__hI(l_path, 0) = jgetf_SEPARATORCHAR(AbPathUtilOld__uget_abPathData(this))) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_isValidEnd_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_path) <> 0) Then
        Return 0
    EndIf
    If (jm_charAt_1__hI(l_path, (jm_length_0(l_path) - 1)) = jgetf_SEPARATORCHAR(AbPathUtilOld__uget_abPathData(this))) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_adjustStart_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    If (jm_isValidStart_1__hS(this, l_path) = 0) Then
        l_path = jr_concat(jgetf_SEPARATOR(AbPathUtilOld__uget_abPathData(this)), l_path)
    EndIf
    Return l_path
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_adjustEnd_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    If (jm_isValidEnd_1__hS(this, l_path) = 0) Then
        l_path = jr_concat(l_path, jgetf_SEPARATOR(AbPathUtilOld__uget_abPathData(this)))
    EndIf
    Return l_path
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_adjust_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_path) <> 0) Then
        Return jgetf_SEPARATOR(AbPathUtilOld__uget_abPathData(this))
    EndIf
    If (jm_indexOf_1__hS(l_path, jr_str(jls_28d397e87306b863)) >= 0) Then
        l_path = String__m_replaceChar_2(l_path, 92, jgetf_SEPARATORCHAR(AbPathUtilOld__uget_abPathData(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_path
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_getNameFromPath_1__pS%(this%, p_categoryPath%)
    Local l_categoryPath%, l_endIndex%, l_categoryName%
    l_categoryPath = p_categoryPath
    l_endIndex = jm_lastIndexOf_1__hS(l_categoryPath, jgetf_SEPARATOR(AbPathUtilOld__uget_abPathData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_endIndex < 0) Then
        l_endIndex = String__m_lastIndexOfChar_1(l_categoryPath, jgetf_SEPARATORCHAR(AbPathUtilOld__uget_filePathData(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_endIndex < 0) Then
        Return l_categoryPath
    EndIf
    If (jm_length_0(l_categoryPath) = (l_endIndex + 1)) Then
        l_categoryName = jm_substring_2__hII(l_categoryPath, 0, l_endIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_getNameFromPath_1__hS(this, l_categoryName)
    Else
        l_categoryName = jm_substring_1__hI(l_categoryPath, (l_endIndex + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_categoryName
    EndIf
    Return 0
    Return 0
End Function
Function AbPathUtilOld__m_removeNameFromPath_1__pS%(this%, p_categoryPath%)
    Local l_categoryPath%, l_endIndex%, l_categoryName%
    l_categoryPath = p_categoryPath
    l_endIndex = jm_lastIndexOf_1__hS(l_categoryPath, jgetf_SEPARATOR(AbPathUtilOld__uget_abPathData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_endIndex < 0) Then
        l_endIndex = String__m_lastIndexOfChar_1(l_categoryPath, jgetf_SEPARATORCHAR(AbPathUtilOld__uget_filePathData(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_endIndex < 0) Then
        Return AbPath__s_createAbPath_0()
    EndIf
    If (jm_length_0(l_categoryPath) = (l_endIndex + 1)) Then
        Return jm_removeNameFromPath_1__hS(this, jm_substring_2__hII(l_categoryPath, 0, (l_endIndex - 1)))
    Else
        l_categoryName = jm_substring_2__hII(l_categoryPath, 0, l_endIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AbPath__new_2(l_categoryName, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_05305930b8b313cd "getExtension()"
; jstr jls_264fcdcc5d5f7080 "FileExtension: "
; jstr jls_28d397e87306b863 "\"
; jstr jls_5be4d82b06d45158 "Could not be a file path since its less that 4 characters"
; jstr jls_da504ef1f9ad665e "FileWithoutExtension: "
; jstr jls_e3e1055b33a8d261 "getWithoutExtension()"

