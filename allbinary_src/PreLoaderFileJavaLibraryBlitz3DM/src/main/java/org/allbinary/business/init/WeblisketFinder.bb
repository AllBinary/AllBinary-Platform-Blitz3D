; jpackage org.allbinary.business.init
; jclass WeblisketFinder extends Object
; jfield WeblisketFinder logUtil commonStrings subDirectory
Global WeblisketFinder__sinit% = 0
Global WeblisketFinder__sv_instance% = 0
Function WeblisketFinder__sget_instance%()
    WeblisketFinder__clinit()
    Return WeblisketFinder__sv_instance
    Return 0
End Function
Function WeblisketFinder__sset_instance%(v%)
    WeblisketFinder__clinit()
    WeblisketFinder__sv_instance = v
    Return v
    Return 0
End Function
Global WeblisketFinder__sv_KEY% = 0
Function WeblisketFinder__sget_KEY%()
    WeblisketFinder__clinit()
    Return WeblisketFinder__sv_KEY
    Return 0
End Function
Function WeblisketFinder__sset_KEY%(v%)
    WeblisketFinder__clinit()
    WeblisketFinder__sv_KEY = v
    Return v
    Return 0
End Function
Function WeblisketFinder__clinit%()
    If (WeblisketFinder__sinit <> 0) Then
        Return 0
    EndIf
    WeblisketFinder__sinit = 1
    Object__clinit()
    WeblisketFinder__sv_instance = WeblisketFinder__new_0()
    WeblisketFinder__sv_KEY = jr_str(jls_d924b3aacae02034)
    Return 0
    Return 0
End Function
Function WeblisketFinder__initFields%(this%)
    WeblisketFinder__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeblisketFinder__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeblisketFinder__uset_subDirectory(this, SubDirectory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketFinder__s_getInstance_0%()
    WeblisketFinder__clinit()
    Return WeblisketFinder__sget_instance()
    Return 0
    Return 0
End Function
Function WeblisketFinder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeblisketFinder__initFields(this)
    Return 0
    Return 0
End Function
Function WeblisketFinder__new_0%()
    Local this%
    WeblisketFinder__clinit()
    this = jnew(jcid_WeblisketFinder, jsize_WeblisketFinder)
    WeblisketFinder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WeblisketFinder__m_findAll_1__pS%(this%, p_path%)
    Local l_path%, jt_0%, l_e%
    l_path = p_path
    Repeat
        jm_putF_3__hSOS(WeblisketFinder__uget_logUtil(this), jgetf_START(WeblisketFinder__uget_commonStrings(this)), this, jr_str(jls_216841988f04d5de))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_search_2__hSU(WeblisketFinder__uget_subDirectory(this), WeblisketFinder__sget_KEY(), AbFile__s_createAbFile_1__hS(l_path))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(WeblisketFinder__uget_logUtil(this), jgetf_EXCEPTION(WeblisketFinder__uget_commonStrings(this)), this, jr_str(jls_216841988f04d5de), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(WeblisketFinder__uget_logUtil(this), jgetf_EXCEPTION(WeblisketFinder__uget_commonStrings(this)), this, jr_str(jls_216841988f04d5de), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketFinder__m_getInstallationPath_1__pO%(this%, p_file%)
    Local l_file%, l_filePath%, l_end%, jt_0%, l_e%
    l_file = p_file
    Repeat
        l_filePath = jm_getPath_0(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_end = jm_indexOf_1__hS(l_filePath, WeblisketFinder__uget_KEY(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_end < 0) Then
            Return 0
        EndIf
        Return jm_substring_2__hII(l_filePath, 0, l_end)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRELOADERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(WeblisketFinder__uget_logUtil(this), jgetf_EXCEPTION(WeblisketFinder__uget_commonStrings(this)), this, jr_str(jls_ca0b4d4742314d66), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeblisketFinder__s_main_1__pA%(p_args%)
    Local l_args%, l_stringUtil%, l_vector%
    WeblisketFinder__clinit()
    l_args = p_args
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_findAll_1__hS(WeblisketFinder__s_getInstance_0(), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(jr_strOfLong(jm_size_0(l_vector)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_216841988f04d5de "findAll"
; jstr jls_ca0b4d4742314d66 "getInstallationPath"
; jstr jls_d924b3aacae02034 "installerdata.dat"

