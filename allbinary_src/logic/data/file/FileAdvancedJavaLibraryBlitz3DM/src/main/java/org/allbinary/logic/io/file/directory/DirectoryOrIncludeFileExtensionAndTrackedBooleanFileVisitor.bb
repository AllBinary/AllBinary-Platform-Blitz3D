; jpackage org.allbinary.logic.io.file.directory
; jclass DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor extends IncludeFileExtensionsBooleanFileVisitor
; jfield DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor trackedStrings gitProcessHelper includesString
Global DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__sinit% = 0
Function DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__clinit%()
    If (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__sinit <> 0) Then
        Return 0
    EndIf
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__sinit = 1
    IncludeFileExtensionsBooleanFileVisitor__clinit()
    Return 0
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__initFields%(this%)
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uset_trackedStrings(this, TrackedStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uset_gitProcessHelper(this, GitProcessHelper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__init_1%(this%, p_filterStringBasicArrayList%)
    Local l_filterStringBasicArrayList%
    l_filterStringBasicArrayList = p_filterStringBasicArrayList
    IncludeFileExtensionsBooleanFileVisitor__init_1(this, l_filterStringBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__initFields(this)
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uset_includesString(this, 0)
    Return 0
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_1%(p_filterStringBasicArrayList%)
    Local this%
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__clinit()
    this = jnew(jcid_DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor, jsize_DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor)
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__init_1(this, p_filterStringBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__init_2%(this%, p_filterStringBasicArrayList%, p_includesString%)
    Local l_filterStringBasicArrayList%, l_includesString%
    l_filterStringBasicArrayList = p_filterStringBasicArrayList
    l_includesString = p_includesString
    IncludeFileExtensionsBooleanFileVisitor__init_1(this, l_filterStringBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__initFields(this)
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uset_includesString(this, l_includesString)
    Return 0
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_2%(p_filterStringBasicArrayList%, p_includesString%)
    Local this%
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__clinit()
    this = jnew(jcid_DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor, jsize_DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor)
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__init_2(this, p_filterStringBasicArrayList, p_includesString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__m_visit_1__pO%(this%, p_file%)
    Local l_file%, jt_0%
    l_file = p_file
    If (jm_isDirectory_0(l_file) <> 0) Then
        Return 1
    EndIf
    jt_0 = (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_includesString(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_indexOf_1__hS(jm_getAbsolutePath_0(l_file), DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_includesString(this)) >= 0)
    EndIf
    If jt_0 Then
        Return IncludeFileExtensionsBooleanFileVisitor__m_visit_1__hO(this, l_file)
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__m_visit_2__pOS%(this%, p_file%, p_fileNameString%)
    Local l_file%, l_fileNameString%, l_filePath%, jt_0%, jt_1%, jt_2%
    l_file = p_file
    l_fileNameString = p_fileNameString
    l_filePath = jm_getPath_0(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (IncludeFileExtensionsBooleanFileVisitor__m_visit_2__hOS(this, l_file, l_fileNameString) <> 0) Then
        jt_0 = (jm_contains_1__hS(l_filePath, jgetf_APPLICATION(DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_trackedStrings(this))) <> 0)
        If Not jt_0 Then
            jt_0 = (jm_contains_1__hS(l_filePath, jgetf_APP(DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_trackedStrings(this))) <> 0)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_contains_1__hS(l_filePath, jgetf_HTML_TEMP(DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_trackedStrings(this))) <> 0)
        EndIf
        If ((jt_1) = 0) Then
            jt_2 = (jm_contains_1__hS(l_filePath, jgetf_TARGET_PATH_WINDOWS(DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_trackedStrings(this))) <> 0)
            If Not jt_2 Then
                jt_2 = (jm_contains_1__hS(l_filePath, jgetf_TARGET_PATH_UNIX(DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_trackedStrings(this))) <> 0)
            EndIf
            If ((jt_2) = 0) Then
                If (jm_isTracked_1__hO(DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_gitProcessHelper(this), l_file) <> 0) Then
                    Return 1
                Else
                EndIf
            Else
            EndIf
        Else
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__s_main_1__pA%(p_args%)
    Local l_args%, l_commonFileStrings%, l_list%, l_filePath%, l_result%
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__clinit()
    l_args = p_args
    l_commonFileStrings = CommonDataFileStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_list, jgetf_JAVA(l_commonFileStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_filePath = jr_str(jls_b1c4ac2862e55784)
    l_result = jm_visit_1__hU(DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_1(l_list), AbFile__s_createAbFileFromRawPath_1__hS(l_filePath))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(jr_concat(jr_concat(l_filePath, jr_str(jls_8bb566c78653237c)), jr_strOfBool(l_result)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_8bb566c78653237c " is Tracked: "
; jstr jls_b1c4ac2862e55784 "G:\mnt\bc\mydev\games\ZeptoRacer\platform\j2se\ZeptoRacerStaticPathsJ2SEM\target\dependency\org\allbinary\logic\system\security\licensing\ZeptoRacerPCClientInformation.java"

