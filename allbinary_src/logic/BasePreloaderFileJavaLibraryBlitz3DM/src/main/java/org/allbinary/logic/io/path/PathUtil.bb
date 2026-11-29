; jpackage org.allbinary.logic.io.path
; jclass PathUtil extends Object
; jfield PathUtil abPathData filePathData
Global PathUtil__sinit% = 0
Global PathUtil__sv_instance% = 0
Function PathUtil__sget_instance%()
    PathUtil__clinit()
    Return PathUtil__sv_instance
    Return 0
End Function
Function PathUtil__sset_instance%(v%)
    PathUtil__clinit()
    PathUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PathUtil__clinit%()
    If (PathUtil__sinit <> 0) Then
        Return 0
    EndIf
    PathUtil__sinit = 1
    Object__clinit()
    PathUtil__sv_instance = PathUtil__new_0()
    Return 0
    Return 0
End Function
Function PathUtil__initFields%(this%)
    PathUtil__uset_abPathData(this, AbPathData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathUtil__uset_filePathData(this, FilePathData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathUtil__s_getInstance_0%()
    PathUtil__clinit()
    Return PathUtil__sget_instance()
    Return 0
    Return 0
End Function
Function PathUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PathUtil__initFields(this)
    Return 0
    Return 0
End Function
Function PathUtil__new_0%()
    Local this%
    PathUtil__clinit()
    this = jnew(jcid_PathUtil, jsize_PathUtil)
    PathUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PathUtil__m_getExtensionWithAbFilePath_1__pO%(this%, p_abFilePath%)
    Local l_abFilePath%
    l_abFilePath = p_abFilePath
    Return jm_getExtension_1__hS(PathUtil__uget_abPathData(this), jm_toString_0(l_abFilePath))
    Return 0
    Return 0
End Function
Function PathUtil__m_getExtensionWithAbPath_1__pO%(this%, p_abPath%)
    Local l_abPath%
    l_abPath = p_abPath
    Return jm_getExtension_1__hS(PathUtil__uget_abPathData(this), jm_toString_0(l_abPath))
    Return 0
    Return 0
End Function
Function PathUtil__m_getWithoutExtensionWithAbFilePath_1__pO%(this%, p_abFilePath%)
    Local l_abFilePath%
    l_abFilePath = p_abFilePath
    Return jm_getWithoutExtension_1__hS(this, jm_toString_0(l_abFilePath))
    Return 0
    Return 0
End Function
Function PathUtil__m_getWithoutExtensionWithAbPath_1__pO%(this%, p_abPath%)
    Local l_abPath%
    l_abPath = p_abPath
    Return jm_getWithoutExtension_1__hS(this, jm_toString_0(l_abPath))
    Return 0
    Return 0
End Function
Function PathUtil__m_getWithoutExtension_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_indexOfFileExtensionDelmiter%, l_pathWithoutExtension%
    l_filePath = p_filePath
    l_indexOfFileExtensionDelmiter = jm_getExtensionIndex_1__hS(PathUtil__uget_abPathData(this), l_filePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathWithoutExtension = l_filePath
    If (l_indexOfFileExtensionDelmiter >= 0) Then
        l_pathWithoutExtension = jm_substring_2__hII(l_filePath, 0, l_indexOfFileExtensionDelmiter)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_pathWithoutExtension
    Return 0
    Return 0
End Function
Function PathUtil__m_isValid_1__pS%(this%, p_path%)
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
Function PathUtil__m_isValidStart_1__pS%(this%, p_path%)
    Local l_path%, jt_0%
    l_path = p_path
    jt_0 = (jm_charAt_1__hI(l_path, 0) = jgetf_SEPARATORCHAR(PathUtil__uget_abPathData(this)))
    If Not jt_0 Then
        jt_0 = (jm_charAt_1__hI(l_path, 0) = 46)
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathUtil__m_isValidEnd_1__pS%(this%, p_path%)
    Local l_path%, l_stringValidationUtil%
    l_path = p_path
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_path) <> 0) Then
        Return 0
    EndIf
    If (jm_charAt_1__hI(l_path, (jm_length_0(l_path) - 1)) = jgetf_SEPARATORCHAR(PathUtil__uget_abPathData(this))) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PathUtil__m_adjustStart_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    If (jm_isValidStart_1__hS(this, l_path) = 0) Then
        l_path = jr_concat(jgetf_SEPARATOR(PathUtil__uget_abPathData(this)), l_path)
    EndIf
    Return l_path
    Return 0
    Return 0
End Function
Function PathUtil__m_adjustEnd_1__pS%(this%, p_path%)
    Local l_path%
    l_path = p_path
    If (jm_isValidEnd_1__hS(this, l_path) = 0) Then
        l_path = jr_concat(l_path, jgetf_SEPARATOR(PathUtil__uget_abPathData(this)))
    EndIf
    Return l_path
    Return 0
    Return 0
End Function
Function PathUtil__m_adjust_1__pS%(this%, p_path%)
    Local l_path%, l_stringValidationUtil%
    l_path = p_path
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(l_stringValidationUtil, l_path) <> 0) Then
        Return jgetf_SEPARATOR(PathUtil__uget_abPathData(this))
    EndIf
    If (jm_indexOf_1__hS(l_path, jr_str(jls_28d397e87306b863)) >= 0) Then
        l_path = String__m_replaceChar_2(l_path, 92, jgetf_SEPARATORCHAR(PathUtil__uget_abPathData(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_path
    Return 0
    Return 0
End Function
Function PathUtil__m_removeNameFromPath_1__pS%(this%, p_path%)
    Local l_path%, l_endIndex%, l_pathWithoutName%
    l_path = p_path
    l_endIndex = jm_lastIndexOf_1__hS(l_path, jgetf_SEPARATOR(PathUtil__uget_abPathData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_endIndex < 0) Then
        l_endIndex = String__m_lastIndexOfChar_1(l_path, jgetf_SEPARATORCHAR(PathUtil__uget_filePathData(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_endIndex < 0) Then
        Return AbPath__s_createAbPath_0()
    EndIf
    If (jm_length_0(l_path) = (l_endIndex + 1)) Then
        Return jm_removeNameFromPath_1__hS(this, jm_substring_2__hII(l_path, 0, (l_endIndex - 1)))
    Else
        l_pathWithoutName = jm_substring_2__hII(l_path, 0, l_endIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AbPath__new_2(l_pathWithoutName, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_28d397e87306b863 "\"

