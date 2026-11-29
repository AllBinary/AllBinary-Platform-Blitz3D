; jpackage org.allbinary.logic.io.path
; jclass AbPathData extends Object
; jfield AbPathData EXTENSION_SEP SEPARATORCHAR SEPARATOR
Global AbPathData__sinit% = 0
Global AbPathData__sv_instance% = 0
Function AbPathData__sget_instance%()
    AbPathData__clinit()
    Return AbPathData__sv_instance
    Return 0
End Function
Function AbPathData__sset_instance%(v%)
    AbPathData__clinit()
    AbPathData__sv_instance = v
    Return v
    Return 0
End Function
Function AbPathData__clinit%()
    If (AbPathData__sinit <> 0) Then
        Return 0
    EndIf
    AbPathData__sinit = 1
    Object__clinit()
    AbPathData__sv_instance = AbPathData__new_0()
    Return 0
    Return 0
End Function
Function AbPathData__initFields%(this%)
    AbPathData__uset_EXTENSION_SEP(this, jgetf_PERIOD(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPathData__uset_SEPARATORCHAR(this, 47)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPathData__uset_SEPARATOR(this, jgetf_FORWARD_SLASH(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbPathData__s_getInstance_0%()
    AbPathData__clinit()
    Return AbPathData__sget_instance()
    Return 0
    Return 0
End Function
Function AbPathData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbPathData__initFields(this)
    Return 0
    Return 0
End Function
Function AbPathData__new_0%()
    Local this%
    AbPathData__clinit()
    this = jnew(jcid_AbPathData, jsize_AbPathData)
    AbPathData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbPathData__m_getExtensionIndex_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_indexOfFileExtensionDelmiter%, l_indexOfLatDelimiter%
    l_filePath = p_filePath
    l_indexOfFileExtensionDelmiter = jm_lastIndexOf_1__hS(l_filePath, AbPathData__uget_EXTENSION_SEP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_indexOfLatDelimiter = String__m_lastIndexOfChar_1(l_filePath, AbPathData__uget_SEPARATORCHAR(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_indexOfFileExtensionDelmiter < 0) Then
        Return ($FFFFFFFF)
    EndIf
    If (l_indexOfFileExtensionDelmiter < l_indexOfLatDelimiter) Then
        Return ($FFFFFFFF)
    EndIf
    Return l_indexOfFileExtensionDelmiter
    Return 0
    Return 0
End Function
Function AbPathData__m_getExtensionWithDot_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_indexOfFileExtensionDelmiter%, l_extension%
    l_filePath = p_filePath
    l_indexOfFileExtensionDelmiter = jm_getExtensionIndex_1__hS(this, l_filePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_extension = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_indexOfFileExtensionDelmiter >= 0) Then
        l_extension = jm_substring_1__hI(l_filePath, l_indexOfFileExtensionDelmiter)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_extension
    Return 0
    Return 0
End Function
Function AbPathData__m_getExtension_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_indexOfFileExtensionDelmiter%, l_extension%
    l_filePath = p_filePath
    l_indexOfFileExtensionDelmiter = jm_getExtensionIndex_1__hS(this, l_filePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_extension = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_indexOfFileExtensionDelmiter >= 0) Then
        l_extension = jm_substring_1__hI(l_filePath, (l_indexOfFileExtensionDelmiter + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_extension
    Return 0
    Return 0
End Function
Function AbPathData__m_getNameFromPath_1__pS%(this%, p_path%)
    Local l_path%, l_endIndex%, l_categoryName%
    l_path = p_path
    l_endIndex = String__m_lastIndexOfChar_1(l_path, AbPathData__uget_SEPARATORCHAR(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_endIndex < 0) Then
        l_endIndex = jm_lastIndexOf_1__hU(l_path, jgetf_SEPARATORCHAR(FilePathData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_endIndex < 0) Then
        Return l_path
    EndIf
    If (jm_length_0(l_path) = (l_endIndex + 1)) Then
        l_categoryName = jm_substring_2__hII(l_path, 0, l_endIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_getNameFromPath_1__hS(this, l_categoryName)
    Else
        l_categoryName = jm_substring_1__hI(l_path, (l_endIndex + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_categoryName
    EndIf
    Return 0
    Return 0
End Function
Function AbPathData__m_removeNameFromPath_1__pS%(this%, p_path%)
    Local l_path%, l_endIndex%, l_pathWithoutName%
    l_path = p_path
    l_endIndex = String__m_lastIndexOfChar_1(l_path, AbPathData__uget_SEPARATORCHAR(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_endIndex < 0) Then
        l_endIndex = jm_lastIndexOf_1__hU(l_path, jgetf_SEPARATORCHAR(FilePathData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_endIndex < 0) Then
        Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    EndIf
    If (jm_length_0(l_path) = (l_endIndex + 1)) Then
        Return jm_removeNameFromPath_1__hS(this, jm_substring_2__hII(l_path, 0, (l_endIndex - 1)))
    Else
        l_pathWithoutName = jm_substring_2__hII(l_path, 0, l_endIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_pathWithoutName
    EndIf
    Return 0
    Return 0
End Function

